package com.innoji.evinsight2.ui.chargingStation

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.gms.maps.model.Polyline
import com.google.android.gms.maps.model.PolylineOptions
import com.innoji.evinsight2.R
import com.innoji.evinsight2.data.model.ChargingStationItemWithDistance
import com.innoji.evinsight2.data.repository.ChargingStationRepository
import com.innoji.evinsight2.databinding.FragmentChargingStationBinding
import com.innoji.evinsight2.ui.home.HomeActivity
import com.innoji.evinsight2.utils.vectorToBitmap
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

class ChargingStationFragment : Fragment(), OnMapReadyCallback {

    private lateinit var binding: FragmentChargingStationBinding
    private lateinit var viewModel: ChargingStationViewModel
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    private var googleMap: GoogleMap? = null
    private var routePolyline: Polyline? = null
    private var userLatLng: LatLng? = null
    private var currentNearby = emptyList<ChargingStationItemWithDistance>()

    private val locationPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) {
                getLocation()
            } else {
                updateStatus("Izin lokasi dibutuhkan untuk mencari stasiun terdekat")
                Toast.makeText(requireContext(), "Izin lokasi ditolak", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentChargingStationBinding.inflate(inflater, container, false)

        viewModel = ViewModelProvider(
            this,
            ChargingStationViewModelFactory(ChargingStationRepository())
        )[ChargingStationViewModel::class.java]

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireContext())

        (childFragmentManager.findFragmentById(R.id.mapView) as SupportMapFragment)
            .getMapAsync(this)

        setupSpinner()
        setupObservers()
        viewModel.fetchStations()

        binding.btnStart.setOnClickListener { searchNearbyStations() }

        return binding.root
    }

    private fun setupSpinner() {
        val radiusOptions = listOf(5, 10, 25, 50)
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            radiusOptions.map { "$it km" }
        ).also {
            it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

        binding.spinnerRadius.adapter = adapter
        binding.spinnerRadius.setSelection(1)
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map.apply {
            uiSettings.isZoomControlsEnabled = true
            uiSettings.isMapToolbarEnabled = false

            setOnMarkerClickListener { marker ->
                val selected = marker.tag as? ChargingStationItemWithDistance
                if (selected != null) {
                    focusToStation(selected)
                }
                true
            }
        }
        updateStatus("Map siap. Pilih radius lalu cari stasiun terdekat")
    }

    private fun searchNearbyStations() {
        if (googleMap == null) {
            Toast.makeText(requireContext(), "Map masih dimuat", Toast.LENGTH_SHORT).show()
            return
        }

        if (viewModel.isLoading.value == true) {
            Toast.makeText(requireContext(), "Data stasiun sedang dimuat", Toast.LENGTH_SHORT).show()
            return
        }

        if (viewModel.stations.value.isNullOrEmpty()) {
            updateStatus("Data stasiun belum tersedia")
            Toast.makeText(requireContext(), "Data stasiun belum tersedia", Toast.LENGTH_SHORT).show()
            viewModel.fetchStations()
            return
        }

        if (ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            getLocation()
        } else {
            locationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }
    }

    @SuppressLint("MissingPermission")
    private fun getLocation() {
        updateStatus("Mengambil lokasi kamu...")
        binding.progressBar.visibility = View.VISIBLE

        fusedLocationClient.lastLocation
            .addOnSuccessListener { location ->
                if (location != null) {
                    handleLocation(LatLng(location.latitude, location.longitude))
                } else {
                    requestFreshLocation()
                }
            }
            .addOnFailureListener {
                binding.progressBar.visibility = View.GONE
                updateStatus("Gagal mengambil lokasi")
                Toast.makeText(requireContext(), "Gagal mengambil lokasi", Toast.LENGTH_SHORT).show()
            }
    }

    @SuppressLint("MissingPermission")
    private fun requestFreshLocation() {
        fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
            .addOnSuccessListener { location ->
                binding.progressBar.visibility = View.GONE
                if (location != null) {
                    handleLocation(LatLng(location.latitude, location.longitude))
                } else {
                    updateStatus("Lokasi belum tersedia. Pastikan GPS aktif")
                    Toast.makeText(requireContext(), "Lokasi belum tersedia", Toast.LENGTH_SHORT).show()
                }
            }
            .addOnFailureListener {
                binding.progressBar.visibility = View.GONE
                updateStatus("Gagal mengambil lokasi")
                Toast.makeText(requireContext(), "Gagal mengambil lokasi", Toast.LENGTH_SHORT).show()
            }
    }

    private fun handleLocation(location: LatLng) {
        binding.progressBar.visibility = View.GONE
        userLatLng = location

        val radius = selectedRadiusKm()
        val stations = viewModel.stations.value.orEmpty()

        currentNearby = stations
            .filter { it.latitude != 0.0 && it.longitude != 0.0 }
            .map {
                ChargingStationItemWithDistance(
                    it,
                    calculateDistance(
                        location.latitude,
                        location.longitude,
                        it.latitude,
                        it.longitude
                    )
                )
            }
            .filter { it.distanceInKm <= radius }
            .sortedBy { it.distanceInKm }

        drawMap()

        if (currentNearby.isEmpty()) {
            updateStatus("Tidak ada stasiun dalam radius $radius km")
            Toast.makeText(requireContext(), "Tidak ada stasiun dalam radius $radius km", Toast.LENGTH_SHORT).show()
        } else {
            updateStatus("${currentNearby.size} stasiun ditemukan dalam radius $radius km")
            showStationListBottomSheet()
        }
    }

    private fun drawMap() {
        val map = googleMap ?: return
        val user = userLatLng ?: return

        map.clear()
        routePolyline = null

        map.addMarker(
            MarkerOptions()
                .position(user)
                .title("Lokasi Saya")
        )?.showInfoWindow()

        currentNearby.forEach { station ->
            map.addMarker(
                MarkerOptions()
                    .position(LatLng(station.item.latitude, station.item.longitude))
                    .title(station.item.name)
                    .snippet("%.2f km dari lokasi kamu".format(station.distanceInKm))
                    .icon(vectorToBitmap(R.drawable.ic_station, requireContext()))
            )?.tag = station
        }

        val zoom = if (selectedRadiusKm() <= 10) 13f else 11f
        map.animateCamera(CameraUpdateFactory.newLatLngZoom(user, zoom))

        currentNearby.firstOrNull()?.let {
            drawPolyline(user, LatLng(it.item.latitude, it.item.longitude))
        }
    }

    private fun focusToStation(station: ChargingStationItemWithDistance) {
        val map = googleMap ?: return
        val user = userLatLng ?: return
        val target = LatLng(station.item.latitude, station.item.longitude)

        map.animateCamera(CameraUpdateFactory.newLatLngZoom(target, 16f))
        drawPolyline(user, target)

        BottomSheetStationDetailFragment(station)
            .show(childFragmentManager, "station_detail")
    }

    private fun showStationListBottomSheet() {
        BottomNearestStationsFragment(
            currentNearby,
            object : BottomNearestStationsFragment.OnStationClickListener {
                override fun onStationClicked(station: ChargingStationItemWithDistance) {
                    focusToStation(station)
                }
            }
        ).show(childFragmentManager, "stations")
    }

    private fun setupObservers() {
        viewModel.isLoading.observe(viewLifecycleOwner) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
            binding.btnStart.isEnabled = !loading
            if (loading) updateStatus("Memuat data charging station...")
        }

        viewModel.stations.observe(viewLifecycleOwner) { stations ->
            if (stations.isNotEmpty()) {
                updateStatus("${stations.size} stasiun siap dicari")
            }
        }

        viewModel.errorMessage.observe(viewLifecycleOwner) { error ->
            if (!error.isNullOrBlank()) {
                updateStatus("Gagal memuat data stasiun")
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun drawPolyline(from: LatLng, to: LatLng) {
        val map = googleMap ?: return
        routePolyline?.remove()
        routePolyline = map.addPolyline(
            PolylineOptions()
                .add(from, to)
                .color(Color.rgb(0, 150, 136))
                .width(10f)
                .geodesic(true)
        )
    }

    private fun selectedRadiusKm(): Int {
        return binding.spinnerRadius.selectedItem
            ?.toString()
            ?.substringBefore(" ")
            ?.toIntOrNull()
            ?: 10
    }

    private fun updateStatus(message: String) {
        binding.tvStatus.text = message
    }

    private fun calculateDistance(
        lat1: Double, lon1: Double, lat2: Double, lon2: Double
    ): Double {
        val earthRadiusKm = 6371.0
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = sin(dLat / 2).pow(2.0) +
                cos(Math.toRadians(lat1)) *
                cos(Math.toRadians(lat2)) *
                sin(dLon / 2).pow(2.0)
        return 2 * atan2(sqrt(a), sqrt(1 - a)) * earthRadiusKm
    }

    override fun onResume() {
        super.onResume()
        (activity as? HomeActivity)?.showBottomNav(true)
    }
}

package com.innoji.evinsight2.ui.chargingStation

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.core.net.toUri
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.innoji.evinsight2.data.model.ChargingStationItemWithDistance
import com.innoji.evinsight2.databinding.FragmentBottomSheetStationDetailBinding

class BottomSheetStationDetailFragment(
    private val data: ChargingStationItemWithDistance
) : BottomSheetDialogFragment() {

    private lateinit var binding: FragmentBottomSheetStationDetailBinding
    private lateinit var socketAdapter: SocketAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentBottomSheetStationDetailBinding.inflate(inflater, container, false)

        binding.btnOpenMaps.setOnClickListener {
            showNavigationDialog()
        }

        bindData()
        setupSocketList()

        return binding.root
    }

    private fun bindData() {
        binding.tvName.text = data.item.name
        binding.tvDistance.text = "%.2f km dari lokasi kamu".format(data.distanceInKm)
        binding.tvCost.text = data.item.usageCost
        binding.tvLocationDetail.text = data.item.locationDetail
        binding.tvAdditionalInfo.text = data.item.additionalInformation
    }

    private fun setupSocketList() {
        socketAdapter = SocketAdapter()

        binding.rvSockets.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = socketAdapter
            isNestedScrollingEnabled = false
        }

        socketAdapter.setData(data.item.sockets)
    }

    private fun showNavigationDialog() {
        val modes = arrayOf("Mobil", "Motor", "Jalan Kaki")

        AlertDialog.Builder(requireContext())
            .setTitle("Buka Google Maps")
            .setItems(modes) { _, which ->
                val mode = when (which) {
                    2 -> "w"
                    else -> "d"
                }
                openGoogleMaps(mode)
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun openGoogleMaps(mode: String) {
        val lat = data.item.latitude
        val lon = data.item.longitude

        val uri = "google.navigation:q=$lat,$lon&mode=$mode".toUri()
        val intent = Intent(Intent.ACTION_VIEW, uri).apply {
            setPackage("com.google.android.apps.maps")
        }

        try {
            mapsLauncher.launch(intent)
        } catch (e: Exception) {
            val webUri = "https://www.google.com/maps/dir/?api=1&destination=$lat,$lon".toUri()
            startActivity(Intent(Intent.ACTION_VIEW, webUri))
        }
    }

    private val mapsLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            Toast.makeText(requireContext(), "Kembali dari navigasi", Toast.LENGTH_SHORT).show()
        }
}

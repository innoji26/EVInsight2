package com.innoji.evinsight2.ui.chargingStation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.innoji.evinsight2.data.model.ChargingStationItemWithDistance
import com.innoji.evinsight2.databinding.FragmentBottomNearestStationsBinding

class BottomNearestStationsFragment(
    private val stations: List<ChargingStationItemWithDistance>,
    private val listener: OnStationClickListener
) : BottomSheetDialogFragment() {

    interface OnStationClickListener {
        fun onStationClicked(station: ChargingStationItemWithDistance)
    }

    private lateinit var binding: FragmentBottomNearestStationsBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentBottomNearestStationsBinding.inflate(inflater, container, false)

        val adapter = ChargingStationAdapter {
            listener.onStationClicked(it)
            dismiss()
        }

        binding.rvNearestStations.layoutManager = LinearLayoutManager(context)
        binding.rvNearestStations.adapter = adapter
        adapter.submitList(stations)
        binding.tvSummary.text = "${stations.size} stasiun ditemukan, diurutkan dari yang terdekat"
        binding.emptyState.root.visibility = if (stations.isEmpty()) View.VISIBLE else View.GONE
        binding.rvNearestStations.visibility = if (stations.isEmpty()) View.GONE else View.VISIBLE

        return binding.root
    }
}

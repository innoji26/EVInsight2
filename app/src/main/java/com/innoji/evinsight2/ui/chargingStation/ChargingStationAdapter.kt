package com.innoji.evinsight2.ui.chargingStation

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.innoji.evinsight2.data.model.ChargingStationItemWithDistance
import com.innoji.evinsight2.databinding.ItemChargingStationBinding

class ChargingStationAdapter(
    private val onItemClick: (ChargingStationItemWithDistance) -> Unit
) : ListAdapter<ChargingStationItemWithDistance, ChargingStationAdapter.ViewHolder>(
    DiffCallback()
) {

    inner class ViewHolder(
        private val binding: ItemChargingStationBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(data: ChargingStationItemWithDistance) {
            binding.tvName.text = data.item.name
            binding.tvLocationDetail.text = data.item.locationDetail
            binding.tvDistance.text = "%.2f km".format(data.distanceInKm)
            binding.tvSocket.text = "${data.item.sockets.size} socket"

            binding.root.setOnClickListener {
                onItemClick(data)
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<ChargingStationItemWithDistance>() {

        override fun areItemsTheSame(
            oldItem: ChargingStationItemWithDistance,
            newItem: ChargingStationItemWithDistance
        ): Boolean {
            return oldItem.item.name == newItem.item.name
        }

        @SuppressLint("DiffUtilEquals")
        override fun areContentsTheSame(
            oldItem: ChargingStationItemWithDistance,
            newItem: ChargingStationItemWithDistance
        ): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemChargingStationBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }
}

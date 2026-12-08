package com.innoji.evinsight2.ui.chargingStation

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.innoji.evinsight2.R
import com.innoji.evinsight2.data.model.SocketItem
import com.innoji.evinsight2.databinding.ItemSocketBinding
import com.innoji.evinsight2.utils.mapSocketIcon

class SocketAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val TYPE_SHIMMER = 0
    private val TYPE_CONTENT = 1

    private var isLoading = true
    private var items: List<SocketItem> = emptyList()

    fun setData(data: List<SocketItem>) {
        isLoading = false
        items = data
        notifyDataSetChanged()
    }

    override fun getItemViewType(position: Int): Int {
        return if (isLoading) TYPE_SHIMMER else TYPE_CONTENT
    }

    override fun getItemCount(): Int {
        return if (isLoading) 3 else items.size
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_SHIMMER) {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_socket_shimmer, parent, false)
            ShimmerViewHolder(view)
        } else {
            val binding = ItemSocketBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
            ContentViewHolder(binding)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if (holder is ContentViewHolder) {
            holder.bind(items[position])
        }
    }

    class ShimmerViewHolder(view: View) : RecyclerView.ViewHolder(view)

    inner class ContentViewHolder(
        private val binding: ItemSocketBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(socket: SocketItem) {
            binding.tvSocketType.text = "Socket: ${socket.type}"
            binding.tvPower.text = "Power: ${socket.power}"
            binding.tvChargingType.text = "Charging Type: ${socket.chargingType}"

            binding.ivImageSocket.setImageResource(
                mapSocketIcon(socket.icon)
            )
        }
    }
}

package com.innoji.evinsight2.ui.cost

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.innoji.evinsight2.R
import com.innoji.evinsight2.data.model.CostItem

class CostAdapter : ListAdapter<CostItem, CostAdapter.CostViewHolder>(
    object : DiffUtil.ItemCallback<CostItem>() {
        override fun areItemsTheSame(oldItem: CostItem, newItem: CostItem) =
            oldItem.nameCar == newItem.nameCar

        override fun areContentsTheSame(oldItem: CostItem, newItem: CostItem) =
            oldItem == newItem
    }
) {
    inner class CostViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nama = view.findViewById<TextView>(R.id.tvNama)
        val biaya = view.findViewById<TextView>(R.id.tvBiaya)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cost, parent, false)
        return CostViewHolder(view)
    }

    override fun onBindViewHolder(holder: CostViewHolder, position: Int) {
        val item = getItem(position)
        holder.nama.text = item.nameCar
        holder.biaya.text = "Rp %,d".format(item.cost).replace(',', '.')
    }
}

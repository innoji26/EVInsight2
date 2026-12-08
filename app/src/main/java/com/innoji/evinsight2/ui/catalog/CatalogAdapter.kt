package com.innoji.evinsight2.ui.catalog

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.innoji.evinsight2.R
import com.innoji.evinsight2.data.model.CatalogEvItem
import com.innoji.evinsight2.databinding.ItemCatalogBinding

class CatalogAdapter (
    private val onFavoriteClicked: (CatalogEvItem) -> Unit,
    private val onItemClicked: (CatalogEvItem) -> Unit
) : ListAdapter<CatalogEvItem, CatalogAdapter.CatalogViewHolder>(DIFF_CALLBACK) {

    inner class CatalogViewHolder(private val binding: ItemCatalogBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: CatalogEvItem) {
            binding.tvTitle.text = item.displayName.ifBlank { item.id }
            binding.tvPrice.text = item.displayPrice

            Glide.with(binding.root.context)
                .load(item.image.ifBlank { null })
                .placeholder(R.drawable.ic_ev)
                .error(R.drawable.ic_ev)
                .centerCrop()
                .into(binding.ivImage)

            binding.root.setOnClickListener {
                onItemClicked(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CatalogViewHolder {
        val binding = ItemCatalogBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CatalogViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CatalogViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<CatalogEvItem>() {
            override fun areItemsTheSame(
                oldItem: CatalogEvItem,
                newItem: CatalogEvItem
            ): Boolean {
                return oldItem.id == newItem.id
            }

            @SuppressLint("DiffUtilEquals")
            override fun areContentsTheSame(
                oldItem: CatalogEvItem,
                newItem: CatalogEvItem
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}

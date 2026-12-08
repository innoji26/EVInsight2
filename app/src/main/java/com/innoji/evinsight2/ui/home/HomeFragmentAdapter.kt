package com.innoji.evinsight2.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.innoji.evinsight2.data.model.NewsCategory
import com.innoji.evinsight2.data.model.NewsDateFormatter
import com.innoji.evinsight2.data.model.NewsItem
import com.innoji.evinsight2.databinding.ItemNewsBinding
import com.innoji.evinsight2.databinding.ItemPaginationLoadingBinding

class HomeFragmentAdapter(
    private val onNewsClick: (NewsItem) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val news = mutableListOf<NewsItem>()
    private var showLoading = false

    companion object {
        private const val TYPE_NEWS = 0
        private const val TYPE_LOADING = 1
    }

    fun setData(list: List<NewsItem>) {
        news.clear()
        news.addAll(list)
        notifyDataSetChanged()
    }

    fun showLoadingMore(show: Boolean) {
        showLoading = show
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int = news.size + if (showLoading) 1 else 0

    override fun getItemViewType(position: Int): Int {
        return when {
            position < news.size -> TYPE_NEWS
            else -> TYPE_LOADING
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int)
            : RecyclerView.ViewHolder {

        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_NEWS -> NewsVH(ItemNewsBinding.inflate(inflater, parent, false), onNewsClick)
            else -> LoadingVH(ItemPaginationLoadingBinding.inflate(inflater, parent, false))
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is NewsVH -> holder.bind(news[position])
        }
    }

    class NewsVH(
        private val binding: ItemNewsBinding,
        private val onNewsClick: (NewsItem) -> Unit
    )
        : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: NewsItem) {
            binding.tvTitle.text = item.title
            binding.tvDate.text = NewsDateFormatter.formatDateOnly(item.published_at.ifBlank { item.scraped_at })
            binding.tvCategory.text = NewsCategory.inferFor(item).label
            binding.root.setOnClickListener {
                onNewsClick(item)
            }

            Glide.with(binding.root)
                .load(item.image)
                .centerCrop()
                .into(binding.ivImage)
        }
    }

    class LoadingVH(binding: ItemPaginationLoadingBinding)
        : RecyclerView.ViewHolder(binding.root)
}

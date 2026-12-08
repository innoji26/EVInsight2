package com.innoji.evinsight2.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip
import com.innoji.evinsight2.data.model.NewsCategory
import com.innoji.evinsight2.data.repository.NewsRepository
import com.innoji.evinsight2.databinding.FragmentHomeBinding
import com.innoji.evinsight2.ui.education.EvEducationActivity

class HomeFragment : Fragment() {
    private lateinit var binding: FragmentHomeBinding
    private lateinit var viewModel: HomeFragmentViewModel
    private lateinit var adapter: HomeFragmentAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {

        binding = FragmentHomeBinding.inflate(inflater, container, false)
        adapter = HomeFragmentAdapter(
            onNewsClick = { news ->
                startActivity(NewsDetailActivity.newIntent(requireContext(), news))
            }
        )

        viewModel = ViewModelProvider(
            this,
            HomeFragmentViewModelFactory(NewsRepository())
        )[HomeFragmentViewModel::class.java]

        setupRecycler()
        setupEducationEntry()
        setupCategoryFilter()
        setupSwipeRefresh()
        observe()

        viewModel.loadInitial()

        return binding.root
    }

    private fun setupRecycler() {
        binding.rvHome.layoutManager = LinearLayoutManager(requireContext())
        binding.rvHome.adapter = adapter

        binding.rvHome.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(rv: RecyclerView, dx: Int, dy: Int) {
                val lm = rv.layoutManager as LinearLayoutManager
                if (lm.findLastVisibleItemPosition() >= adapter.itemCount - 2) {
                    viewModel.loadMore()
                }
            }
        })
    }

    private fun setupEducationEntry() {
        binding.educationEntry.cardEducation.setOnClickListener {
            startActivity(Intent(requireContext(), EvEducationActivity::class.java))
        }
    }

    private fun setupCategoryFilter() {
        binding.newsCategories.chipGroupCategories.setOnCheckedStateChangeListener(null)
        binding.newsCategories.chipGroupCategories.removeAllViews()

        NewsCategory.FILTERS.forEach { category ->
            val chip = Chip(requireContext()).apply {
                id = View.generateViewId()
                tag = category.id
                text = category.label
                isCheckable = true
                isChecked = category.id == null
            }
            binding.newsCategories.chipGroupCategories.addView(chip)
        }

        binding.newsCategories.chipGroupCategories.setOnCheckedStateChangeListener { group, checkedIds ->
            val checkedId = checkedIds.firstOrNull()
            if (group.checkedChipId == -1) {
                (group.getChildAt(0) as? Chip)?.let { group.check(it.id) }
                return@setOnCheckedStateChangeListener
            }

            val selectedChip = checkedId?.let { group.findViewById<Chip>(it) }
            val selected = NewsCategory.find(selectedChip?.tag as? String)
            viewModel.selectCategory(selected.id)
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.refresh()
        }
    }

    private fun observe() {
        viewModel.loading.observe(viewLifecycleOwner) {
            binding.shimmerHome.visibility = if (it) View.VISIBLE else View.GONE
        }

        viewModel.news.observe(viewLifecycleOwner) {
            adapter.setData(it)
            binding.swipeRefresh.isRefreshing = false
        }

        viewModel.loadingMore.observe(viewLifecycleOwner) {
            adapter.showLoadingMore(it)
        }

        viewModel.error.observe(viewLifecycleOwner) {
            if (!it.isNullOrEmpty()) {
                Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
            }
        }
    }
}

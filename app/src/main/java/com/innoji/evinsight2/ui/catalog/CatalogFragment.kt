package com.innoji.evinsight2.ui.catalog

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.material.chip.Chip
import com.innoji.evinsight2.data.repository.CatalogRepository
import com.innoji.evinsight2.databinding.FragmentCatalogBinding

class CatalogFragment : Fragment() {

    private lateinit var binding: FragmentCatalogBinding
    private lateinit var viewModel: CatalogViewModel
    private lateinit var adapter: CatalogAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentCatalogBinding.inflate(inflater, container, false)

        viewModel = ViewModelProvider(
            this,
            CatalogViewModelFactory(CatalogRepository())
        )[CatalogViewModel::class.java]

        setupRecyclerView()
        observeViewModel()

        binding.chipGroup.setOnCheckedChangeListener { group, checkedId ->
            val chip = group.findViewById<Chip>(checkedId)
            val selected = chip?.text?.toString() ?: "All"
            viewModel.applyFilter(selected)
        }

        return binding.root
    }

    private fun setupRecyclerView() {
        adapter = CatalogAdapter(
            onFavoriteClicked = { item ->
                viewModel.toggleFavorite(item)
                item.isFavorite = !item.isFavorite
                adapter.notifyItemChanged(adapter.currentList.indexOf(item))
            },
            onItemClicked = { item ->
                startActivity(CatalogDetailActivity.newIntent(requireContext(), item))
            }
        )

        val spanCount = if (resources.configuration.screenWidthDp < 360) 1 else 2
        binding.rvCatalog.layoutManager = GridLayoutManager(requireContext(), spanCount)
        binding.rvCatalog.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.loadKatalog()

        viewModel.katalogList.observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { loading ->
            showLoadingState(loading)
        }

        viewModel.message.observe(viewLifecycleOwner) { msg ->
            if (msg.isNotEmpty()) {
                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun showLoadingState(isLoading: Boolean) {
        binding.shimmerCatalog.root.isVisible = isLoading
        binding.rvCatalog.isVisible = !isLoading

        if (isLoading) {
            binding.shimmerCatalog.shimmerLayout.startShimmer()
        } else {
            binding.shimmerCatalog.shimmerLayout.stopShimmer()
        }
    }
}
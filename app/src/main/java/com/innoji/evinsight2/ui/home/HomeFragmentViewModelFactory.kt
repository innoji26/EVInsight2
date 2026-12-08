package com.innoji.evinsight2.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.innoji.evinsight2.data.repository.NewsRepository

class HomeFragmentViewModelFactory (
    private val repository: NewsRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeFragmentViewModel::class.java)) {
            return HomeFragmentViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel")
    }
}
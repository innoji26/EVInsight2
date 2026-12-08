package com.innoji.evinsight2.ui.onboarding

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.innoji.evinsight2.data.repository.OnBoardingRepository

class OnBoardingViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val repository = OnBoardingRepository(context)
        if (modelClass.isAssignableFrom(OnBoardingViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return OnBoardingViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

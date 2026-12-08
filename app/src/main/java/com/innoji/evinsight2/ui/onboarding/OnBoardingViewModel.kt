package com.innoji.evinsight2.ui.onboarding

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.innoji.evinsight2.data.model.OnboardingItem
import com.innoji.evinsight2.data.repository.OnBoardingRepository
import kotlinx.coroutines.launch

class OnBoardingViewModel(
    private val repository: OnBoardingRepository
) : ViewModel() {

    private val _onboardingItems = MutableLiveData<List<OnboardingItem>>()
    val onboardingItems: LiveData<List<OnboardingItem>> = _onboardingItems

    private val _isOnboardingCompleted = MutableLiveData<Boolean>()
    val isOnboardingCompleted: LiveData<Boolean> = _isOnboardingCompleted

    init {
        fetchOnboardingData()
    }

    private fun fetchOnboardingData() {
        viewModelScope.launch {
            val data = repository.getOnboardingData()
            _onboardingItems.postValue(data)
        }
    }

    fun completeOnboarding() {
        repository.setOnboardingCompleted(true)
        _isOnboardingCompleted.postValue(true)
    }
}

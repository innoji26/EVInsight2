package com.innoji.evinsight2.ui.cost

import androidx.lifecycle.ViewModel
import com.innoji.evinsight2.data.model.CostItem
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.innoji.evinsight2.data.repository.CostRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class CostViewModel(private val repository: CostRepository): ViewModel() {
    private val _listrikList = MutableLiveData<List<CostItem>>()
    val listrikList: LiveData<List<CostItem>> = _listrikList

    private val _bensinList = MutableLiveData<List<CostItem>>()
    val bensinList: LiveData<List<CostItem>> = _bensinList

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    fun calculateCost(jarakKm: Int) {
        _isLoading.value = true

        viewModelScope.launch {
            delay(1500) // Simulasi loading
            _listrikList.value = repository.getBiayaListrik(jarakKm)
            _bensinList.value = repository.getBiayaBensin(jarakKm)
            _isLoading.value = false
        }
    }
}
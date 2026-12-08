package com.innoji.evinsight2.ui.chargingStation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.innoji.evinsight2.data.repository.ChargingStationRepository


class ChargingStationViewModelFactory (private val repository: ChargingStationRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ChargingStationViewModel::class.java)) {
            return ChargingStationViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
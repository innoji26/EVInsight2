package com.innoji.evinsight2.ui.chargingStation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.innoji.evinsight2.data.model.ChargingStationItem
import com.innoji.evinsight2.data.repository.ChargingStationRepository

class ChargingStationViewModel(val repository : ChargingStationRepository) : ViewModel() {
    private val _stations = MutableLiveData<List<ChargingStationItem>>()
    val stations: LiveData<List<ChargingStationItem>> = _stations
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    fun fetchStations() {
        _isLoading.postValue(true)
        repository.getAllStations(
            onSuccess = { result ->
                _stations.postValue(result)
                _isLoading.postValue(false)
                _errorMessage.postValue(null)
            },
            onError = { error ->
                _stations.postValue(emptyList())
                _isLoading.postValue(false)
                _errorMessage.postValue(error)
            }
        )
    }
}
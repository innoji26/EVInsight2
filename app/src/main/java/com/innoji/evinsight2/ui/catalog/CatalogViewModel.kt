package com.innoji.evinsight2.ui.catalog

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.innoji.evinsight2.data.model.CatalogEvItem
import com.innoji.evinsight2.data.repository.CatalogRepository

class CatalogViewModel(
    private val repository: CatalogRepository
) : ViewModel() {
    private val _katalogList = MutableLiveData<List<CatalogEvItem>>()
    val katalogList: LiveData<List<CatalogEvItem>> = _katalogList

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _message = MutableLiveData<String>()
    val message: LiveData<String> = _message

    private var fullList: List<CatalogEvItem> = emptyList()
    private var selectedFilter: String = FILTER_ALL

    fun applyFilter(filter: String) {
        selectedFilter = filter
        _katalogList.value = filterCatalog(fullList, filter)
    }

    fun loadKatalog() {
        _isLoading.value = true

        repository.fetchCatalog(
            onSuccess = { items ->
                fullList = items
                _katalogList.postValue(filterCatalog(items, selectedFilter))
                _isLoading.postValue(false)
                _message.postValue("")
            },
            onError = { error ->
                _message.postValue(error)
                _isLoading.postValue(false)
            }
        )
    }

    fun toggleFavorite(item: CatalogEvItem) {
        repository.toggleFavorite(item) { error ->
            _message.postValue(error)
        }
    }

    private fun filterCatalog(items: List<CatalogEvItem>, filter: String): List<CatalogEvItem> {
        val category = when (filter.lowercase()) {
            "mobil", "car" -> "car"
            "motor", "motorcycle", "motorbike" -> "motorcycle"
            "bus" -> "bus"
            "truk", "truck" -> "truck"
            else -> FILTER_ALL
        }

        return if (category == FILTER_ALL) {
            items
        } else {
            items.filter { it.vehicle_category.equals(category, ignoreCase = true) }
        }
    }

    companion object {
        private const val FILTER_ALL = "All"
    }
}

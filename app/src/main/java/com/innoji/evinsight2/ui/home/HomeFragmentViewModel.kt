package com.innoji.evinsight2.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.innoji.evinsight2.data.model.NewsItem
import com.innoji.evinsight2.data.repository.NewsRepository

class HomeFragmentViewModel (
    private val repository: NewsRepository
) : ViewModel() {

    private val _news = MutableLiveData<List<NewsItem>>()
    val news: LiveData<List<NewsItem>> = _news

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _loadingMore = MutableLiveData<Boolean>()
    val loadingMore: LiveData<Boolean> = _loadingMore

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private var lastKey: String? = null
    private var isLastPage = false
    private var selectedCategoryId: String? = null

    fun loadInitial() {
        _loading.value = true
        lastKey = null
        isLastPage = false

        repository.fetchNews(
            null,
            selectedCategoryId,
            ::onInitialSuccess,
            ::onError
        )
    }

    fun refresh() {
        loadInitial()
    }

    fun selectCategory(categoryId: String?) {
        if (selectedCategoryId == categoryId) return
        selectedCategoryId = categoryId
        loadInitial()
    }

    fun loadMore() {
        if (isLastPage || _loadingMore.value == true) return
        _loadingMore.value = true

        repository.fetchNews(
            lastKey,
            selectedCategoryId,
            ::onLoadMoreSuccess,
            ::onError
        )
    }

    private fun onInitialSuccess(
        list: List<NewsItem>,
        key: String?
    ) {
        _news.value = list
        lastKey = key
        isLastPage = key == null
        _loading.value = false
    }

    private fun onLoadMoreSuccess(list: List<NewsItem>, key: String?) {
        val current = _news.value?.toMutableList() ?: mutableListOf()
        current.addAll(list)
        _news.value = current

        lastKey = key
        _loadingMore.value = false
        isLastPage = key == null
    }

    private fun onError(message: String) {
        _error.value = message
        _loading.value = false
        _loadingMore.value = false
    }
}

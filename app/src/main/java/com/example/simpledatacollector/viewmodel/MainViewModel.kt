package com.example.simpledatacollector.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.simpledatacollector.data.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel(app: Application) : AndroidViewModel(app) {

    private val api = ApiService.create()
    private val dataStore = DataStoreManager(app)

    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts

    val history = dataStore.historyFlow

    fun fetchData() {
        viewModelScope.launch {
            val result = api.getPosts().take(5)
            _posts.value = result
            dataStore.save(result.joinToString("\n\n") { it.title })
        }
    }

    fun clearHistory() {
        viewModelScope.launch {
            dataStore.clear()
        }
    }
}

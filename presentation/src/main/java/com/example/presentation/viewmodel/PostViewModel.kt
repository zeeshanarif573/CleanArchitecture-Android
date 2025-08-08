package com.example.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.common.Resource
import com.example.domain.entity.PostEntity
import com.example.domain.usecase.PostUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostViewModel @Inject constructor(
    private val getPostsUseCase: PostUseCase
) : ViewModel() {

    private val _posts = MutableStateFlow<Resource<List<PostEntity>>>(Resource.Loading)
    val posts: StateFlow<Resource<List<PostEntity>>> = _posts.asStateFlow()

    init {
        fetchPosts()
    }

    private fun fetchPosts() {
        viewModelScope.launch {
            try {
                val result = getPostsUseCase()
                _posts.value = Resource.Success(result)
            } catch (e: Exception) {
                _posts.value = Resource.Error(
                    message = e.localizedMessage ?: "Unknown error",
                    title = "Something went wrong"
                )
            }
        }
    }
}
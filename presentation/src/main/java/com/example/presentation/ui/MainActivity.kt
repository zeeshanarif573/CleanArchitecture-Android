package com.example.presentation.ui

import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.common.Resource
import com.example.presentation.R
import com.example.presentation.viewmodel.PostViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val viewModel by viewModels<PostViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        observePosts()
    }

    private fun observePosts() {
        lifecycleScope.launch {
            viewModel.posts.collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        // Show loading indicator
                    }

                    is Resource.Success -> {
                        val posts = result.data
                        for (values in posts)
                            Log.e("title", values.title)
                    }

                    is Resource.Error -> {
                        Log.e("Error", "Error")
                    }
                }
            }
        }
    }
}

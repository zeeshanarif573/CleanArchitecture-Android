package com.example.domain.usecase

import com.example.domain.entity.PostEntity
import com.example.domain.repository.PostRepository

class PostUseCase(private val repository: PostRepository) {
    suspend operator fun invoke(): List<PostEntity> = repository.getPosts()
}
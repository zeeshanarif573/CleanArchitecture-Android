package com.example.domain.repository

import com.example.domain.entity.PostEntity

interface PostRepository {
    suspend fun getPosts(): List<PostEntity>
}
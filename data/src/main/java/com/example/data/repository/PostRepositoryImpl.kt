package com.example.data.repository

import com.example.data.mapper.PostMapper
import com.example.data.service.ApiService
import com.example.domain.entity.PostEntity
import com.example.domain.repository.PostRepository

class PostRepositoryImpl(
    private val apiService: ApiService,
    private val postMapper: PostMapper
): PostRepository {
    override suspend fun getPosts(): List<PostEntity> {
        val dtoList = apiService.getPosts()
        return postMapper.toPostEntityList(dtoList)
    }
}
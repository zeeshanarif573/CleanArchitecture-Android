package com.example.data.mapper

import com.example.data.dtos.PostDto
import com.example.domain.entity.PostEntity

class PostMapper {

    fun toEntity(dto: PostDto): PostEntity {
        return PostEntity(
            id = dto.id,
            title = dto.title,
            body = dto.body
        )
    }

    fun toPostEntityList(postDtoList: List<PostDto>): List<PostEntity> {
        return postDtoList.map { toEntity(it) }
    }
}
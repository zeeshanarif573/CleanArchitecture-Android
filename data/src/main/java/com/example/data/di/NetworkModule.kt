package com.example.data.di

import com.example.data.mapper.PostMapper
import com.example.data.repository.PostRepositoryImpl
import com.example.data.service.ApiService
import com.example.domain.repository.PostRepository
import com.example.domain.usecase.PostUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Singleton
    @Provides
    fun provideRetrofit(): ApiService {
        return Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    @Provides
    fun providePostRepository(
        apiService: ApiService,
        postMapper: PostMapper
    ): PostRepository = PostRepositoryImpl(apiService, postMapper)

    @Provides
    fun provideGetPostsUseCase(repository: PostRepository): PostUseCase =
        PostUseCase(repository)
}
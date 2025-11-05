package com.example.cookbook.di

import com.example.cookbook.data.api.ApiClient
import com.example.cookbook.data.api.SpoonacularApi
import com.example.cookbook.util.Constants.API.Companion.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.Interceptor
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideApiClient(): ApiClient = ApiClient

    @Provides
    @Singleton
    fun provideSpoonacularApi(apiClient: ApiClient): SpoonacularApi =
        apiClient.spoonacularApi

}

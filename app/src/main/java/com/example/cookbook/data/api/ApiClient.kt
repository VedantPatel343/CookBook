package com.example.cookbook.data.api

import com.example.cookbook.util.Constants
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

    private const val API_KEY = "60f5796a7f784e64ad327e9bb97bc82c"

    private val apiKeyInterceptor = Interceptor { chain ->
        val original = chain.request()
        val originalUrl = original.url

        val newUrl = originalUrl.newBuilder()
            .addQueryParameter("apiKey", API_KEY)
            .build()

        val request = original.newBuilder()
            .url(newUrl)
            .build()

        chain.proceed(request)
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(apiKeyInterceptor)
        .build()

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(Constants.API.Companion.BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val spoonacularApi: SpoonacularApi = retrofit.create(SpoonacularApi::class.java)

}
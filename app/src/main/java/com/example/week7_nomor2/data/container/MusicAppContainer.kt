package com.example.week7_nomor2.data.container

import com.example.week7_nomor2.data.repository.MusicRepository
import com.example.week7_nomor2.data.api.MusicApiService
import com.google.gson.GsonBuilder
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MusicAppContainer {
    companion object {
        const val BASE_URL = "https://www.theaudiodb.com/api/v1/json/123/"
    }

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
            .baseUrl(BASE_URL)
            .build()
    }

    private val musicApi: MusicApiService by lazy {
        retrofit.create(MusicApiService::class.java)
    }

    val musicRepository: MusicRepository by lazy {
        MusicRepository(musicApi)
    }
}

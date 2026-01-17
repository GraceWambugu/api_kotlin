package com.example.fetchdata

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetroFitInstance {

    val api: FinalSpaceApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://finalspaceapi.com/api/v0/") // <--- only the root of the API
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FinalSpaceApi::class.java)
    }

}

package com.example.fetchdata
import retrofit2.http.GET

interface FinalSpaceApi {
    @GET("character/")
    suspend fun getCharacters(): List<Character>
}
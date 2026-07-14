package com.example.noyonretro

import retrofit2.Response
import retrofit2.http.GET

interface PostInterface {
    @GET("/posts")
    suspend fun getPosts(): Response<List<Posts>>
}
package com.example.noyonretro

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object Instance {
    val mainURL="https://jsonplaceholder.typicode.com/"
    fun getRetrofitInstance(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(mainURL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    }
    }

package com.example.eios.data.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    val authApi: AuthApi = Retrofit.Builder()
        .baseUrl("https://p.mrsu.ru/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(AuthApi::class.java)

    val userApi: UserApi = Retrofit.Builder()
        .baseUrl("https://papi.mrsu.ru/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(UserApi::class.java)
}
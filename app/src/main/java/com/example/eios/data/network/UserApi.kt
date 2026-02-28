package com.example.eios.data.network

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header

interface UserApi {
    @GET("v1/User")
    suspend fun getUser(
        @Header("Authorization") token: String
    ): Response<UserResponse>
}
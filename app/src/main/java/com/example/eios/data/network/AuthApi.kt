package com.example.eios.data.network

import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface AuthApi {
    @FormUrlEncoded
    @POST("OAuth/Token")
    suspend fun getToken(
        @Field("grant_type")    grantType: String = "password",
        @Field("username")      username: String,
        @Field("password")      password: String,
        @Field("client_id")     clientId: String = "8",
        @Field("client_secret") clientSecret: String = "qweasd"
    ): Response<TokenResponse>
}
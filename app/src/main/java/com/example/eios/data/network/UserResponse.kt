package com.example.eios.data.network

import com.google.gson.annotations.SerializedName

data class UserResponse(
    @SerializedName("FIO")         val fio: String?,
    @SerializedName("StudentCod")  val studentCode: String?,
    @SerializedName("UserName")    val userName: String?,
    @SerializedName("BirthDate")   val birthDate: String?
)
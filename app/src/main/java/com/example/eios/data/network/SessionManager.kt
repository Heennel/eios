package com.example.eios.data.network

import android.content.Context
import androidx.core.content.edit

class SessionManager(context: Context) {
    private val prefs = context.getSharedPreferences("mrsu_session", Context.MODE_PRIVATE)
    fun saveToken(token: String) = prefs.edit { putString("access_token", token) }
    fun getToken(): String? = prefs.getString("access_token", null)
    fun isLoggedIn() = getToken() != null

    fun clearSession() = prefs.edit { clear() }
}
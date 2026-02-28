package com.example.eios

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import com.example.eios.data.network.SessionManager
import com.example.eios.data.network.RetrofitClient
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var tilLogin: TextInputLayout
    private lateinit var tilPassword: TextInputLayout
    private lateinit var etLogin: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var btnLogin: Button
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        if (SessionManager(this).isLoggedIn()) { goToMain(); return }

        tilLogin    = findViewById(R.id.tilLogin)
        tilPassword = findViewById(R.id.tilPassword)
        etLogin     = findViewById(R.id.etLogin)
        etPassword  = findViewById(R.id.etPassword)
        btnLogin    = findViewById(R.id.btnLogin)
        progressBar = findViewById(R.id.progressBar)

        btnLogin.setOnClickListener { attemptLogin() }
    }

    private fun attemptLogin() {
        val login    = etLogin.text?.toString()?.trim() ?: ""
        val password = etPassword.text?.toString()?.trim() ?: ""

        tilLogin.error = null
        tilPassword.error = null

        if (login.isEmpty())    { tilLogin.error    = getString(R.string.error_empty_login);    return }
        if (password.isEmpty()) { tilPassword.error = getString(R.string.error_empty_password); return }

        setLoading(true)

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.authApi.getToken(username = login, password = password)
                if (response.isSuccessful && response.body()?.accessToken != null) {
                    SessionManager(this@LoginActivity).saveToken(response.body()!!.accessToken)
                    goToMain()
                } else {
                    tilPassword.error = getString(R.string.error_invalid_credentials)
                    setLoading(false)
                }
            } catch (e: Exception) {
                tilPassword.error = "Нет подключения к серверу"
                setLoading(false)
            }
        }
    }

    private fun setLoading(loading: Boolean) {
        btnLogin.isEnabled = !loading
        etLogin.isEnabled  = !loading
        etPassword.isEnabled = !loading
        progressBar.visibility = if (loading) View.VISIBLE else View.GONE
    }

    private fun goToMain() {
        startActivity(Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        })
    }
}
package com.example.eios

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.lifecycle.lifecycleScope
import com.example.eios.data.network.SessionManager
import com.example.eios.data.network.RetrofitClient
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val session = SessionManager(this)
        val token = "Bearer ${session.getToken()}"

        val progressBar  = findViewById<ProgressBar>(R.id.progressBar)
        val cardProfile  = findViewById<CardView>(R.id.cardProfile)
        val tvFio        = findViewById<TextView>(R.id.tvFio)
        val tvUsername   = findViewById<TextView>(R.id.tvUsername)
        val tvStudentCode = findViewById<TextView>(R.id.tvStudentCode)
        val tvBirthDate  = findViewById<TextView>(R.id.tvBirthDate)
        val tvAvatar     = findViewById<TextView>(R.id.tvAvatar)
        val btnLogout    = findViewById<Button>(R.id.btnLogout)

        // Выход из аккаунта
        btnLogout.setOnClickListener {
            session.clearSession()
            startActivity(Intent(this, LoginActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            })
        }

        // Загрузка профиля
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.userApi.getUser(token)
                if (response.isSuccessful) {
                    val user = response.body()

                    tvFio.text         = user?.fio ?: "Неизвестно"
                    tvUsername.text    = user?.userName ?: ""
                    tvStudentCode.text = user?.studentCode ?: "—"

                    // Дата рождения — обрезаем время (приходит как "1998-05-09T00:00:00")
                    val rawDate = user?.birthDate ?: ""
                    tvBirthDate.text = if (rawDate.length >= 10) rawDate.substring(0, 10) else rawDate

                    // Первая буква имени в аватар
                    tvAvatar.text = user?.fio?.firstOrNull()?.toString() ?: "?"

                    progressBar.visibility = View.GONE
                    cardProfile.visibility = View.VISIBLE
                }
            } catch (e: Exception) {
                progressBar.visibility = View.GONE
                tvFio.text = "Ошибка загрузки"
            }
        }
    }
}
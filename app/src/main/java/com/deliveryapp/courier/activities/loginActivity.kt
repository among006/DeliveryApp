package com.deliveryapp.courier

import AuthRepository
import AuthViewModel
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.deliveryapp.courier.messages.UserResponse
import com.google.gson.Gson

class LoginActivity : AppCompatActivity() {
    private lateinit var viewModel: AuthViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Инициализация VM (простая)
        val repo = AuthRepository(RetrofitClient.authApi)
        viewModel = ViewModelProvider(this, object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return AuthViewModel(repo) as T
            }
        }).get(AuthViewModel::class.java)

        val phoneField = findViewById<EditText>(R.id.name)
        val passField = findViewById<EditText>(R.id.password)
        val loginBtn = findViewById<Button>(R.id.LOGIN)
        val transportTypeSpinner = findViewById<Spinner>(R.id.spinner)

        loginBtn.setOnClickListener {
            val phone = phoneField.text.toString().trim()
            val pass = passField.text.toString()
            val userType = "COURIER"
            val transportType = transportTypeSpinner.selectedItem.toString()
            if (phone.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Заполните поля", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            viewModel.login(phone, userType, pass, transportType)
        }

        viewModel.user.observe(this) { user ->
            user?.let {
                // Успешный вход — сохраним
                saveUserToPrefs(it)
                Toast.makeText(this, "Успешно: ${it.name ?: it.phoneNumber}", Toast.LENGTH_SHORT).show()
                // перейти на главный экран
            }
        }

        viewModel.error.observe(this) { err ->
            err?.let { Toast.makeText(this, it, Toast.LENGTH_SHORT).show() }
        }
    }

    private fun saveUserToPrefs(user: UserResponse) {
        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
        val editor = prefs.edit()
        val json = Gson().toJson(user)
        editor.putString("user_json", json)
        editor.apply()
    }
}

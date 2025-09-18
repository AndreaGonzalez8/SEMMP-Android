package com.example.seemp

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.seemp.api.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val username = findViewById<EditText>(R.id.username)
        val password = findViewById<EditText>(R.id.password)
        val loginButton = findViewById<Button>(R.id.login_button)
        val registrarse = findViewById<TextView>(R.id.registrarse)

        registrarse.setOnClickListener {
            startActivity(Intent(this, RegistroActivity::class.java))
        }

        loginButton.setOnClickListener {
            val usernameStr = username.text.toString().trim()
            val passwordStr = password.text.toString().trim()

            if (usernameStr.isEmpty() || passwordStr.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val loginData = mapOf(
                "username" to usernameStr,
                "password" to passwordStr
            )

            RetrofitClient.instance.loginUsuario(loginData)
                .enqueue(object : Callback<Map<String, String>> {
                    override fun onResponse(
                        call: Call<Map<String, String>>,
                        response: Response<Map<String, String>>
                    ) {
                        if (response.isSuccessful && response.body()?.get("status") == "ok") {
                            Toast.makeText(
                                this@LoginActivity,
                                response.body()?.get("message"),
                                Toast.LENGTH_SHORT
                            ).show()

                            // Guardar sesión en SharedPreferences
                            val prefs = getSharedPreferences("user_prefs", MODE_PRIVATE)
                            prefs.edit().putString("username", usernameStr).apply()

                            startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                            finish()
                        } else {
                            Toast.makeText(
                                this@LoginActivity,
                                response.body()?.get("message") ?: "Credenciales inválidas",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }

                    override fun onFailure(call: Call<Map<String, String>>, t: Throwable) {
                        Toast.makeText(
                            this@LoginActivity,
                            "Error de conexión: ${t.message}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                })
        }
    }
}

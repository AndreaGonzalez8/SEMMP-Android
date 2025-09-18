package com.example.seemp

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.seemp.api.RetrofitClient
import com.example.seemp.model.Usuario
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RegistroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        val nombre = findViewById<EditText>(R.id.nombre)
        val email = findViewById<EditText>(R.id.email)
        val username = findViewById<EditText>(R.id.username)
        val password = findViewById<EditText>(R.id.password)
        val confirmPassword = findViewById<EditText>(R.id.confirm_password)
        val btnRegistrarse = findViewById<Button>(R.id.btn_registrarse)
        val iniciarSesion = findViewById<TextView>(R.id.iniciarSesion)

        iniciarSesion.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        btnRegistrarse.setOnClickListener {
            val nombreStr = nombre.text.toString()
            val emailStr = email.text.toString()
            val usernameStr = username.text.toString()
            val passwordStr = password.text.toString()
            val confirmPasswordStr = confirmPassword.text.toString()

            if (passwordStr != confirmPasswordStr) {
                Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val usuario = Usuario(
                nombre = nombreStr,
                email = emailStr,
                celular = "",
                rol = "usuario",
                contrasena = passwordStr
            )

            RetrofitClient.instance.registrarUsuario(usuario)
                .enqueue(object : Callback<Map<String, String>> {
                    override fun onResponse(
                        call: Call<Map<String, String>>,
                        response: Response<Map<String, String>>
                    ) {
                        if (response.isSuccessful && response.body()?.get("status") == "ok") {
                            Toast.makeText(
                                this@RegistroActivity,
                                response.body()?.get("message"),
                                Toast.LENGTH_SHORT
                            ).show()
                            startActivity(Intent(this@RegistroActivity, LoginActivity::class.java))
                            finish()
                        } else {
                            Toast.makeText(
                                this@RegistroActivity,
                                response.body()?.get("message") ?: "Error en el registro",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }

                    override fun onFailure(call: Call<Map<String, String>>, t: Throwable) {
                        Toast.makeText(
                            this@RegistroActivity,
                            "Error: ${t.message}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                })
        }
    }
}

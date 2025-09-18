package com.example.seemp.api

import com.example.seemp.model.Usuario
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface ApiService {

    @Headers("Content-Type: application/json")
    @POST("/api/usuarios/registro")
    fun registrarUsuario(@Body usuario: Usuario): Call<Map<String, String>>

    @Headers("Content-Type: application/json")
    @POST("/api/usuarios/login")
    fun loginUsuario(@Body loginData: Map<String, String>): Call<Map<String, String>>
}

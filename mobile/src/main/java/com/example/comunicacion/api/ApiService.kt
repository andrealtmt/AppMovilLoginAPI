package com.example.comunicacion.api

import com.example.comunicacion.models.UsuarioModel
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    // Para API local
    @POST("api/usuarios")
    suspend fun createUser(@Body user: UsuarioModel): Response<UsuarioModel>

    @GET("api/usuarios")
    suspend fun getUsers(): Response<List<UsuarioModel>>

    // Para JSONPlaceholder (usando el mismo modelo)
    @POST("users")
    suspend fun createUserExternal(@Body user: UsuarioModel): Response<UsuarioModel>

    @GET("users")
    suspend fun getUsersExternal(): Response<List<UsuarioModel>>
}

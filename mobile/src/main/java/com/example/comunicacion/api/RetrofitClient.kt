package com.example.comunicacion.api

import android.content.Context
import com.example.comunicacion.models.UsuarioModel
import com.example.comunicacion.repository.UserRepository
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

object RetrofitClient {
    private var userRepository: UserRepository? = null
    private var useExternalApi: Boolean = false

    fun initialize(context: Context, useExternal: Boolean = false) {
        if (userRepository == null) {
            userRepository = UserRepository(context)
        }
        useExternalApi = useExternal
    }

    val apiService: ApiService by lazy {
        if (useExternalApi) {
            Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ApiService::class.java)
        } else {
            LocalApiService(checkNotNull(userRepository) { "RetrofitClient must be initialized with a Context first" })
        }
    }
}

private class LocalApiService(private val repository: UserRepository) : ApiService {
    override suspend fun createUser(user: UsuarioModel): Response<UsuarioModel> = suspendCoroutine { continuation ->
        try {
            val createdUser = repository.createUser(user)
            continuation.resume(Response.success(createdUser))
        } catch (e: Exception) {
            continuation.resume(Response.error(500, okhttp3.ResponseBody.create(null, e.message ?: "Error")))
        }
    }

    override suspend fun getUsers(): Response<List<UsuarioModel>> = suspendCoroutine { continuation ->
        try {
            val users = repository.getAllUsers()
            continuation.resume(Response.success(users))
        } catch (e: Exception) {
            continuation.resume(Response.error(500, okhttp3.ResponseBody.create(null, e.message ?: "Error")))
        }
    }

    override suspend fun createUserExternal(user: UsuarioModel): Response<UsuarioModel> {
        throw NotImplementedError("Solo disponible en modo API externa")
    }

    override suspend fun getUsersExternal(): Response<List<UsuarioModel>> {
        throw NotImplementedError("Solo disponible en modo API externa")
    }
}

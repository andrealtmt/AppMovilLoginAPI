package com.example.comunicacion.models

import android.content.ContentValues
import com.google.gson.annotations.SerializedName

data class UsuarioModel(
    val id: Int,
    @SerializedName("name") var usuario: String?, // Muestra 'name' de JSONPlaceholder como usuario
    @SerializedName("username") var contrasena: String? = null // Muestra 'username' como contraseña
) {
    fun mapForInsert() : ContentValues {
        return ContentValues().apply {
            put("usuario", usuario)
            put("contrasena", contrasena)
        }
    }
    fun mapForUpdate() : ContentValues {
        return ContentValues().apply {
            put("usuario", usuario)
            put("contrasena", contrasena)
        }
    }
}
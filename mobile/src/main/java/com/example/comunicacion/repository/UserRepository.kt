package com.example.comunicacion.repository

import android.content.Context
import com.example.comunicacion.dao.UsuariosDao
import com.example.comunicacion.models.UsuarioModel

class UserRepository(context: Context) {
    private val usuariosDao = UsuariosDao(context)

    fun getAllUsers(): List<UsuarioModel> {
        return usuariosDao.getAll()
    }

    fun createUser(user: UsuarioModel): UsuarioModel {
        // Verificar si el usuario ya existe
        val existingUser = usuariosDao.getByUsername(user.usuario ?: "")
        if (existingUser != null) {
            throw Exception("Ya existe un usuario con ese nombre")
        }
        
        // Insertar el nuevo usuario
        usuariosDao.insert(user)
        
        // Retornar el usuario creado con su ID
        return usuariosDao.getByUsername(user.usuario ?: "")!!
    }
}

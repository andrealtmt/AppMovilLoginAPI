package com.example.comunicacion.dao

import android.content.Context
import android.database.Cursor
import com.example.comunicacion.config.DbConnection
import com.example.comunicacion.models.UsuarioModel

class UsuariosDao(context: Context) {
    private val dbConn = DbConnection(context)
    private val tableName = "usuarios"
    fun insert(data: UsuarioModel) {
        val db = dbConn.writableDatabase
        val registrado = db.insert(tableName, null, data.mapForInsert())
        db.close()
    }
    fun update(data: UsuarioModel) {
        val db = dbConn.writableDatabase
        db.update(tableName, data.mapForUpdate(), "id=?", arrayOf(data.id.toString()))
        db.close()
    }

    fun delete(data: UsuarioModel) {
        val db = dbConn.writableDatabase
        db.delete(tableName, "id=?", arrayOf(data.id.toString()))
        db.close()
    }
    fun getAll(): List<UsuarioModel> {
        val db = dbConn.readableDatabase
        val cursor: Cursor = db.rawQuery("SELECT * FROM $tableName", null)
        val data = mutableListOf<UsuarioModel>()
        with(cursor) {
            while (moveToNext()) {
                val item = UsuarioModel(
                    getInt(getColumnIndexOrThrow("id")),
                    getString(getColumnIndexOrThrow("usuario")),
                    getString(getColumnIndexOrThrow("contrasena"))
                )
                data.add(item)
            }
            close()
        }
        db.close()
        return data
    }

    fun getById(pId: Int): UsuarioModel? {
        val db = dbConn.readableDatabase
        val cursor: Cursor = db.rawQuery("SELECT * FROM $tableName WHERE id=?", arrayOf(pId.toString()))
        val data = mutableListOf<UsuarioModel>()
        with(cursor) {
            while (moveToNext()) {
                val item = UsuarioModel(
                    getInt(getColumnIndexOrThrow("id")),
                    getString(getColumnIndexOrThrow("usuario")),
                    getString(getColumnIndexOrThrow("contrasena"))
                )
                data.add(item)
            }
            close()
        }
        db.close()
        if(data.isEmpty())
            return data.first()
        return null
    }

    fun getByUsername(pUsername: String): UsuarioModel? {
        val db = dbConn.readableDatabase
        val cursor: Cursor = db.rawQuery("SELECT * FROM $tableName WHERE usuario=?", arrayOf(pUsername))
        val data = mutableListOf<UsuarioModel>()
        with(cursor) {
            while (moveToNext()) {
                val item = UsuarioModel(
                    getInt(getColumnIndexOrThrow("id")),
                    getString(getColumnIndexOrThrow("usuario")),
                    getString(getColumnIndexOrThrow("contrasena"))
                )
                data.add(item)
            }
            close()
        }
        db.close()
        if(!data.isEmpty())
            return data.first()
        return null
    }
}
package com.example.comunicacion.config

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log

class DbConnection(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    companion object { // Configuración inicial de la BD
        private const val DATABASE_VERSION = 1
        private const val DATABASE_NAME = "IDGSDB.db"
    }
    override fun onCreate(db: SQLiteDatabase?) { // Método tras la creación de la BD
        db?.execSQL("CREATE TABLE usuarios (id INTEGER PRIMARY KEY, usuario TEXT, contrasena TEXT)")
    }
    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        if(newVersion == 1){
            Log.i("ANDY","EJECUTANDO VERSIÓN 1 DE BD")
        }
    }
}
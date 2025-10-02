package com.example.comunicacion.utils

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.lang.reflect.Type

/**
 * Clase utilitaria para guardar y recuperar objetos en SharedPreferences usando Gson
 */
class PreferenceManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    private val gson = Gson()

    companion object {
        private const val PREF_NAME = "ComunicacionPrefs"
    }

    /**
     * Guarda un objeto en las preferencias
     * @param key La clave para almacenar el objeto
     * @param value El objeto a almacenar
     */
    fun <T> saveObject(key: String, value: T) {
        val editor = prefs.edit()
        val json = gson.toJson(value)
        editor.putString(key, json)
        editor.apply()
    }

    /**
     * Recupera un objeto de las preferencias
     * @param key La clave con la que se almacenó el objeto
     * @param classOfT La clase del objeto
     * @return El objeto recuperado o null si no existe
     */
    fun <T> getObject(key: String, classOfT: Class<T>): T? {
        val json = prefs.getString(key, null) ?: return null
        return try {
            gson.fromJson(json, classOfT)
        } catch (e: Exception) {
            null
        }
    }

    /**
     * Recupera una lista de objetos de las preferencias
     * @param key La clave con la que se almacenó la lista
     * @param typeOfT El tipo de los objetos en la lista
     * @return La lista recuperada o una lista vacía si no existe
     */
    fun <T> getObjectList(key: String, typeOfT: Type): List<T> {
        val json = prefs.getString(key, null) ?: return emptyList()
        return try {
            gson.fromJson(json, typeOfT)
        } catch (e: Exception) {
            emptyList()
        }
    }

    /**
     * Método de ayuda para crear un TypeToken para listas
     * @return Un TypeToken para una lista de objetos del tipo T
     */
    inline fun <reified T> typeToken(): Type {
        return object : TypeToken<List<T>>() {}.type
    }

    /**
     * Guarda un valor primitivo en las preferencias
     */
    fun saveString(key: String, value: String) {
        prefs.edit().putString(key, value).apply()
    }

    fun saveInt(key: String, value: Int) {
        prefs.edit().putInt(key, value).apply()
    }

    fun saveBoolean(key: String, value: Boolean) {
        prefs.edit().putBoolean(key, value).apply()
    }

    fun saveLong(key: String, value: Long) {
        prefs.edit().putLong(key, value).apply()
    }

    /**
     * Recupera un valor primitivo de las preferencias
     */
    fun getString(key: String, defaultValue: String = ""): String {
        return prefs.getString(key, defaultValue) ?: defaultValue
    }

    fun getInt(key: String, defaultValue: Int = 0): Int {
        return prefs.getInt(key, defaultValue)
    }

    fun getBoolean(key: String, defaultValue: Boolean = false): Boolean {
        return prefs.getBoolean(key, defaultValue)
    }

    fun getLong(key: String, defaultValue: Long = 0L): Long {
        return prefs.getLong(key, defaultValue)
    }

    /**
     * Elimina una clave de las preferencias
     */
    fun remove(key: String) {
        prefs.edit().remove(key).apply()
    }

    /**
     * Limpia todas las preferencias
     */
    fun clear() {
        prefs.edit().clear().apply()
    }
}

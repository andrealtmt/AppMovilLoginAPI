package com.example.comunicacion.utils

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.reflect.TypeToken
import java.lang.reflect.Type

/**
 * Clase utilitaria para manejar la serialización y deserialización de objetos usando Gson
 */
object GsonUtils {
    private val gson: Gson by lazy {
        GsonBuilder().setPrettyPrinting().create()
    }

    /**
     * Convierte un objeto a su representación JSON
     * @param obj El objeto a convertir
     * @return La cadena JSON
     */
    fun toJson(obj: Any): String {
        return gson.toJson(obj)
    }

    /**
     * Convierte una cadena JSON a un objeto del tipo especificado
     * @param json La cadena JSON
     * @param classOfT La clase del objeto a crear
     * @return El objeto creado
     */
    fun <T> fromJson(json: String, classOfT: Class<T>): T {
        return gson.fromJson(json, classOfT)
    }

    /**
     * Convierte una cadena JSON a una lista de objetos del tipo especificado
     * @param json La cadena JSON
     * @param typeOfT El tipo del objeto a crear
     * @return La lista de objetos creados
     */
    fun <T> fromJsonArray(json: String, typeOfT: Type): List<T> {
        return gson.fromJson(json, typeOfT)
    }

    /**
     * Método de ayuda para crear un TypeToken para listas
     * @return Un TypeToken para una lista de objetos del tipo T
     */
    inline fun <reified T> typeToken(): Type {
        return object : TypeToken<List<T>>() {}.type
    }
}

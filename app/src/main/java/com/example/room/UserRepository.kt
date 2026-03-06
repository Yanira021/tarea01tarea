package com.example.room

class UserRepository(private val userDao: UserDao) {

    suspend fun processAndSave(rawName: String): String {

        // 1. Limpiar espacios
        val cleanName = rawName.trim()

        if (cleanName.isEmpty()) {
            return "El nombre no puede estar vacío"
        }

        // 2. Convertir a MAYÚSCULAS
        val upperName = cleanName.uppercase()

        // 3. Guardar en la base de datos
        userDao.insert(User(name = upperName))

        return "Guardado como: $upperName"
    }
}
package com.example.discapacidad.data

data class TextoGuardado(
    val userEmail: String,
    val texto: String,
    val fecha: Long = System.currentTimeMillis()
)

object TextoRepository {
    private val textos = mutableListOf<TextoGuardado>()

    fun guardar(userEmail: String, texto: String) {
        textos.add(TextoGuardado(userEmail, texto))
    }

    fun getByUser(userEmail: String): List<TextoGuardado> {
        return textos.filter { it.userEmail == userEmail }
    }

    fun getLast(userEmail: String): TextoGuardado? {
        return textos.filter { it.userEmail == userEmail }.maxByOrNull { it.fecha }
    }

    fun delete(texto: TextoGuardado) {
        textos.remove(texto)
    }

    fun deleteAllByUser(userEmail: String) {
        textos.removeIf { it.userEmail == userEmail }
    }
}

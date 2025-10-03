package com.example.discapacidad.data

import com.example.discapacidad.models.User

object UserRepository {
    private val users = mutableListOf<User>()

    init {
        users.addAll(listOf(
            User("user1@test.com", "123456", "Usuario Uno"),
            User("user2@test.com", "123456", "Usuario Dos"),
            User("user3@test.com", "123456", "Usuario Tres"),
            User("user4@test.com", "123456", "Usuario Cuatro"),
            User("user5@test.com", "123456", "Usuario Cinco")
        ))
    }

    fun addUser(user: User) {
        users.add(user)
    }

    fun findUser(email: String, password: String): User? {
        return users.find { it.email == email && it.password == password }
    }

    fun emailExists(email: String): Boolean {
        return users.any { it.email == email }
    }

    fun updateUser(email: String, newUser: User): Boolean {
        val index = users.indexOfFirst { it.email == email }
        return if (index != -1) {
            users[index] = newUser
            true
        } else false
    }

    fun deleteUser(email: String): Boolean {
        return users.removeIf { it.email == email }
    }

    fun getAllUsers(): List<User> = users.toList()
}
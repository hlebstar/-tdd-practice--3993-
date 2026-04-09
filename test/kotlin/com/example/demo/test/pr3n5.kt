package com.example.demo.test


class UserService {
    // Метод ищет имя в списке
    fun findByName(name: String): String? {
        val users = listOf<String>()
        return users.find { it == name }
    }
}
package com.example.demo.test

class User(val name: String)

class UserFactory {
    fun createUser(name: String): User {
        return User(name)
    }
}
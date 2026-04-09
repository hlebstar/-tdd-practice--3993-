package com.example.demo.test

class LogService {
    fun getLogs(): List<String> {
        // Возвращаем список строк согласно условию
        return listOf("TAG: /tag/", "LEVEL: error", "Time: 18:00")
    }
}

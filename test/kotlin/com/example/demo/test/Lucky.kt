package com.example.demo.test

    fun isLucky(number: Int): Boolean {
        if (number < 0 || number > 999999) return false

        val s = number.toString().padStart(6, '0')

        val sum1 = s[0].toString().toInt() + s[1].toString().toInt() + s[2].toString().toInt()
        val sum2 = s[3].toString().toInt() + s[4].toString().toInt() + s[5].toString().toInt()

        return sum1 == sum2
    }




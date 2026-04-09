package com.example.demo.test

fun isPalindrome(number: Int): Boolean {
    if (number < 0) return false
    val s = number.toString()
    return s == s.reversed()
}

fun checkTwoNumbers(num1: Int, num2: Int): Boolean {
    return isPalindrome(num1) || isPalindrome(num2)
}


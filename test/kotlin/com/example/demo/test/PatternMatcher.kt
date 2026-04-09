package com.example.demo.test

object PatternMatcher {
    fun matchesPattern(text: String, pattern: String): Boolean {

        if (text.length != pattern.length) {
            return false
        }

        for (i in text.indices) {
            if (pattern[i] != '?' && pattern[i] != text[i]) {
                return false
            }
        }
        return true
    }

}
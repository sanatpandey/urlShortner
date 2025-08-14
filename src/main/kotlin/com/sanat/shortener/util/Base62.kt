package com.sanat.shortener.util

object Base62 {
    private const val ALPHABET = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ"
    private val BASE = ALPHABET.length

    fun encode(num: Long): String {
        if (num == 0L) return "0"
        var n = num
        val sb = StringBuilder()
        while (n > 0) {
            val rem = (n % BASE).toInt()
            sb.append(ALPHABET[rem])
            n /= BASE
        }
        return sb.reverse().toString()
    }
}

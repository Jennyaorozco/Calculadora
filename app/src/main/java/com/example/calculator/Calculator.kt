package com.example.calculator

class Calculator {
    fun add(a: Int, b: Int): Int = a + b
    fun subtract(a: Int, b: Int): Int = a - b
    fun multiply(a: Int, b: Int): Int = (a * b)
    fun divide(a: Int, b: Int): Double {
        require(b != 0) { "Divisor no puede ser cero" }
        return a.toDouble() / b
    }
}
package com.example.calculator

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class CalculatorTest {

    private lateinit var calculator: Calculator

    @Before
    fun setUp() {
        calculator = Calculator()
    }

    @Test
    fun `suma de dos positivos retorna resultado correcto`() {
        val result = calculator.add(3, 7)
        assertEquals(10, result)
    }

    @Test
    fun `resta retorna valor negativo si primer numero es menor`() {
        val result = calculator.subtract(2, 5)
        assertEquals(-3, result)
    }

    @Test
    fun `multiplicacion por cero siempre retorna cero`() {
        assertEquals(0, calculator.multiply(999, 0))
    }

    @Test
    fun `division correcta entre dos enteros`() {
        val result = calculator.divide(10, 4)
        assertEquals(2.5, result, 0.001)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `division por cero lanza excepcion`() {
        calculator.divide(5, 0)
    }

}
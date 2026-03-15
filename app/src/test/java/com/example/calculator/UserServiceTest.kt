package com.example.calculator

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.times
import org.mockito.kotlin.any
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class UserServiceTest {

    private val mockRepository: UserRepository = mock()
    private lateinit var userService: UserService

    @Before
    fun setUp() {
        userService = UserService(mockRepository)
    }

    @Test
    fun `retorna usuario por defecto cuando el id no existe`() {
        // Given
        whenever(mockRepository.findById(99)).thenReturn(null)

        // When
        val result = userService.getUserOrDefault(99)

        // Then
        assertEquals("Invitado", result.name)
        verify(mockRepository).findById(99)
    }

    @Test
    fun `retorna usuario real cuando el id existe`() {
        val fakeUser = User(1, "Daniel", "daniel@test.com")
        whenever(mockRepository.findById(1)).thenReturn(fakeUser)

        val result = userService.getUserOrDefault(1)

        assertEquals("Daniel", result.name)
        assertEquals("daniel@test.com", result.email)
    }

    @Test
    fun `registro exitoso retorna mensaje correcto`() {
        val newUser = User(2, "Ana", "ana@test.com")
        whenever(mockRepository.save(newUser)).thenReturn(true)

        val message = userService.registerUser(newUser)

        assertEquals("Usuario Ana registrado exitosamente", message)
        verify(mockRepository, times(1)).save(newUser)
    }

    @Test
    fun `fallo en repositorio retorna mensaje de error`() {
        val newUser = User(3, "Carlos", "carlos@test.com")
        whenever(mockRepository.save(any())).thenReturn(false)

        val message = userService.registerUser(newUser)

        assertTrue(message.contains("Error"))
    }

    @Test
    fun `countUsers delega correctamente al repositorio`() {
        whenever(mockRepository.findAll()).thenReturn(listOf(
            User(1, "A", "a@test.com"),
            User(2, "B", "b@test.com")
        ))

        assertEquals(2, userService.countUsers())
        verify(mockRepository).findAll()
    }
}
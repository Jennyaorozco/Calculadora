package com.example.calculator

class UserService(private val repository: UserRepository) {

    fun getUserOrDefault(id: Int): User {
        return repository.findById(id)
            ?: User(id = -1, name = "Invitado", email = "guest@example.com")
    }

    fun registerUser(user: User): String {
        return if (repository.save(user)) {
            "Usuario ${user.name} registrado exitosamente"
        } else {
            "Error al registrar usuario"
        }
    }

    fun countUsers(): Int = repository.findAll().size
}
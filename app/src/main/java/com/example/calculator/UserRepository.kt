package com.example.calculator

interface UserRepository {
    fun findById(id: Int): User?
    fun save(user: User): Boolean
    fun findAll(): List<User>
}
package com.example.calculator.acceptance

import com.intuit.karate.junit5.Karate
import org.junit.jupiter.api.Tag

class UsersApiRunner {

    @Karate.Test
    @Tag("acceptance")
    fun usersApi(): Karate {
        return Karate.run("users_api")
            .relativeTo(UsersApiRunner::class.java)
    }
}
package com.husseinrasti.app.service

import com.husseinrasti.app.auth.JwtConfig
import com.husseinrasti.app.auth.hashPassword
import com.husseinrasti.app.auth.verifyPassword
import com.husseinrasti.app.model.LoginRequest
import com.husseinrasti.app.model.SignupRequest
import com.husseinrasti.app.model.User
import com.husseinrasti.app.repository.UserRepository
import java.util.UUID

class AuthService(private val userRepository: UserRepository) {

    fun signup(request: SignupRequest): String {
        val user = User(
            id = UUID.randomUUID().toString(),
            name = request.name,
            email = request.email,
            passwordHash = hashPassword(request.password)
        )

        userRepository.create(user)

        return JwtConfig.generateToken(user.id)
    }

    fun login(request: LoginRequest): String {
        val user = userRepository.findByEmail(request.email)
            ?: throw RuntimeException("User not found")

        if (verifyPassword(
                password = request.password,
                hashedPassword = user.passwordHash
            ).not()
        ) {
            throw RuntimeException("Invalid password")
        }

        return JwtConfig.generateToken(user.id)
    }
}
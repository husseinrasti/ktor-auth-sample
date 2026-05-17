package com.husseinrasti.app.service

import com.husseinrasti.app.security.JwtService
import com.husseinrasti.app.error.UnauthorizedException
import com.husseinrasti.app.model.LoginRequest
import com.husseinrasti.app.model.SignupRequest
import com.husseinrasti.app.model.User
import com.husseinrasti.app.repository.UserRepository
import com.husseinrasti.app.utils.PasswordHasher
import java.util.UUID

class AuthService(
    private val userRepository: UserRepository,
    private val jwtService: JwtService
) {

    fun signup(request: SignupRequest): String {
        val user = User(
            id = UUID.randomUUID().toString(),
            name = request.name,
            email = request.email,
            passwordHash = PasswordHasher.hash(request.password)
        )

        userRepository.create(user)

        return jwtService.generateToken(user.id)
    }

    fun login(request: LoginRequest): String {
        val user = userRepository.findByEmail(request.email)
            ?: throw RuntimeException("User not found")

        val isValid = PasswordHasher.verify(
            password = request.password,
            hashedPassword = user.passwordHash
        )

        if (!isValid) {
            throw UnauthorizedException("Invalid credentials")
        }

        return jwtService.generateToken(user.id)
    }
}
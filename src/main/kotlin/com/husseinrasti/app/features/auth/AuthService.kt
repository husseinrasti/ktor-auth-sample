package com.husseinrasti.app.features.auth

import com.husseinrasti.app.error.NotFoundException
import com.husseinrasti.app.error.UnauthorizedException
import com.husseinrasti.app.features.user.User
import com.husseinrasti.app.features.user.UserRepository
import com.husseinrasti.app.security.JwtService
import com.husseinrasti.app.utils.PasswordHasher

class AuthService(
    private val userRepository: UserRepository,
    private val jwtService: JwtService
) {

    fun signup(request: SignupRequest) {

        validateSignup(request)

        val user = User(
            id = "",
            name = request.name,
            email = request.email,
            passwordHash = PasswordHasher.hash(request.password)
        )

        userRepository.create(user)
    }

    fun login(request: LoginRequest): AuthResponse {
        val user = userRepository.findByEmail(request.email)
            ?: throw NotFoundException("User not found")

        val isValid = PasswordHasher.verify(
            password = request.password,
            hashedPassword = user.passwordHash
        )

        if (!isValid) {
            throw UnauthorizedException("Invalid credentials")
        }

        val accessToken = jwtService.generateToken(user.id)
        val refreshToken = jwtService.generateRefreshToken()

        jwtService.saveRefreshToken(userId = user.id, refreshToken = refreshToken)

        return AuthResponse(
            accessToken = accessToken.first,
            refreshToken = refreshToken,
            expiresAt = accessToken.second,
        )
    }

    fun refresh(refreshToken: String): AuthResponse {
        val userId = jwtService.validateRefreshToken(refreshToken)
            ?: throw UnauthorizedException("Invalid credentials")

        val accessToken = jwtService.generateToken(userId)

        return AuthResponse(
            accessToken = accessToken.first,
            refreshToken = refreshToken,
            expiresAt = accessToken.second,
        )
    }

    fun logout(accessToken: String) {
        jwtService.deleteRefreshToken(accessToken)
    }
}
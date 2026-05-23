package com.husseinrasti.app.features.auth

import com.husseinrasti.app.error.NotFoundException
import com.husseinrasti.app.error.UnauthorizedException
import com.husseinrasti.app.features.user.User
import com.husseinrasti.app.features.user.UserRepository
import com.husseinrasti.app.security.TokenService
import com.husseinrasti.app.utils.PasswordHasher
import org.koin.core.annotation.Singleton

interface AuthService {
    fun signup(request: SignupRequest)
    fun login(request: LoginRequest, userAgent: String?, ip: String): AuthResponse
    fun refresh(refreshToken: String): AuthResponse
    fun logout(accessToken: String)
}

@Singleton
class AuthServiceImpl(
    private val userRepository: UserRepository,
    private val tokenService: TokenService
) : AuthService {

    override fun signup(request: SignupRequest) {

        validateSignup(request)

        val user = User(
            id = "",
            name = request.name,
            email = request.email,
            passwordHash = PasswordHasher.hash(request.password)
        )

        userRepository.create(user)
    }

    override fun login(request: LoginRequest, userAgent: String?, ip: String): AuthResponse {
        val user = userRepository.findByEmail(request.email)
            ?: throw NotFoundException("User not found")

        val isValid = PasswordHasher.verify(
            password = request.password,
            hashedPassword = user.passwordHash
        )

        if (!isValid) {
            throw UnauthorizedException("Invalid credentials")
        }

        val (accessToken, expiresAt) = tokenService.generateToken(user.id)
        val (refreshToken, _) = tokenService.createSession(
            userId = user.id,
            userAgent = userAgent,
            ip = ip,
        )

        return AuthResponse(
            accessToken = accessToken,
            refreshToken = refreshToken,
            expiresAt = expiresAt,
        )
    }

    override fun refresh(refreshToken: String): AuthResponse {
        val (userId, newToken) = tokenService.validateAndRotate(refreshToken)

        val (accessToken, expiresAt) = tokenService.generateToken(userId)

        return AuthResponse(
            accessToken = accessToken,
            refreshToken = newToken,
            expiresAt = expiresAt,
        )
    }

    override fun logout(accessToken: String) {
        tokenService.deleteSessionByRefreshToken(accessToken)
    }
}
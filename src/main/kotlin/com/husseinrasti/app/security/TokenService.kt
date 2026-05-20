package com.husseinrasti.app.security

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.husseinrasti.app.config.JwtConfig
import com.husseinrasti.app.database.redis.RedisClient
import com.husseinrasti.app.error.UnauthorizedException
import java.util.Date
import java.util.UUID

class TokenService(
    private val config: JwtConfig
) {

    fun generateToken(userId: String): Pair<String, Long> {
        val token = JWT.create()
            .withIssuer(config.issuer)
            .withAudience(config.audience)
            .withClaim("userId", userId)
            .withExpiresAt(Date(System.currentTimeMillis() + config.accessTokenExpiresAt * 1000))
            .sign(Algorithm.HMAC256(config.secret))

        return token to config.accessTokenExpiresAt
    }

    fun generateRefreshToken(): String {
        return UUID.randomUUID().toString()
    }

    fun saveRefreshToken(userId: String, refreshToken: String) {
        RedisClient.set("refresh:$refreshToken", userId, config.refreshTokenExpiresAt)
    }

    fun validateAndRotate(oldToken: String): Pair<String, String> {
        val userId = RedisClient.get("refresh:$oldToken")
            ?: throw UnauthorizedException("Invalid refresh token")

        deleteRefreshToken(oldToken)

        val newToken = generateRefreshToken()
        saveRefreshToken(userId = userId, refreshToken = newToken)

        return userId to newToken
    }

    fun deleteRefreshToken(token: String) {
        RedisClient.delete("refresh:$token")
    }

}
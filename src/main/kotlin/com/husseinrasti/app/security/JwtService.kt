package com.husseinrasti.app.security

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.husseinrasti.app.config.JwtConfig
import com.husseinrasti.app.database.redis.RedisConfig
import java.util.Date
import java.util.UUID

class JwtService(
    private val config: JwtConfig
) {

    fun generateToken(userId: String): Pair<String, Long> {
        val token = JWT.create()
            .withIssuer(config.issuer)
            .withAudience(config.audience)
            .withClaim("userId", userId)
            .withExpiresAt(Date(System.currentTimeMillis() + config.accessTokenExpireAt * 1000))
            .sign(Algorithm.HMAC256(config.secret))

        return token to config.accessTokenExpireAt
    }

    fun generateRefreshToken(): String {
        return UUID.randomUUID().toString()
    }

    fun saveRefreshToken(userId: String, refreshToken: String) {
        RedisConfig.set("refresh:$refreshToken", userId, config.refreshTokenExpireAt)
    }

    fun validateRefreshToken(token: String): String? {
        return RedisConfig.get("refresh:$token")
    }

    fun deleteRefreshToken(token: String) {
        RedisConfig.delete("refresh:$token")
    }

}
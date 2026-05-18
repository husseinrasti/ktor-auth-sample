package com.husseinrasti.app.security

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.husseinrasti.app.config.JwtConfig
import java.util.Date

class JwtService(
    private val config: JwtConfig
) {

    fun generateToken(userId: String): String {
        return JWT.create()
            .withIssuer(config.issuer)
            .withAudience(config.audience)
            .withClaim("userId", userId)
            .withExpiresAt(Date(System.currentTimeMillis() + VALIDITY_MS))
            .sign(Algorithm.HMAC256(config.secret))
    }

    companion object {
        private const val VALIDITY_MS = 36_000_00 * 24 // 1 day
    }

}
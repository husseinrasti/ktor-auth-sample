package com.husseinrasti.app.security

import com.auth0.jwt.JWT
import com.auth0.jwt.JWTVerifier
import com.auth0.jwt.algorithms.Algorithm
import java.util.Date

class JwtService {

    private val algorithm = Algorithm.HMAC256(SECRET_KEY)

    fun generateToken(userId: String): String {
        return JWT.create()
            .withIssuer(ISSUER)
            .withAudience(AUDIENCE)
            .withClaim("userId", userId)
            .withExpiresAt(Date(System.currentTimeMillis() + VALIDITY_MS))
            .sign(algorithm)
    }

    fun verifier(): JWTVerifier = JWT
        .require(algorithm)
        .withIssuer(ISSUER)
        .withAudience(AUDIENCE)
        .build()


    companion object {
        private const val SECRET_KEY = "super-secret-change-this"
        private const val ISSUER = "ktor_backend"
        private const val AUDIENCE = "ktor_users"
        private const val VALIDITY_MS = 36_000_00 * 24 // 1 day
    }
}
package com.husseinrasti.app.config

data class JwtConfig(
    val secret: String,
    val issuer: String,
    val audience: String,
    val realm: String,
    val refreshTokenExpiresAt: Long,
    val accessTokenExpiresAt: Long
)

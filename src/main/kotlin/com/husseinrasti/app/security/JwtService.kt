package com.husseinrasti.app.security

class JwtService {

    fun generateToken(userId: String): String {
        return JwtConfig.generateToken(userId)
    }

}
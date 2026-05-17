package com.husseinrasti.app.security

import io.ktor.server.auth.jwt.JWTPrincipal

object JwtUtils {

    fun getUserIdFromToken(principal: JWTPrincipal?): String? {
        return principal?.payload?.getClaim("userId")?.asString()
    }

}
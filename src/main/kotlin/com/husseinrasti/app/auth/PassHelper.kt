package com.husseinrasti.app.auth

import at.favre.lib.crypto.bcrypt.BCrypt

fun hashPassword(password: String): String {
    return BCrypt.withDefaults()
        .hashToString(12, password.toCharArray())
}

fun verifyPassword(password: String, hashedPassword: String): Boolean {
    return BCrypt.verifyer()
        .verify(password.toCharArray(), hashedPassword)
        .verified
}
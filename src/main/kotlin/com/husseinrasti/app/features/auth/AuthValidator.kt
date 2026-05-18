package com.husseinrasti.app.features.auth

import com.husseinrasti.app.error.BadRequestException

fun validateSignup(request: SignupRequest) {
    if (request.email.isBlank()) {
        throw BadRequestException("Email cannot be empty")
    }

    if (request.password.length < 6) {
        throw BadRequestException("Password too weak")
    }
}
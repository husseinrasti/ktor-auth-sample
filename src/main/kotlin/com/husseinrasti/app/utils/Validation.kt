package com.husseinrasti.app.utils

import com.husseinrasti.app.error.BadRequestException
import com.husseinrasti.app.features.auth.SignupRequest

fun validateSignup(request: SignupRequest) {
    if (request.email.isBlank()) {
        throw BadRequestException("Email cannot be empty")
    }

    if (request.password.length < 6) {
        throw BadRequestException("Password too weak")
    }
}
package com.husseinrasti.app.validation

import com.husseinrasti.app.error.BadRequestException
import com.husseinrasti.app.model.SignupRequest

object AuthValidator {

    fun validateSignup(request: SignupRequest) {
        if (request.email.isBlank()) {
            throw BadRequestException("Email cannot be empty")
        }

        if (request.password.length < 6) {
            throw BadRequestException("Password too weak")
        }
    }
}
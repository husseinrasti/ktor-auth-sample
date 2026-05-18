package com.husseinrasti.app.features.user

import java.util.UUID

class UserService(private val userRepository: UserRepository) {

    fun findById(userId: UUID): User? {
        return userRepository.findById(userId)
    }

}
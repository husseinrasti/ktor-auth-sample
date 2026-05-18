package com.husseinrasti.app.features.user

import com.husseinrasti.app.features.user.UserRepository

class UserService(private val userRepository: UserRepository) {

    fun findById(userId: String): User? {
        return userRepository.findById(userId)
    }

}
package com.husseinrasti.app.service

import com.husseinrasti.app.model.User
import com.husseinrasti.app.repository.UserRepository

class UserService(private val userRepository: UserRepository) {

    fun findById(userId: String): User? {
        return userRepository.findById(userId)
    }

}
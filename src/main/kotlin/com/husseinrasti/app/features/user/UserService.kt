package com.husseinrasti.app.features.user

import java.util.UUID

class UserService(private val userRepository: UserRepository) {

    fun findById(userId: UUID): User? {
        return userRepository.findById(userId)
    }

    fun getUsers(page: Int, size: Int): List<User> {
        val offset = (page - 1L) * size
        return userRepository.findAll(offset = offset, limit = size)
    }

    fun getFilteredUsers(email: String?, sortDesc: Boolean): List<User> {
        return userRepository.findFiltered(email = email, sortDesc = sortDesc)
    }

}
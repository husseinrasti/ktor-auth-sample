package com.husseinrasti.app.features.user

import org.koin.core.annotation.Singleton
import java.util.UUID

interface UserService {
    fun findById(userId: UUID): User?
    fun getUsers(page: Int, size: Int): List<User>
    fun getFilteredUsers(email: String?, sortDesc: Boolean): List<User>
}

@Singleton
class UserServiceImpl(private val userRepository: UserRepository) : UserService {

    override fun findById(userId: UUID): User? {
        return userRepository.findById(userId)
    }

    override fun getUsers(page: Int, size: Int): List<User> {
        val offset = (page - 1L) * size
        return userRepository.findAll(offset = offset, limit = size)
    }

    override fun getFilteredUsers(email: String?, sortDesc: Boolean): List<User> {
        return userRepository.findFiltered(email = email, sortDesc = sortDesc)
    }

}
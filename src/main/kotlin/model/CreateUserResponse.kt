package model

import kotlinx.serialization.Serializable

@Serializable
data class CreateUserResponse(
    val message: String,
    val user: CreateUserRequest,
)

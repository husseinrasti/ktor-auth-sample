package com.husseinrasti.app.model

import kotlinx.serialization.Serializable

@Serializable
data class Session(
    val sessionId: String,
    val userId: String,
    val refreshToken: String,
    val userAgent: String?,
    val ip: String?,
    val createdAt: Long,
    val expiresAt: Long
)
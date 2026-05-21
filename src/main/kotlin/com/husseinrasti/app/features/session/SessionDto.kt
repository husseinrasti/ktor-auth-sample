package com.husseinrasti.app.features.session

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

@Serializable
data class SessionResponse(
    val sessionId: String,
    val userAgent: String?,
    val ip: String?,
    val createdAt: Long,
)

fun Session.toResponse() = SessionResponse(
    sessionId = sessionId,
    userAgent = userAgent,
    ip = ip,
    createdAt = createdAt,
)
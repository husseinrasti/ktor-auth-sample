package com.husseinrasti.app.security

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.husseinrasti.app.config.JwtConfig
import com.husseinrasti.app.database.redis.RedisClient
import com.husseinrasti.app.error.UnauthorizedException
import com.husseinrasti.app.features.session.Session
import java.util.Date
import java.util.UUID

class TokenService(
    private val config: JwtConfig
) {

    fun generateToken(userId: String): Pair<String, Long> {
        val token = JWT.create()
            .withIssuer(config.issuer)
            .withAudience(config.audience)
            .withClaim("userId", userId)
            .withExpiresAt(Date(System.currentTimeMillis() + config.accessTokenExpiresAt * 1000))
            .sign(Algorithm.HMAC256(config.secret))

        return token to config.accessTokenExpiresAt
    }

    fun generateRefreshToken(): String {
        return UUID.randomUUID().toString()
    }

    fun saveRefreshToken(value: String, refreshToken: String) {
        RedisClient.set(
            key = "refresh:$refreshToken",
            value = value,
            ttlSeconds = config.refreshTokenExpiresAt
        )
    }

    fun deleteRefreshToken(token: String) {
        RedisClient.delete("refresh:$token")
    }

    fun validateAndRotate(oldToken: String): Pair<String, String> {
        val sessionId = RedisClient.get("refresh:$oldToken")
            ?: throw UnauthorizedException("Invalid refresh token")

        val session = RedisClient.getJson<Session>("session:$sessionId")
            ?: throw UnauthorizedException("Session expired")

        // delete old
        deleteRefreshToken(oldToken)

        // create new token
        val newToken = generateRefreshToken()

        saveSession(id = sessionId, obj = session.copy(refreshToken = newToken))
        saveRefreshToken(value = sessionId, refreshToken = newToken)

        return session.userId to newToken
    }

    fun createSession(userId: String, userAgent: String?, ip: String): Pair<String, String> {
        val sessionId = UUID.randomUUID().toString()
        val refreshToken = generateRefreshToken()

        val now = System.currentTimeMillis()
        val ttl = config.refreshTokenExpiresAt

        val session = Session(
            sessionId = sessionId,
            userId = userId,
            userAgent = userAgent,
            ip = ip,
            refreshToken = refreshToken,
            createdAt = now,
            expiresAt = now + ttl * 1000
        )

        saveSession(id = sessionId, obj = session)
        saveRefreshToken(value = sessionId, refreshToken = refreshToken)

        return refreshToken to sessionId
    }

    fun getUserSession(userId: String): List<Session> {
        val sessionIds = RedisClient.smembers("user_sessions:$userId")

        return sessionIds.mapNotNull { sessionId ->
            RedisClient.getJson<Session>("session:$sessionId")
        }
    }

    private fun saveSession(id: String, obj: Session) {
        RedisClient.setJson(
            key = "session:$id",
            value = obj,
            ttlSeconds = config.refreshTokenExpiresAt
        )
        RedisClient.sadd("user_sessions:${obj.userId}", id)
    }

    fun deleteSessionByRefreshToken(refreshToken: String) {
        val sessionId = RedisClient.get("refresh:$refreshToken") ?: return

        deleteRefreshToken(refreshToken)
        RedisClient.delete("session:$sessionId")
    }

    fun deleteSession(sessionId: String) {
        val session = RedisClient.getJson<Session>("session:$sessionId") ?: return

        RedisClient.delete("session:$sessionId")
        RedisClient.delete("refresh:${session.refreshToken}")
        RedisClient.srem(key = "user_sessions:${session.userId}", value = sessionId)
    }

    fun deleteAllUserSessions(userId: String) {
        val sessionIds = RedisClient.smembers("user_sessions:$userId")

        sessionIds.forEach { sessionId ->
            deleteSession(sessionId)
        }

        RedisClient.delete("user_sessions:$userId")
    }
}
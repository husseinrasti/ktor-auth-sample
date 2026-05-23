package com.husseinrasti.app.security

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.husseinrasti.app.config.JwtConfig
import com.husseinrasti.app.database.redis.RedisClient
import com.husseinrasti.app.error.UnauthorizedException
import com.husseinrasti.app.features.session.Session
import org.koin.core.annotation.Provided
import org.koin.core.annotation.Singleton
import java.util.Date
import java.util.UUID

interface TokenService {
    fun generateToken(userId: String): Pair<String, Long>
    fun validateAndRotate(oldToken: String): Pair<String, String>
    fun createSession(userId: String, userAgent: String?, ip: String): Pair<String, String>
    fun getUserSession(userId: String): List<Session>
    fun deleteSessionByRefreshToken(refreshToken: String)
    fun deleteSession(sessionId: String)
    fun deleteAllUserSessions(userId: String)
}

@Singleton
class TokenServiceImpl(
    @Provided private val config: JwtConfig,
    private val redisClient: RedisClient,
) : TokenService {

    override fun generateToken(userId: String): Pair<String, Long> {
        val token = JWT.create()
            .withIssuer(config.issuer)
            .withAudience(config.audience)
            .withClaim("userId", userId)
            .withExpiresAt(Date(System.currentTimeMillis() + config.accessTokenExpiresAt * 1000))
            .sign(Algorithm.HMAC256(config.secret))

        return token to config.accessTokenExpiresAt
    }

    private fun generateRefreshToken(): String {
        return UUID.randomUUID().toString()
    }

    private fun saveRefreshToken(value: String, refreshToken: String) {
        redisClient.set(
            key = "refresh:$refreshToken",
            value = value,
            ttlSeconds = config.refreshTokenExpiresAt
        )
    }

    private fun deleteRefreshToken(token: String) {
        redisClient.delete("refresh:$token")
    }

    override fun validateAndRotate(oldToken: String): Pair<String, String> {
        val sessionId = redisClient.get("refresh:$oldToken")
            ?: throw UnauthorizedException("Invalid refresh token")

        val session = redisClient.getJson<Session>("session:$sessionId")
            ?: throw UnauthorizedException("Session expired")

        // delete old
        deleteRefreshToken(oldToken)

        // create new token
        val newToken = generateRefreshToken()

        saveSession(id = sessionId, obj = session.copy(refreshToken = newToken))
        saveRefreshToken(value = sessionId, refreshToken = newToken)

        return session.userId to newToken
    }

    override fun createSession(userId: String, userAgent: String?, ip: String): Pair<String, String> {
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

    override fun getUserSession(userId: String): List<Session> {
        val sessionIds = redisClient.smembers("user_sessions:$userId")

        return sessionIds.mapNotNull { sessionId ->
            redisClient.getJson<Session>("session:$sessionId")
        }
    }

    private fun saveSession(id: String, obj: Session) {
        redisClient.setJson(
            key = "session:$id",
            value = obj,
            ttlSeconds = config.refreshTokenExpiresAt
        )
        redisClient.sadd("user_sessions:${obj.userId}", id)
    }

    override fun deleteSessionByRefreshToken(refreshToken: String) {
        val sessionId = redisClient.get("refresh:$refreshToken") ?: return

        deleteRefreshToken(refreshToken)
        redisClient.delete("session:$sessionId")
    }

    override fun deleteSession(sessionId: String) {
        val session = redisClient.getJson<Session>("session:$sessionId") ?: return

        redisClient.delete("session:$sessionId")
        redisClient.delete("refresh:${session.refreshToken}")
        redisClient.srem(key = "user_sessions:${session.userId}", value = sessionId)
    }

    override fun deleteAllUserSessions(userId: String) {
        val sessionIds = redisClient.smembers("user_sessions:$userId")

        sessionIds.forEach { sessionId ->
            deleteSession(sessionId)
        }

        redisClient.delete("user_sessions:$userId")
    }
}
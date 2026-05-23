package com.husseinrasti.app.database.redis

import kotlinx.serialization.json.Json
import redis.clients.jedis.Jedis
import redis.clients.jedis.params.SetParams

object RedisClient {


    val host = System.getenv("REDIS_HOST").toString()

    val port = System.getenv("REDIS_PORT").toInt()

    private val jedis = Jedis(host, port)

    val json = Json { ignoreUnknownKeys = true }

    fun set(key: String, value: String, ttlSeconds: Long) {
        jedis.set(key, value, SetParams().ex(ttlSeconds))
    }

    fun get(key: String): String? {
        return jedis.get(key)
    }

    fun delete(key: String) {
        jedis.del(key)
    }

    fun sadd(key: String, value: String) {
        jedis.sadd(key, value)
    }

    fun smembers(key: String): Set<String> {
        return jedis.smembers(key)
    }

    fun srem(key: String, value: String) {
        jedis.srem(key, value)
    }

    inline fun <reified T> setJson(key: String, value: T, ttlSeconds: Long) {
        val jsonValue = json.encodeToString(value)
        set(key = key, value = jsonValue, ttlSeconds = ttlSeconds)
    }

    inline fun <reified T> getJson(key: String): T? {
        val value = get(key) ?: return null
        return json.decodeFromString(value)
    }

}
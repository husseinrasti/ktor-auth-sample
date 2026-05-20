package com.husseinrasti.app.database.redis

import redis.clients.jedis.Jedis
import redis.clients.jedis.params.SetParams

object RedisClient {

    private val jedis = Jedis("localhost", 6379)

    fun set(key: String, value: String, ttlSeconds: Long) {
        jedis.set(key, value, SetParams().ex(ttlSeconds))
    }

    fun get(key: String): String? {
        return jedis.get(key)
    }

    fun delete(key: String) {
        jedis.del(key)
    }

}
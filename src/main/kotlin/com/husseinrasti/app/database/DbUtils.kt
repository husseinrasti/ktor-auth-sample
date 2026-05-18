package com.husseinrasti.app.database

import org.jetbrains.exposed.v1.jdbc.transactions.transaction

fun <T> dbQuery(block: () -> T): T = transaction { block() }
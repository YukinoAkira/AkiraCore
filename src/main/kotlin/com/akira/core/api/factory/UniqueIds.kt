package com.akira.core.api.factory

import java.util.*
import java.util.concurrent.ThreadLocalRandom

object UniqueIds {
    /**
     * 根据字符串指定 [UUID]
     */
    fun specified(source: String): UUID {
        return UUID.nameUUIDFromBytes(source.toByteArray(Charsets.UTF_8))
    }

    /**
     * 通过线程本地随机源生成 [UUID]
     * - 性能优先，非密码学安全
     */
    fun randomThreadLocal(): UUID {
        return ThreadLocalRandom.current().let { UUID(it.nextLong(), it.nextLong()) }
    }

    /**
     * 生成常规的随机 [UUID]
     */
    fun random(): UUID {
        return UUID.randomUUID()
    }
}
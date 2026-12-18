package com.akira.core.api.nbt

/**
 * NBT 解析失败信号
 * - 不填充堆栈追踪，仅用于流程控制
 * - 抛出：调用 [fire]
 * - 接收：用 [attempt] 包裹代码
 */
class TagParseFailure : RuntimeException(null, null, false, false) {
    companion object {
        val DEFAULT = TagParseFailure()

        /**
         * 抛出 [TagParseFailure] 的共享实例
         */
        fun fire(): Nothing = throw DEFAULT

        /**
         * 执行需要流程控制的代码
         * - 检测到 [TagParseFailure] 立即返回 null
         */
        fun <T : Any> attempt(action: () -> T): T? {
            return try {
                action()
            } catch (_: TagParseFailure) {
                null
            }
        }
    }
}
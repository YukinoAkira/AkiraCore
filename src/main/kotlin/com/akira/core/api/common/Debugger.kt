@file:JvmName("Debugger")

package com.akira.core.api.common

import com.akira.core.AkiraCore

fun debug(message: Any?) = AkiraCore.logger.info("[DEBUG] $message")
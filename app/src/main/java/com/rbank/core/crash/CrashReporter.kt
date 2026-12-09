package com.rbank.core.crash

interface CrashReporter {
    fun recordException(throwable: Throwable, message: String? = null)
}

object NoOpCrashReporter : CrashReporter {
    override fun recordException(throwable: Throwable, message: String?) = Unit
}

package com.rbank.core.crash

import io.sentry.Sentry
import javax.inject.Inject

class SentryCrashReporter @Inject constructor() : CrashReporter {

    override fun recordException(throwable: Throwable, message: String?) {
        Sentry.captureException(throwable) { scope ->
            message?.let { scope.setExtra("context", it) }
        }
    }
}

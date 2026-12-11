package com.rbank.core.crash

import android.content.Context
import com.rbank.BuildConfig
import io.sentry.SentryOptions
import io.sentry.android.core.SentryAndroid

private const val TRACES_SAMPLE_RATE = 0.2

fun initSentry(context: Context) {
    if (!BuildConfig.SENTRY_ENABLED || BuildConfig.SENTRY_DSN.isBlank()) return

    SentryAndroid.init(context) { options ->
        options.dsn = BuildConfig.SENTRY_DSN
        options.environment = if (BuildConfig.DEBUG) "debug" else "production"
        options.tracesSampleRate = TRACES_SAMPLE_RATE
        options.dataCollection
        options.isAttachScreenshot = false
        options.isAttachViewHierarchy = false
        options.sessionReplay.sessionSampleRate = 0.0
        options.sessionReplay.onErrorSampleRate = 0.0
        options.beforeSend = SentryOptions.BeforeSendCallback { event, _ ->
            event.user = null
            event.request?.apply {
                data = null
                cookies = null
                headers = null
                queryString = null
            }
            // Exception messages can echo API payloads (balances, emails), so only type and stack are sent.
            event.exceptions?.forEach { it.value = null }
            event
        }
    }
}

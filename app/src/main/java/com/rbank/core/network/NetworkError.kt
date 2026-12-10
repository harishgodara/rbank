package com.rbank.core.network

import androidx.annotation.StringRes
import com.rbank.R
import java.io.IOException
import java.net.SocketTimeoutException
import kotlinx.serialization.SerializationException
import retrofit2.HttpException

@StringRes
fun Throwable.toErrorMessage(): Int = when (this) {
    is SocketTimeoutException -> R.string.error_timeout
    is IOException -> R.string.error_no_internet
    is HttpException -> if (code() >= 500) R.string.error_server else R.string.error_request_failed
    is SerializationException -> R.string.error_unexpected_response
    else -> R.string.error_generic
}

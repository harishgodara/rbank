package com.rbank.core.utils

private const val MASK = "***"

fun maskEmail(email: String): String {
    val trimmed = email.trim()
    val at = trimmed.lastIndexOf('@')
    if (at <= 0 || at == trimmed.lastIndex) return MASK

    val local = trimmed.substring(0, at)
    val domain = trimmed.substring(at + 1)
    val dot = domain.lastIndexOf('.')
    val maskedDomain = if (dot <= 0) {
        maskSegment(domain)
    } else {
        maskSegment(domain.substring(0, dot)) + domain.substring(dot)
    }
    return maskSegment(local) + "@" + maskedDomain
}

private fun maskSegment(value: String): String = value.first() + MASK
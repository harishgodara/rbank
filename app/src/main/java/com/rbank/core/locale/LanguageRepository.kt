package com.rbank.core.locale

interface LanguageRepository {
    fun currentLanguage(): AppLanguage
    fun setLanguage(language: AppLanguage)
}

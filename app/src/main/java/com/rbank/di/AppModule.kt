package com.rbank.di

import android.content.Context
import android.content.SharedPreferences
import com.rbank.core.crash.CrashReporter
import com.rbank.core.crash.SentryCrashReporter
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    private const val AUTH_PREFS_NAME = "auth_prefs"

    @Provides
    @Singleton
    fun provideSharedPreferences(@ApplicationContext context: Context): SharedPreferences =
        context.getSharedPreferences(AUTH_PREFS_NAME, Context.MODE_PRIVATE)

    @Provides
    @Singleton
    fun provideCrashReporter(): CrashReporter = SentryCrashReporter()
}

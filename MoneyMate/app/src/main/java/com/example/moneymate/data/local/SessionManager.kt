package com.example.moneymate.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore("session")

@Singleton
class SessionManager @Inject constructor(@ApplicationContext private val context: Context) {
    private val tokenKey = stringPreferencesKey("jwt_token")
    private val emailKey = stringPreferencesKey("user_email")
    private val nameKey = stringPreferencesKey("user_name")

    val token: Flow<String?> = context.dataStore.data.map { it[tokenKey] }
    val email: Flow<String?> = context.dataStore.data.map { it[emailKey] }

    suspend fun saveSession(token: String, email: String, name: String) {
        context.dataStore.edit {
            it[tokenKey] = token
            it[emailKey] = email
            it[nameKey] = name
        }
    }

    suspend fun clearSession() {
        context.dataStore.edit {
            it.clear()
        }
    }
}

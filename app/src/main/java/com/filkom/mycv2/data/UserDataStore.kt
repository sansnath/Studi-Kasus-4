package com.filkom.mycv2.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.userDataStore by preferencesDataStore(name = "user_prefs")

class UserDataStore(private val context: Context) {

    companion object {
        private val NIM_KEY = stringPreferencesKey("user_nim")
        private val NAMA_KEY = stringPreferencesKey("user_nama")
        private val EMAIL_KEY = stringPreferencesKey("user_email")
        private val ALAMAT_KEY = stringPreferencesKey("user_alamat")
        private val PASSWORD_KEY = stringPreferencesKey("user_password")
    }

    suspend fun saveUser(
        nim: String,
        nama: String,
        email: String,
        alamat: String,
        password: String
    ) {
        context.userDataStore.edit { prefs ->
            prefs[NIM_KEY] = nim
            prefs[NAMA_KEY] = nama
            prefs[EMAIL_KEY] = email
            prefs[ALAMAT_KEY] = alamat
            prefs[PASSWORD_KEY] = password
        }
    }

    val userData: Flow<Map<String, String>> = context.userDataStore.data.map { prefs ->
        mapOf(
            "nim" to (prefs[NIM_KEY] ?: ""),
            "nama" to (prefs[NAMA_KEY] ?: ""),
            "email" to (prefs[EMAIL_KEY] ?: ""),
            "alamat" to (prefs[ALAMAT_KEY] ?: ""),
            "password" to (prefs[PASSWORD_KEY] ?: "")
        )
    }

    suspend fun clearUser() {
        context.userDataStore.edit { it.clear() }
    }
}

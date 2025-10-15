package com.filkom.mycv2.data

import android.content.Context
import kotlinx.coroutines.flow.first

object UserRepository {

    private var userDataStore: UserDataStore? = null

    fun init(context: Context) {
        if (userDataStore == null) {
            userDataStore = UserDataStore(context)
        }
    }

    suspend fun saveUser(
        nim: String,
        nama: String,
        email: String,
        alamat: String,
        password: String
    ) {
        userDataStore?.saveUser(nim, nama, email, alamat, password)
    }

    suspend fun validateLogin(email: String, password: String): Boolean {
        val user = userDataStore?.userData?.first() ?: emptyMap()
        return email == user["email"] && password == user["password"]
    }

    suspend fun getUser(): Map<String, String> {
        return userDataStore?.userData?.first() ?: emptyMap()
    }

    suspend fun clearUser() {
        userDataStore?.clearUser()
    }
}

package com.ybcoding.tajir.core.util

import androidx.datastore.core.DataStore
import com.ybcoding.tajir.core.domain.models.Cart
import com.ybcoding.tajir.core.domain.models.User
import com.ybcoding.tajir.core.util.encryption.ApiData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AccountManager(val dataStore: DataStore<ApiData>) {
    private val _user = MutableStateFlow(User())
    val user = _user.asStateFlow()

    fun update(newUser: User) = _user.update { newUser }

    suspend fun logout() {
        dataStore.updateData { it.copy(token = "") }
        _user.update { User() }
    }
}
package com.ybcoding.tajir.auth.data

import android.util.Log
import com.google.common.truth.Truth.assertThat
import com.ybcoding.tajir.auth.domain.models.LoginRequest
import com.ybcoding.tajir.core.data.networking.ApiCall
import com.ybcoding.tajir.core.domain.models.User
import com.ybcoding.tajir.core.domain.util.Result
import com.ybcoding.tajir.core.domain.util.onError
import com.ybcoding.tajir.core.domain.util.onSuccess
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.accept
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import org.junit.Before
import org.junit.Test

class AuthRepoImplTest {
    private lateinit var client: HttpClient
    private lateinit var apiCall: ApiCall
    private lateinit var authRepo: AuthRepoImpl
    private val user = User(
        id = 1,
        name = "Younes",
        email = "younesbouh03@gmail.com",
        cart = null,
        orders = emptyList(),
        products = emptyList(),
        shippingShippingAddresses = emptyList()
    )

    @Before
    fun setUp() {
        client =
            HttpClient {
                defaultRequest {
                    header(HttpHeaders.Accept, ContentType.Application.Json)
                    contentType(ContentType.Application.Json)
                    accept(ContentType.Application.Json)
                }
                install(Logging) {
                    level = LogLevel.ALL
                    logger = object : Logger {
                        override fun log(message: String) {
                            Log.d("KtorClient", message)
                        }
                    }
                }
                install(ContentNegotiation) {
                    json(Json {
                        prettyPrint = true
                        isLenient = true
                        ignoreUnknownKeys = true
                        encodeDefaults = true
                    })
                }
            }
        apiCall = ApiCall(client)
        authRepo = AuthRepoImpl(apiCall)
    }
//
//    @Test
//    fun `authenticate returns user on success`(): Unit = runBlocking {
//        val user = User(1, "Younes", "younesbouh03@gmail.com")
//        val response = Response(true, user, "", null)
//        val result = authRepo.authenticate().onSuccess {
//            assertThat(result).isInstanceOf(Result.Success::class.java)
//            assertThat(it).isEqualTo(user)
//        }
//
//    }

    @Test
    fun `login returns user on success`() {
        val result = runBlocking {
            authRepo.login(
                LoginRequest(
                    email = "younesbouh03@gmail.com",
                    password = "MyNewPassword"
                )
            ).onSuccess { resultUser ->
                assertThat(resultUser.id).isEqualTo(user.id)
                assertThat(resultUser.name).isEqualTo(user.name)
                assertThat(resultUser.email).isEqualTo(user.email)
            }.onError {
                Log.d("AuthRepoImplTest", "Login failed: $it")
            }
        }
        assertThat(result).isInstanceOf(Result.Success::class.java)
    }
}

package com.ybcoding.tajir.data

import android.util.Log
import com.google.common.truth.Truth.assertThat
import com.ybcoding.tajir.auth.data.AuthRepoImpl
import com.ybcoding.tajir.auth.domain.models.LoginRequest
import com.ybcoding.tajir.auth.domain.models.SignupRequest
import com.ybcoding.tajir.core.data.networking.ApiCall
import com.ybcoding.tajir.core.domain.models.User
import com.ybcoding.tajir.core.domain.util.Result
import com.ybcoding.tajir.core.domain.util.onError
import com.ybcoding.tajir.core.domain.util.onSuccess
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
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
    private val token: String = "1|D4qeq7sxa9ILXWaeXOEM9Hped7ZTJGwSqPqNQHHv9f5b3572"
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
    private val authUser = User(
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
            HttpClient(CIO) {
                defaultRequest {
                    header(HttpHeaders.Accept, ContentType.Application.Json)
                    contentType(ContentType.Application.Json)
                    accept(ContentType.Application.Json)
                }
                install(Auth) {
                    bearer {
                        loadTokens {
                            BearerTokens(token, token)
                        }
                    }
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

    @Test
    fun `signup returns user on success`() {
        val newUser = User(
            id = 1,
            name = "Younes",
            email = "younes.bouhouche2@gmail.com",
            cart = null,
            orders = emptyList(),
            products = emptyList(),
            shippingShippingAddresses = emptyList()
        )
        val result = runBlocking {
            authRepo.register(
                SignupRequest(
                    name = newUser.name,
                    email = newUser.email,
                    password = "MyNewPassword1234",
                    confirmPassword = "MyNewPassword1234"
                )
            ).onSuccess { resultUser ->
                assertThat(resultUser.name).isEqualTo(newUser.name)
                assertThat(resultUser.email).isEqualTo(newUser.email)
            }.onError {
                Log.d("AuthRepoImplTest", "Signup failed: $it")
            }
        }
        assertThat(result).isInstanceOf(Result.Success::class.java)
    }

    @Test
    fun `authenticate returns user on success`() {
        val result = runBlocking {
            authRepo.authenticate().onSuccess { resultUser ->
                assertThat(resultUser.name).isEqualTo(authUser.name)
                assertThat(resultUser.email).isEqualTo(authUser.email)
            }.onError {
                Log.d("AuthRepoImplTest", "Authenticate failed: $it")
            }
        }
        assertThat(result).isInstanceOf(Result.Success::class.java)
    }
}

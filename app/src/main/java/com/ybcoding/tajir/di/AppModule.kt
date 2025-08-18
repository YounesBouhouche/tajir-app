package com.ybcoding.tajir.di

import androidx.datastore.core.DataStore
import com.cloudinary.android.MediaManager
import com.ybcoding.tajir.core.data.networking.ApiCall
import com.ybcoding.tajir.core.network.LocalDateTimeSerializer
import com.ybcoding.tajir.core.util.AccountManager
import com.ybcoding.tajir.core.util.encryption.ApiData
import com.ybcoding.tajir.core.util.encryption.apiDatastore
import com.ybcoding.tajir.settings.data.SettingsDataStore
import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.observer.ResponseObserver
import io.ktor.client.request.accept
import io.ktor.client.request.header
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.modules.SerializersModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.qualifier.StringQualifier
import org.koin.dsl.module
import timber.log.Timber
import java.time.LocalDateTime

val appModule = module {

    single(StringQualifier("api-datastore")) {
        androidContext().apiDatastore
    }
    single(StringQualifier("default-config")) {
        val config: HttpClientConfig<*>.() -> Unit = {
            defaultRequest {
                header(HttpHeaders.Accept, ContentType.Application.Json)
                contentType(ContentType.Application.Json)
                accept(ContentType.Application.Json)
            }
            install(Logging) {
                level = LogLevel.ALL
                logger = object : Logger {
                    override fun log(message: String) {
                        Timber.tag("HttpClient").i(message)
                    }
                }
            }
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                    encodeDefaults = true
                    serializersModule = SerializersModule {
                        contextual(LocalDateTime::class, LocalDateTimeSerializer)
                    }
                })
            }
        }
        config
    }

    single(StringQualifier("default-client")) {
        val defaultConfig =
            get<HttpClientConfig<*>.() -> Unit>(StringQualifier("default-config"))
        HttpClient {
            defaultConfig()
        }
    }

    single(StringQualifier("my-api-client")) {
        val dataStore = get<DataStore<ApiData>>(StringQualifier("api-datastore"))
        val defaultConfig =
            get<HttpClientConfig<*>.() -> Unit>(StringQualifier("default-config"))
        HttpClient {
            defaultConfig()
            install(Auth) {
                bearer {
                    loadTokens {
                        // Dynamically load token from datastore for each request
                        val token = dataStore.data.first().token
                        Timber.tag("HttpClient").d("Loading token from datastore: $token")
                        token?.takeIf { it.isNotBlank() }?.let {
                            BearerTokens(it, null)
                        }
                    }
                    refreshTokens {
                        // Refresh logic if needed - for now just reload from datastore
                        val token = dataStore.data.first().token
                        Timber.tag("HttpClient").d("Loading token from datastore: $token")
                        token?.takeIf { it.isNotBlank() }?.let {
                            BearerTokens(it, null)
                        }
                    }
                }
            }
            install(ResponseObserver) {
                onResponse { response ->
                    if (response.status.value in 200..299) {
                        response.bodyAsText().let { body ->
                            Json.parseToJsonElement(body)
                                .jsonObject["extra"]
                                ?.jsonObject
                                ?.get("token")
                                ?.jsonPrimitive
                                ?.content
                        }?.let { token ->
                            runBlocking {
                                dataStore.updateData {
                                    it.copy(token = token)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    single(StringQualifier("my-api-call")) {
        ApiCall(get(StringQualifier("my-api-client")))
    }

    single {
        ApiCall(get(StringQualifier("default-client")))
    }

    single {
        SettingsDataStore(androidContext())
    }

    single<MediaManager> {
        var config: HashMap<String, String> = HashMap()
        config.put("cloud_name", "dsvlwomdq")
        config.put("api_key", "996654622953693")
        config.put("api_secret", "d8gJrtFaBOSAkSrpaPNU4V4M2-Y")
        MediaManager.init(androidContext(), config)
        MediaManager.get()
    }

    single {
        AccountManager(get<DataStore<ApiData>>(StringQualifier("api-datastore")))
    }
}
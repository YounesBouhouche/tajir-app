package com.ybcoding.tajir.core.data.networking

import com.ybcoding.tajir.core.domain.util.NetworkError
import com.ybcoding.tajir.core.domain.util.Result
import com.ybcoding.tajir.core.util.RouteType
import com.ybcoding.tajir.core.util.Routes
import io.ktor.client.HttpClient
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody

class ApiCall(val client: HttpClient) {
    suspend inline operator fun <reified T> invoke(
        routes: Routes,
        params: Map<String, String> = emptyMap(),
        body: Any? = null
    ): Result<T, NetworkError> {
        val block: HttpRequestBuilder.() -> Unit = {
            body?.let {
                setBody(body)
            }
        }
        return safeCall {
            when(routes.type) {
                RouteType.GET -> client.get(routes.toUrl(params), block)
                RouteType.POST -> client.post(routes.toUrl(params), block)
                RouteType.PATCH -> client.patch(routes.toUrl(params), block)
                RouteType.DELETE -> client.delete(routes.toUrl(params), block)
            }
        }
    }
}
package com.ybcoding.tajir.core.data.networking

import com.ybcoding.tajir.core.util.Routes

fun Routes.toUrl(params: Map<String, String>): String {
    val baseUrl = baseUrls.url.dropLastWhile { it == '/' }
    var endpoint = endpoint.dropWhile { it == '/' }
    params.forEach { param ->
        endpoint = endpoint.replace("{${param.key}}", param.value)
    }
    return "$baseUrl/$endpoint"
}
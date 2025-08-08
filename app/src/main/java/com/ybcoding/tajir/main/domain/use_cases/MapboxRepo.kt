package com.ybcoding.tajir.main.domain.use_cases

import com.ybcoding.tajir.core.domain.models.ShippingAddress
import com.ybcoding.tajir.core.domain.util.NetworkError
import com.ybcoding.tajir.core.domain.util.Result

interface MapboxRepo {
    suspend fun getSuggestions(query: String): Result<List<ShippingAddress>, NetworkError>
}
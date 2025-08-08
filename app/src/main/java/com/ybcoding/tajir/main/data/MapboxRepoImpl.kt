package com.ybcoding.tajir.main.data

import android.content.Context
import com.ybcoding.tajir.R
import com.ybcoding.tajir.core.data.networking.ApiCall
import com.ybcoding.tajir.core.domain.models.ShippingAddress
import com.ybcoding.tajir.core.domain.util.NetworkError
import com.ybcoding.tajir.core.domain.util.Result
import com.ybcoding.tajir.core.domain.util.map
import com.ybcoding.tajir.core.util.Routes
import com.ybcoding.tajir.main.domain.models.Country
import com.ybcoding.tajir.main.domain.use_cases.MapboxRepo
import esi.roadside.assistance.client.main.domain.models.geocoding.GeocodingResponseModel

class MapboxRepoImpl(
    val context: Context,
    val apiCall: ApiCall,
): MapboxRepo {
    override suspend fun getSuggestions(query: String): Result<List<ShippingAddress>, NetworkError> =
        apiCall<GeocodingResponseModel>(
            Routes.GEOCODING,
            params = mapOf(
                "token" to context.getString(R.string.mapbox_access_token),
                "query" to query
            )
        ).map { response ->
            response.features.mapIndexedNotNull { index, it ->
                it.properties.context.let { result ->
                    ShippingAddress(
                        id = index,
                        streetAddress = result.locality?.name ?: "",
                        city = result.place?.name ?: "",
                        state = result.region?.name ?: "",
                        country = result.country.name,
                    )
                }.takeIf {
                    it.streetAddress.isNotBlank() &&
                    it.city.isNotBlank() &&
                    it.state.isNotBlank() &&
                    it.country.isNotBlank() &&
                    it.country.uppercase() in Country.entries.map { country -> country.name }
                }
            }
        }
}
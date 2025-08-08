package com.ybcoding.tajir.core.util.encryption

import android.content.Context
import androidx.datastore.dataStore

val Context.apiDatastore by dataStore(
    fileName = "api-data",
    serializer = ApiDataSerializer
)
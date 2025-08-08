package com.ybcoding.tajir.data

import androidx.test.platform.app.InstrumentationRegistry
import com.google.common.truth.Truth.assertThat
import com.ybcoding.tajir.core.util.encryption.ApiData
import com.ybcoding.tajir.core.util.encryption.apiDatastore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Test

class ApiDataSerializerTest {
    @Test
    fun `return same object`() {
        val apiData = ApiData("my-secret-key")
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        runBlocking {
            context.apiDatastore.updateData { apiData }
        }
        runBlocking {
            val apiDataFromStore = context.apiDatastore.data.first()
            assertThat(apiDataFromStore).isEqualTo(apiData)
        }
    }
}
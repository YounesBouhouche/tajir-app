package com.ybcoding.tajir.main.data

import android.net.Uri
import androidx.datastore.core.DataStore
import com.cloudinary.android.MediaManager
import com.cloudinary.android.callback.ErrorInfo
import com.cloudinary.android.callback.UploadCallback
import com.ybcoding.tajir.core.data.networking.ApiCall
import com.ybcoding.tajir.core.domain.models.Cart
import com.ybcoding.tajir.core.domain.models.Order
import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.domain.models.ProductCategory
import com.ybcoding.tajir.core.domain.models.RatingWithProduct
import com.ybcoding.tajir.core.domain.models.Response
import com.ybcoding.tajir.core.domain.models.ShippingAddress
import com.ybcoding.tajir.core.domain.models.User
import com.ybcoding.tajir.core.domain.util.NetworkError
import com.ybcoding.tajir.core.domain.util.Result
import com.ybcoding.tajir.core.domain.util.map
import com.ybcoding.tajir.core.util.AccountManager
import com.ybcoding.tajir.core.util.Routes
import com.ybcoding.tajir.core.util.encryption.ApiData
import com.ybcoding.tajir.main.domain.models.AddToCartRequest
import com.ybcoding.tajir.main.domain.models.AddToHistoryRequest
import com.ybcoding.tajir.main.domain.models.EditCartVariantRequest
import com.ybcoding.tajir.main.domain.models.ImageUpdateRequest
import com.ybcoding.tajir.main.domain.models.ProductsRequest
import com.ybcoding.tajir.main.domain.models.RemoveVariantsFromCartRequest
import com.ybcoding.tajir.main.domain.models.SearchRequest
import com.ybcoding.tajir.main.domain.models.SetOrderAddressRequest
import com.ybcoding.tajir.main.domain.models.SetProductFavoriteRequest
import com.ybcoding.tajir.main.domain.repo.MainRepo
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.suspendCancellableCoroutine

class MainRepoImpl(
    val apiCall: ApiCall,
    val dataStore: DataStore<ApiData>,
    val accountManager: AccountManager,
    val mediaManager: MediaManager
): MainRepo {
    override suspend fun getProducts(request: ProductsRequest): Result<List<Product>, NetworkError> =
        apiCall<Response<List<Product>>>(Routes.PRODUCTS_AUTH, body = request).map {
            it.data
        }

    override suspend fun getCategories(): Result<List<ProductCategory>, NetworkError> =
        apiCall<Response<List<ProductCategory>>>(Routes.CATEGORIES).map {
            it.data
        }

    override suspend fun getProduct(id: Int): Result<Product, NetworkError> =
        apiCall<Response<Product>>(Routes.PRODUCT_AUTH, mapOf("id" to "$id")).mapToResult()

    override suspend fun addToHistory(id: Int): Result<List<Product>, NetworkError> =
        apiCall<Response<List<Product>>>(
            Routes.ADD_TO_HISTORY, body = AddToHistoryRequest(id)
        ).mapToResult()

    override suspend fun getFavorites(): Result<List<Product>, NetworkError> =
        apiCall<Response<List<Product>>>(Routes.PRODUCTS_FAVORITES).mapToResult()

    override suspend fun getRatings(): Result<List<RatingWithProduct>, NetworkError> =
        apiCall<Response<List<RatingWithProduct>>>(Routes.GET_RATINGS).mapToResult()

    override suspend fun getHistory(): Result<List<Product>, NetworkError> =
        apiCall<Response<List<Product>>>(Routes.GET_HISTORY).mapToResult()

    override suspend fun getOrders(): Result<List<Order>, NetworkError> =
        apiCall<Response<List<Order>>>(Routes.ORDERS).mapToResult()

    override suspend fun getOrder(id: Int): Result<Order, NetworkError> =
        apiCall<Response<Order>>(Routes.ORDER, mapOf("order" to "$id")).mapToResult()

    override suspend fun setProductFavorite(request: SetProductFavoriteRequest)
        : Result<Product, NetworkError>
    = apiCall<Response<Product>>(Routes.PRODUCT_SET_FAVORITE, body = request).mapToResult()

    override suspend fun search(request: SearchRequest): Result<List<Product>, NetworkError> =
        apiCall<Response<List<Product>>>(Routes.PRODUCTS_SEARCH, body = request).mapToResult()

    override suspend fun addToCart(request: AddToCartRequest): Result<Cart, NetworkError> =
        apiCall<Response<Cart>>(Routes.CART_ADD_PRODUCT, body = request).mapToResult()

    override suspend fun removeVariantsFromCart(request: RemoveVariantsFromCartRequest): Result<Cart, NetworkError>
        = apiCall<Response<Cart>>(Routes.CART_REMOVE_VARIANT, body = request).mapToResult()

    override suspend fun editCartVariant(request: EditCartVariantRequest): Result<Cart, NetworkError>
        = apiCall<Response<Cart>>(Routes.CART_EDIT_VARIANT, body = request).mapToResult()

    override suspend fun setUserImage(uri: Uri): Result<User, NetworkError> {
        try {
            val imageUrl = suspendCancellableCoroutine { cont ->
                mediaManager
                    .upload(uri)
                    .unsigned("MyPreset")
                    .callback(object : UploadCallback {
                        override fun onSuccess(requestId: String?, resultData: MutableMap<Any?, Any?>?) {
                            cont.resumeWith(
                                kotlin.Result.success(resultData?.get("secure_url") as String)
                            )
                        }
                        override fun onProgress(requestId: String?, bytes: Long, totalBytes: Long) {
                        }

                        override fun onReschedule(requestId: String?, error: ErrorInfo?) {
                        }
                        override fun onError(requestId: String?, error: ErrorInfo?) {
                            cont.resumeWith(
                                kotlin.Result.failure(Exception(error?.description ?: "Unknown error"))
                            )
                        }
                        override fun onStart(requestId: String?) {
                        }
                    }).dispatch()
            }
            return apiCall<Response<User>>(
                Routes.USER_UPDATE,
                body = ImageUpdateRequest(imageUrl),
            ).map { it.data }
        } catch (_: Exception) {
            return Result.Error(NetworkError.UNKNOWN_ERROR)
        }
    }

    override suspend fun checkout(): Result<Order, NetworkError> =
        apiCall<Response<Order>>(Routes.CART_CHECKOUT).mapToResult()

    override suspend fun setOrderAddress(request: SetOrderAddressRequest): Result<Order, NetworkError> =
        apiCall<Response<Order>>(
            Routes.ORDER_UPDATE_ADDRESS,
            mapOf("order" to "${request.order}", "address" to "${request.address}")
            ).mapToResult()

    override suspend fun place(id: Int): Result<Order, NetworkError> =
        apiCall<Response<Order>>(Routes.PLACE, mapOf("order" to "$id")).mapToResult()

    override suspend fun addAddress(address: ShippingAddress): Result<User, NetworkError> =
        apiCall<Response<User>>(Routes.ADD_ADDRESS, body = address).mapToResult()

    override suspend fun logout() {
        apiCall<Any>(
            Routes.LOGOUT,
            mapOf("token" to (dataStore.data.first().token ?: ""))
        )
        dataStore.updateData {
            it.copy(token = "")
        }
        accountManager.update(User())
    }
}

private fun <T> Result<Response<T>, NetworkError>.mapToResult() = map {
    it.data
}
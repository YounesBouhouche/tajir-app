package com.ybcoding.tajir.main.domain.repo

import android.net.Uri
import com.ybcoding.tajir.core.domain.models.Cart
import com.ybcoding.tajir.core.domain.models.Order
import com.ybcoding.tajir.core.domain.models.Product
import com.ybcoding.tajir.core.domain.models.ProductCategory
import com.ybcoding.tajir.core.domain.models.Rating
import com.ybcoding.tajir.core.domain.models.RatingWithProduct
import com.ybcoding.tajir.core.domain.models.ShippingAddress
import com.ybcoding.tajir.core.domain.models.User
import com.ybcoding.tajir.core.domain.util.NetworkError
import com.ybcoding.tajir.core.domain.util.Result
import com.ybcoding.tajir.main.domain.models.AddToCartRequest
import com.ybcoding.tajir.main.domain.models.EditCartVariantRequest
import com.ybcoding.tajir.main.domain.models.ProductsRequest
import com.ybcoding.tajir.main.domain.models.RemoveVariantsFromCartRequest
import com.ybcoding.tajir.main.domain.models.SearchRequest
import com.ybcoding.tajir.main.domain.models.SetOrderAddressRequest
import com.ybcoding.tajir.main.domain.models.SetProductFavoriteRequest

interface MainRepo {
    suspend fun getProducts(request: ProductsRequest): Result<List<Product>, NetworkError>
    suspend fun getCategories(): Result<List<ProductCategory>, NetworkError>
    suspend fun getProduct(id: Int): Result<Product, NetworkError>
    suspend fun addToHistory(id: Int): Result<List<Product>, NetworkError>
    suspend fun getFavorites(): Result<List<Product>, NetworkError>
    suspend fun getRatings(): Result<List<RatingWithProduct>, NetworkError>
    suspend fun getHistory(): Result<List<Product>, NetworkError>
    suspend fun getOrders(): Result<List<Order>, NetworkError>
    suspend fun getOrder(id: Int): Result<Order, NetworkError>
    suspend fun setProductFavorite(request: SetProductFavoriteRequest): Result<Product, NetworkError>
    suspend fun search(request: SearchRequest): Result<List<Product>, NetworkError>
    suspend fun addToCart(request: AddToCartRequest): Result<Cart, NetworkError>
    suspend fun removeVariantsFromCart(request: RemoveVariantsFromCartRequest): Result<Cart, NetworkError>
    suspend fun editCartVariant(request: EditCartVariantRequest): Result<Cart, NetworkError>
    suspend fun setUserImage(uri: Uri): Result<User, NetworkError>
    suspend fun checkout(): Result<Order, NetworkError>
    suspend fun setOrderAddress(request: SetOrderAddressRequest): Result<Order, NetworkError>
    suspend fun place(id: Int): Result<Order, NetworkError>
    suspend fun addAddress(address: ShippingAddress): Result<User, NetworkError>
    suspend fun logout()
}
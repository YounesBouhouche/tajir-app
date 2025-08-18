package com.ybcoding.tajir.di

import com.ybcoding.tajir.auth.domain.use_cases.AuthenticateUseCase
import com.ybcoding.tajir.auth.domain.use_cases.LoginUseCase
import com.ybcoding.tajir.auth.domain.use_cases.ResetPasswordUseCase
import com.ybcoding.tajir.auth.domain.use_cases.SignupUseCase
import com.ybcoding.tajir.main.domain.use_cases.AddAddressUseCase
import com.ybcoding.tajir.main.domain.use_cases.AddToCartUseCase
import com.ybcoding.tajir.main.domain.use_cases.AddToHistoryUseCase
import com.ybcoding.tajir.main.domain.use_cases.CheckoutUseCase
import com.ybcoding.tajir.main.domain.use_cases.EditVariantUseCase
import com.ybcoding.tajir.main.domain.use_cases.GetCategoriesUseCase
import com.ybcoding.tajir.main.domain.use_cases.GetFavoritesUseCase
import com.ybcoding.tajir.main.domain.use_cases.GetHistoryUseCase
import com.ybcoding.tajir.main.domain.use_cases.GetOrderUseCase
import com.ybcoding.tajir.main.domain.use_cases.GetOrdersUseCase
import com.ybcoding.tajir.main.domain.use_cases.GetProductUseCase
import com.ybcoding.tajir.main.domain.use_cases.GetProductsUseCase
import com.ybcoding.tajir.main.domain.use_cases.GetRatingsUseCase
import com.ybcoding.tajir.main.domain.use_cases.GetSuggestionsUseCase
import com.ybcoding.tajir.main.domain.use_cases.LogoutUseCase
import com.ybcoding.tajir.main.domain.use_cases.PlaceUseCase
import com.ybcoding.tajir.main.domain.use_cases.RemoveVariantUseCase
import com.ybcoding.tajir.main.domain.use_cases.SearchUseCase
import com.ybcoding.tajir.main.domain.use_cases.SetAddressUseCase
import com.ybcoding.tajir.main.domain.use_cases.SetProductFavoriteUseCase
import com.ybcoding.tajir.main.domain.use_cases.SetUserImageUseCase
import org.koin.dsl.module

val useCaseModule = module {
    factory { AuthenticateUseCase(get()) }
    factory { LoginUseCase(get()) }
    factory { SignupUseCase(get()) }
    factory { ResetPasswordUseCase(get()) }
    factory { GetProductsUseCase(get()) }
    factory { GetProductUseCase(get()) }
    factory { AddToHistoryUseCase(get()) }
    factory { GetHistoryUseCase(get()) }
    factory { GetFavoritesUseCase(get()) }
    factory { GetCategoriesUseCase(get()) }
    factory { GetRatingsUseCase(get()) }
    factory { GetOrdersUseCase(get()) }
    factory { GetOrderUseCase(get()) }
    factory { SearchUseCase(get()) }
    factory { SetProductFavoriteUseCase(get()) }
    factory { AddToCartUseCase(get()) }
    factory { EditVariantUseCase(get()) }
    factory { RemoveVariantUseCase(get()) }
    factory { CheckoutUseCase(get()) }
    factory { SetAddressUseCase(get()) }
    factory { PlaceUseCase(get()) }
    factory { SetUserImageUseCase(get()) }
    factory { LogoutUseCase(get()) }
    factory { GetSuggestionsUseCase(get()) }
    factory { AddAddressUseCase(get()) }
}
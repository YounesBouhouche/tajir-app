package com.ybcoding.tajir.di

import com.ybcoding.tajir.auth.ui.AuthViewModel
import com.ybcoding.tajir.main.ui.CartViewModel
import com.ybcoding.tajir.main.ui.MainViewModel
import com.ybcoding.tajir.main.ui.screens.product.OrderViewModel
import com.ybcoding.tajir.main.ui.screens.product.ProductViewModel
import com.ybcoding.tajir.main.ui.screens.profile.HistoryViewModel
import com.ybcoding.tajir.main.ui.screens.profile.OrdersViewModel
import com.ybcoding.tajir.main.ui.screens.profile.RatingsViewModel
import com.ybcoding.tajir.main.ui.screens.profile.ShippingAddressViewModel
import com.ybcoding.tajir.settings.ui.routes.language.LanguageScreen
import com.ybcoding.tajir.settings.ui.routes.language.LanguageViewModel
import com.ybcoding.tajir.settings.ui.routes.theme.ThemeViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::AuthViewModel)
    viewModelOf(::MainViewModel)
    viewModelOf(::ProductViewModel)
    viewModelOf(::CartViewModel)
    viewModelOf(::RatingsViewModel)
    viewModelOf(::HistoryViewModel)
    viewModelOf(::OrdersViewModel)
    viewModelOf(::OrderViewModel)
    viewModelOf(::ShippingAddressViewModel)
    viewModelOf(::ThemeViewModel)
    viewModelOf(::LanguageViewModel)
}
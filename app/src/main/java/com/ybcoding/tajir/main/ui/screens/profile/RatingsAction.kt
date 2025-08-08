package com.ybcoding.tajir.main.ui.screens.profile


sealed interface RatingsAction {
    data object Refresh: RatingsAction
}
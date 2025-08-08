package com.ybcoding.tajir.core.ui.util

sealed interface Event {
    data object LaunchMainActivity: Event
    data object LaunchAuthActivity: Event
    data class ShowAuthMessage(val message: Int): Event
}
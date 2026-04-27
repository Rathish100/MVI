package com.example.mvi

import androidx.compose.runtime.Immutable

class MainContract {
    @Immutable
    data class State(
        val count: Int = 0,
        val isLoading: Boolean = false,
        val apiResponse: String? = null
    )

    sealed class Intent {
        object IncrementCount : Intent()
        object DecrementCount : Intent()
        object FetchUserProfile : Intent()
        object FetchDragonBallProfile : Intent()
    }

    sealed class Effect {
        data class ShowToast(val message: String) : Effect()
    }
}

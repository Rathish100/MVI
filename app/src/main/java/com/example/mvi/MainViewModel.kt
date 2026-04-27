package com.example.mvi

import androidx.lifecycle.viewModelScope
import com.example.networklib.ApiLibrary
import com.example.networklib.model.ApiRequest
import com.example.networklib.model.ApiResponse
import com.example.networklib.model.HttpMethod
import kotlinx.coroutines.launch

class MainViewModel : BaseViewModel<MainContract.State, MainContract.Intent, MainContract.Effect>(
    initialState = MainContract.State()
) {

    override fun handleIntent(intent: MainContract.Intent) {
        when (intent) {
            is MainContract.Intent.IncrementCount -> incrementCount()
            is MainContract.Intent.DecrementCount -> decrementCount()
            is MainContract.Intent.FetchUserProfile -> fetchUserProfile()
            is MainContract.Intent.FetchDragonBallProfile -> fetchDragonBallZProfile()
        }
    }

    private fun fetchUserProfile() {
        viewModelScope.launch {
            val request = ApiRequest(
                serviceName = "Dog",
                endpoint = "breeds?page%5Bnumber%5D=1&page%5Bsize%5D=1",
                method = HttpMethod.GET,

            )

            ApiLibrary.getInstance()
                .call(request)
                .collect { result ->
                    when (result) {
                        is ApiResponse.Loading -> {
                            updateState { it.copy(isLoading = true, apiResponse = "Loading...") }
                        }
                        is ApiResponse.Success -> {
                            updateState {
                                it.copy(
                                    isLoading = false,
                                    apiResponse = "Success: ${result.data}"
                                )
                            }
                            sendEffect(MainContract.Effect.ShowToast("Profile Loaded Successfully"))
                        }
                        is ApiResponse.Error -> {
                            updateState {
                                it.copy(
                                    isLoading = false,
                                    apiResponse = "Error: ${result.message}"
                                )
                            }
                            sendEffect(MainContract.Effect.ShowToast("Failed to load profile"))
                        }
                    }
                }
        }
    }

    private fun fetchDragonBallZProfile() {
        viewModelScope.launch {
            val request = ApiRequest(
                serviceName = "DragonBallZ",
                endpoint = "characters",
                method = HttpMethod.GET,

                )

            ApiLibrary.getInstance()
                .call(request)
                .collect { result ->
                    when (result) {
                        is ApiResponse.Loading -> {
                            updateState { it.copy(isLoading = true, apiResponse = "Loading...") }
                        }
                        is ApiResponse.Success -> {
                            updateState {
                                it.copy(
                                    isLoading = false,
                                    apiResponse = "Success: ${result.data}"
                                )
                            }
                            sendEffect(MainContract.Effect.ShowToast("Profile Loaded Successfully"))
                        }
                        is ApiResponse.Error -> {
                            updateState {
                                it.copy(
                                    isLoading = false,
                                    apiResponse = "Error: ${result.message}"
                                )
                            }
                            sendEffect(MainContract.Effect.ShowToast("Failed to load profile"))
                        }
                    }
                }
        }
    }

    private fun incrementCount() {
        updateState { it.copy(count = it.count + 1) }
        if (state.value.count % 5 == 0) {
            sendEffect(MainContract.Effect.ShowToast("Count reached ${state.value.count}"))
        }
    }

    private fun decrementCount() {
        updateState { it.copy(count = it.count - 1) }
    }

}

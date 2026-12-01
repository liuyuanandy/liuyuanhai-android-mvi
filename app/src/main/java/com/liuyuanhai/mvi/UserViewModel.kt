package com.liuyuanhai.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface UserIntent {
    data object LoadUser : UserIntent
}

data class UserUiState(
    val userName: String? = null,
    val isLoading: Boolean = false
)

class UserViewModel(
    private val userRepository: UserRepository = UserRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow(UserUiState())
    val uiState = _uiState.asStateFlow()

    fun dispatch(intent: UserIntent) {
        when (intent) {
            UserIntent.LoadUser -> loadUser()
        }
    }

    private fun loadUser() {
        if (_uiState.value.isLoading) return

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            val user = userRepository.fetchUser()
            _uiState.value = UserUiState(userName = user.userName)
        }
    }
}

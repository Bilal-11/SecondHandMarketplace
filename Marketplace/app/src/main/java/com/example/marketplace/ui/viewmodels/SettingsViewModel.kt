package com.example.marketplace.ui.viewmodels

import androidx.lifecycle.ViewModel
import com.example.marketplace.data.SettingsUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SettingsViewModel : ViewModel() {
  private val _uiState = MutableStateFlow(SettingsUiState())
  val uiState : StateFlow<SettingsUiState> =_uiState.asStateFlow()

  fun setPhonePermission(permissionValue : Boolean){
    _uiState.update {currentState ->
      currentState.copy(
        phone = permissionValue
      )
    }
  }

  fun setEmailPermission(permissionValue : Boolean){
    _uiState.update {currentState ->
      currentState.copy(
        email = permissionValue
      )
    }
  }

  fun setNotificationsPermission(permissionValue : Boolean){
    _uiState.update {currentState ->
      currentState.copy(
        notifications = permissionValue
      )
    }
  }
}
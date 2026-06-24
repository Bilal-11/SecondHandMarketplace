package com.example.marketplace.ui.viewmodels

import androidx.lifecycle.ViewModel
import com.example.marketplace.data.LoginUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LoginViewModel : ViewModel() {
  private val _uiState = MutableStateFlow(LoginUiState())
  val uiState : StateFlow<LoginUiState> =_uiState.asStateFlow()

  fun setEmailId(emailIdValue : String){
    _uiState.update {currentState ->
      currentState.copy(
        emailId = emailIdValue
      )
    }
  }

  fun setPassword(passwordValue : String){
    _uiState.update {currentState ->
      currentState.copy(
        password = passwordValue
      )
    }
  }

  fun checkFields() : Int{
    if(_uiState.value.emailId == "") return 1
    if(_uiState.value.password == "" || _uiState.value.password.length < 8) return 2

    return 0
  }

}
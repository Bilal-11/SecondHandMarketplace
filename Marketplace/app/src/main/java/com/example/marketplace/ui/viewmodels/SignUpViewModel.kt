package com.example.marketplace.ui.viewmodels

import androidx.lifecycle.ViewModel
import com.example.marketplace.data.LoginUiState
import com.example.marketplace.data.SignUpUiState
import com.example.marketplace.data.Storehouse
import com.example.marketplace.data.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SignUpViewModel() : ViewModel() {
  private val _uiState = MutableStateFlow(SignUpUiState())
  val uiState : StateFlow<SignUpUiState> =_uiState.asStateFlow()

  fun setUsername(usernameValue : String){
    _uiState.update {currentState ->
      currentState.copy(
        username = usernameValue
      )
    }
  }

  fun setContactNumber(contactNumberValue : String){
    _uiState.update {currentState ->
      currentState.copy(
        contactNumber = contactNumberValue
      )
    }
  }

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

  fun setConfirmPassword(confirmPasswordValue : String){
    _uiState.update {currentState ->
      currentState.copy(
        confirmPassword = confirmPasswordValue
      )
    }
  }

  fun checkFields() : Int{
    if(_uiState.value.username == "") return 1
    if(_uiState.value.contactNumber == "") return 2
    if(_uiState.value.emailId == "") return 3
    if(_uiState.value.password == "" || _uiState.value.password.length < 8) return 4
    if(_uiState.value.confirmPassword == "") return 5
    if(_uiState.value.password != _uiState.value.confirmPassword) return 6

    return 0
  }

  fun resetForm() {
    _uiState.update { currentState ->
      currentState.copy(
        username = "",
        contactNumber = "",
        emailId = "",
        password = "",
        confirmPassword = ""
      )
    }
  }

}
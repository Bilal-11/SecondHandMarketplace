package com.example.marketplace.ui.viewmodels

import androidx.lifecycle.ViewModel
import com.example.marketplace.data.User
import com.example.marketplace.data.UserProfileUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class UserProfileViewModel : ViewModel() {
  private val _uiState = MutableStateFlow(UserProfileUiState())
  val uiState : StateFlow<UserProfileUiState> =_uiState.asStateFlow()

  fun setUser(userValue : User){
      _uiState.update {currentState ->
        currentState.copy(
          user = userValue
        )
      }
  }

  fun resetUser(){
    _uiState.update {currentState ->
      currentState.copy(
        user = User("TwT","TwT","TwT")
      )
    }

  }

  fun setUnameEdit(unameEditValue : String){
    _uiState.update {currentState ->
      currentState.copy(
        unameEdit = unameEditValue
      )
    }
  }
  fun setUcontactEdit(ucontactEditValue : String){
    _uiState.update {currentState ->
      currentState.copy(
        ucontactEdit = ucontactEditValue
      )
    }
  }
  fun setUemailEdit(uemailEditValue : String){
    _uiState.update {currentState ->
      currentState.copy(
        uemailEdit = uemailEditValue
      )
    }
  }

}

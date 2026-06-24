package com.example.marketplace.ui.viewmodels

import androidx.lifecycle.ViewModel
import com.example.marketplace.data.AddProductUiState
import com.example.marketplace.data.Product
import com.example.marketplace.data.SignUpUiState
import com.example.marketplace.data.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AddProductViewModel() : ViewModel() {
  private val _uiState = MutableStateFlow(AddProductUiState())
  val uiState : StateFlow<AddProductUiState> =_uiState.asStateFlow()

  fun setName(nameValue : String){
    _uiState.update {currentState ->
      currentState.copy(
        name = nameValue
      )
    }
  }

  fun setPrice(priceValue : String){
    _uiState.update {currentState ->
      currentState.copy(
        price = priceValue
      )
    }
  }

  fun setTags(tagsValue : String){
    _uiState.update {currentState ->
      currentState.copy(
        tags = tagsValue
      )
    }
  }

  fun setSpecifications(specificationsValue : String){
    _uiState.update {currentState ->
      currentState.copy(
        specifications = specificationsValue
      )
    }
  }

  fun setCurrentUser(currentUserValue : User){
    _uiState.update {currentState ->
      currentState.copy(
        currentUser = currentUserValue
      )
    }
  }

  fun resetForm(){
    _uiState.update {currentState ->
      currentState.copy(
        name = "",
        price = "",
        tags = "",
        specifications = ""
      )
    }
  }


}
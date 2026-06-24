package com.example.marketplace.ui.viewmodels

import androidx.lifecycle.ViewModel
import com.example.marketplace.data.Product
import com.example.marketplace.data.ProductUiState
import com.example.marketplace.data.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProductViewModel() : ViewModel() {
  private val _uiState = MutableStateFlow(ProductUiState())
  val uiState : StateFlow<ProductUiState> =_uiState.asStateFlow()

  fun setSearchTerm(searchValue : String){
    _uiState.update {currentState ->
      currentState.copy(
        searchTerm = searchValue
      )
    }
  }

  fun getProdList(prodListValue : List<Product>){
    _uiState.update {currentState ->
      currentState.copy(
        prodList = prodListValue
      )
    }
  }

  fun getIdList(idListValue : List<String>){
    _uiState.update {currentState ->
      currentState.copy(
        idList = idListValue
      )
    }
  }

  fun setColProds(colProdsValue : List<Product>){
    _uiState.update {currentState ->
      currentState.copy(
        colProds = colProdsValue
      )
    }
  }

  fun setColIds(colIdsValue : List<String>){
    _uiState.update {currentState ->
      currentState.copy(
        colIds = colIdsValue
      )
    }
  }

}


package com.example.marketplace.data

data class ProductUiState(
  val searchTerm : String = "",
  val prodList: List<Product> = emptyList(),
  val idList: List<String> = emptyList(),
  val colProds : List<Product> = emptyList(),
  val colIds : List<String> = emptyList()
)

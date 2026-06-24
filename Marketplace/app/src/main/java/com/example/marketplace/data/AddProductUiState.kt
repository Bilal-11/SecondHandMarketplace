package com.example.marketplace.data

data class AddProductUiState(
  val name : String = "",
  val price : String = "",
  val tags : String = "",
  val specifications : String = "",
  val currentUser : User = User("TwT","TwT","TwT")
)

package com.example.marketplace.data

import android.icu.math.BigDecimal
import android.net.Uri
import androidx.annotation.DrawableRes

data class Product(
  val name : String,
  val price : String,
  val tags : String,
  val specifications : String,
  val seller : String,
  val sellerName : String,
  val sellerContactNumber : String,
  val sellerEmail : String,
  val isSold : Boolean = false,
  var imgs : List<Uri> = emptyList()
)
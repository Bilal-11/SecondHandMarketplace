package com.example.marketplace.data

import android.net.Uri
import androidx.annotation.DrawableRes
import com.example.marketplace.R

data class User(
  val name : String,
  val contactNumber : String,
  val email : String,
  var img : List<Uri> = emptyList()
)

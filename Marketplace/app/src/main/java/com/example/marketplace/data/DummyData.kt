package com.example.marketplace.data

import android.icu.math.BigDecimal
import com.example.marketplace.R

val sellerList = listOf<User>(
  User(
    name = "Sheikh Bilal Ahmad",
    contactNumber = "+917566981662",
    email = "bilalsahmad05@gmail.com"
  ),
  User(
    name = "Dr.Nagraj Naik",
    contactNumber = "+918123449690",
    email = "example@gmail.com"
  )
)
/*
val productList = listOf<Product>(
  Product(
    image = R.drawable.alarm_clock,
    name = "Alarm Clock",
    price = BigDecimal(200.00),
    tags = listOf("Accessory","Wake Up!"), //Can be enum
    specifications = "Good condition. Good Morning.",
    seller = sellerList[0]
  ),
  Product(
    image = R.drawable.chair,
    name = "Chair",
    price = BigDecimal(150.00),
    tags = listOf("Accessory","Sit Up!"),
    specifications = "Good condition. Comfortable.",
    seller = sellerList[1]
  ),
  Product(
    image = R.drawable.bathroom_stool,
    name = "Bathroom Stool",
    price = BigDecimal(70.00),
    tags = listOf("Accessory","Sit Down!"),
    specifications = "Good condition. Nice.",
    seller = sellerList[1]
  ),
  Product(
    image = R.drawable.cloth_stand,
    name = "Cloth Stand",
    price = BigDecimal(250.00),
    tags = listOf("Accessory","Dry Clothes!"),
    specifications = "Good condition. Sturdy.",
    seller = sellerList[0]
  ),
  Product(
    image = R.drawable.electric_kettle,
    name = "Electric Kettle",
    price = BigDecimal(1250.00),
    tags = listOf("Accessory","Let Him Cook!"),
    specifications = "Good condition. Boils water in 10 seconds.",
    seller = sellerList[0]
  )
)
*/

package com.example.marketplace

import android.app.Application
import com.example.marketplace.data.AppContainer
import com.example.marketplace.data.DefaultAppContainer

class MarketplaceApplication : Application() {

lateinit var container: AppContainer

  override fun onCreate() {
    super.onCreate()
    container = DefaultAppContainer()
  }
}
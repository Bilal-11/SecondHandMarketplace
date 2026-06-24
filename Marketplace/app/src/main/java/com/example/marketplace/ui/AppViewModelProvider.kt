package com.example.marketplace.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.marketplace.MarketplaceApplication
import com.example.marketplace.ui.viewmodels.AddProductViewModel
import com.example.marketplace.ui.viewmodels.LoginViewModel
import com.example.marketplace.ui.viewmodels.ProductViewModel
import com.example.marketplace.ui.viewmodels.SettingsViewModel
import com.example.marketplace.ui.viewmodels.SignUpViewModel
import com.example.marketplace.ui.viewmodels.UserProfileViewModel

object AppViewModelProvider {
  val Factory = viewModelFactory {
    initializer {
      ProductViewModel()
    }

    initializer {
      LoginViewModel()
    }

    initializer {
      SignUpViewModel()
    }

    initializer {
      SettingsViewModel()
    }

    initializer {
      UserProfileViewModel()
    }
    initializer {
      AddProductViewModel()
    }
  }
}

fun CreationExtras.marketplaceApplication(): MarketplaceApplication =
  (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as MarketplaceApplication)
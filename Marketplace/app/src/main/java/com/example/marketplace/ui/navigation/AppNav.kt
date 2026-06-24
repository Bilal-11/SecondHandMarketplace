package com.example.marketplace.ui.navigation

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.padding
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationDefaults
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.marketplace.R
import com.example.marketplace.auth.NativeAuth
import com.example.marketplace.ui.screens.AddProductScreen
import com.example.marketplace.ui.screens.EditProfileScreen
import com.example.marketplace.ui.screens.LoginScreen
import com.example.marketplace.ui.screens.ProductScreen
import com.example.marketplace.ui.screens.SettingsScreen
import com.example.marketplace.ui.screens.SignUpScreen
import com.example.marketplace.ui.screens.UserProfile

enum class MarketplaceScreen(@StringRes val title: Int) {
  Signup(title = R.string.signup_title),
  Login(title = R.string.login_title),
  Product(title = R.string.product_title),
  Cart(title = R.string.cart_title),
  UserProfile(title = R.string.user_profile_title),
  Settings(title = R.string.settings_title),
  AddProduct(title = R.string.add_product_title),
  EditProfile(title = R.string.edit_profile_title)
}

/*TODO: (Optional) Add gesture based navigation*/


// Marketplace App Bar composable
// * The top app bar for the applications
// * Changes titles, ->action button<- and nav button based on the screen it is on
// * DO ACTION BUTTONS BASED ON SCREENS


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNav(
  navController : NavHostController =  rememberNavController()
) {
  val backStackEntry by navController.currentBackStackEntryAsState()
  val currentScreen = MarketplaceScreen.valueOf(
    backStackEntry?.destination?.route ?: MarketplaceScreen.Login.name
  )
  Scaffold(
    topBar = {
      if((currentScreen != MarketplaceScreen.Login) && (currentScreen != MarketplaceScreen.Signup)){

        /*TODO: Program what the back button on the phone does!!!*/

        TopAppBar(
          title = { Text(stringResource(id = currentScreen.title)) },
          colors =TopAppBarDefaults.mediumTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
          ),
          modifier = Modifier,
          navigationIcon = {
            if (navController.previousBackStackEntry != null) {
              IconButton(onClick = {
                navController.popBackStack()
              }) {
                Icon(
                  imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                  contentDescription = stringResource(R.string.back_button)
                )
              }
            }
          },
          actions = {
            if (currentScreen == MarketplaceScreen.Product){
              IconButton(onClick = {
                navController.navigate(MarketplaceScreen.AddProduct.name)
              }) { // DO ACTION BUTTONS BASED ON SCREENS
                Icon(
                  imageVector = Icons.Filled.Add,
                  contentDescription = null
                )
              }
            }
            else if (currentScreen == MarketplaceScreen.UserProfile){
              IconButton(onClick = {
                navController.navigate(MarketplaceScreen.EditProfile.name)
              }) {
                Icon(
                  imageVector = Icons.Filled.Create,
                  contentDescription = null
                )
              }
            }

          }
        )
      }

    },
    bottomBar = {
      if((currentScreen != MarketplaceScreen.Login) && (currentScreen != MarketplaceScreen.Signup)) {
        BottomNavigation(
          windowInsets = BottomNavigationDefaults.windowInsets
        ) {
          //Cart
          BottomNavigationItem(
            selected = currentScreen == MarketplaceScreen.Cart,
            label = {
              Text(
                text = stringResource(id = R.string.cart_nav_text),
                color = if (currentScreen == MarketplaceScreen.Cart/*<-*/) Color.Green else Color.Black
              )
            },
            onClick = {
              navController.popBackStack()
              navController.navigate(MarketplaceScreen.Cart.name)
            },
            icon = {
              Icon(
                Icons.Filled.ShoppingCart,
                contentDescription = null,
                tint = if (currentScreen == MarketplaceScreen.Cart) Color.Green else Color.Black
              )
            }
          )

          //Product
          BottomNavigationItem(
            selected = currentScreen == MarketplaceScreen.Product,
            label = {
              Text(
                text = stringResource(id = R.string.product_nav_text),
                color = if (currentScreen == MarketplaceScreen.Product) Color.Green else Color.Black
              )
            },
            onClick = {
              navController.popBackStack()
              navController.navigate(MarketplaceScreen.Product.name)
            },
            icon = {
              Icon(
                Icons.Filled.Home,
                contentDescription = null,
                tint = if (currentScreen == MarketplaceScreen.Product) Color.Green else Color.Black
              )
            }
          )

          //User Profile
          BottomNavigationItem(
            selected = currentScreen == MarketplaceScreen.UserProfile,
            label = {
              Text(
                text = stringResource(id = R.string.user_profile_nav_text),
                color = if (currentScreen == MarketplaceScreen.UserProfile) Color.Green else Color.Black
              )
            },
            onClick = {
              navController.popBackStack()
              navController.navigate(MarketplaceScreen.UserProfile.name)
            },
            icon = {
              Icon(
                Icons.Filled.Person, contentDescription = null,
                tint = if (currentScreen == MarketplaceScreen.UserProfile) Color.Green else Color.Black
              )
            }
          )

          //Settings
          BottomNavigationItem(
            selected = currentScreen == MarketplaceScreen.Settings,
            label = {
              Text(
                text = stringResource(id = R.string.settings_nav_text),
                color = if (currentScreen == MarketplaceScreen.Settings) Color.Green else Color.Black
              )
            },
            onClick = {
              navController.popBackStack()
              navController.navigate(MarketplaceScreen.Settings.name)
            },
            icon = {
              Icon(
                Icons.Filled.Settings, contentDescription = null,
                tint = if (currentScreen == MarketplaceScreen.Settings) Color.Green else Color.Black
              )
            }
          )

        }

      }
    }
  ) { innerPadding ->
    NavHost(
      navController = navController,
      startDestination = MarketplaceScreen.Login.name,
      modifier = Modifier.padding(innerPadding)
    ) {
      composable(route = MarketplaceScreen.Product.name) {
        ProductScreen(
          isCart = false,
          modifier = Modifier.padding(12.dp)
        )
      }

      composable(route = MarketplaceScreen.Cart.name) {
        ProductScreen(
          isCart = true,
          modifier = Modifier.padding(12.dp)
        )
      }

      composable(route = MarketplaceScreen.UserProfile.name) {
        UserProfile(
          uid = NativeAuth().getCurrentUid(),
          modifier = Modifier
            .padding(12.dp),
          signOutAction = {
            NativeAuth().signOut()
            navController.popBackStack()
            navController.navigate(MarketplaceScreen.Login.name)
          },
          toLogin = {
            navController.popBackStack()
            navController.navigate(MarketplaceScreen.Login.name)
          }
        )
      }

      composable(route = MarketplaceScreen.Settings.name) {
        SettingsScreen(
          modifier = Modifier
            .padding(12.dp)
        )
      }

      composable(route = MarketplaceScreen.Login.name) {
        LoginScreen(
          modifier = Modifier.padding(12.dp),
          toSignUp = {
            navController.popBackStack()
            navController.navigate(MarketplaceScreen.Signup.name)
          },
          toProduct = {
            navController.popBackStack()
            navController.navigate(MarketplaceScreen.Product.name)
          }
        )
      }

      composable(route = MarketplaceScreen.Signup.name) {
        SignUpScreen(
          modifier = Modifier.padding(12.dp),
          toLogin = {
            navController.popBackStack()
            navController.navigate(MarketplaceScreen.Login.name)
          }
        )
      }

      composable(route = MarketplaceScreen.AddProduct.name) {
        AddProductScreen(
          modifier = Modifier
            .padding(12.dp)
        )
      }

      composable(route = MarketplaceScreen.EditProfile.name) {
        EditProfileScreen(
          uid = NativeAuth().getCurrentUid(),
          toUserProfile = {
            navController.popBackStack()
          },
          modifier = Modifier
            .padding(12.dp)
        )
      }
    }

  }
}

@Composable
fun topButton(){

}


  @Preview(
    showSystemUi = true,
    showBackground = true
  )
  @Composable
  fun AppNavPreview() {
    AppNav()
  }
package com.example.marketplace.ui.screens

import android.widget.Toast
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.marketplace.R
import com.example.marketplace.auth.NativeAuth
import com.example.marketplace.ui.viewmodels.LoginViewModel

// Login Screen Composable
// -> Title Text
// -> Username Textfield
// -> Password Textfield
// -> Login Button
// -> Horizontal rule with "OR" text
// -> Social Login Buttons
// -> Forgot Password TextButton
// -> Create Account TextButton
// * "*" in password input
// * "text buttons" for forgot password and create account
// * Keyboard selection and final action selection for text fields
// * Pass in action for Login Button as parameter
// * Align login button to the side
// * Wiring for all the composables
// (*) Show password toggle button
// (*) Leading icons for the textfields
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
  modifier:Modifier = Modifier,
  toSignUp : () -> Unit = {},
  toProduct : () -> Unit = {},
  loginViewModel: LoginViewModel = viewModel() //viewmodel here for now
) {
  val uiState by loginViewModel.uiState.collectAsState()
  val nativeAuth = NativeAuth()
  val context = LocalContext.current

  Column(
    modifier = modifier
      .fillMaxSize(),
    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally
  ) {
    //Title Text
    Text(
      text = stringResource(id = R.string.login_title),
      fontSize = 36.sp
    )

    Spacer(modifier = Modifier.height(20.dp))

    //Username Textfield
    TextField(
      value = uiState.emailId,
      onValueChange = {loginViewModel.setEmailId(it)},
      label = {Text(text = stringResource(id = R.string.email_id_label))},
      singleLine = true,
      keyboardOptions = KeyboardOptions.Default.copy(
        imeAction = ImeAction.Next,
        keyboardType = KeyboardType.Email
      ),
      modifier = Modifier.width(300.dp)
    )

    Spacer(modifier = Modifier.height(12.dp))

    //Password Textfield
    TextField(
      value = uiState.password,
      onValueChange = {loginViewModel.setPassword(it)},
      label = {Text(text = stringResource(id = R.string.password_label))},
      singleLine = true,
      keyboardOptions = KeyboardOptions.Default.copy(
        keyboardType = KeyboardType.Password,
        imeAction = ImeAction.Done
      ),
      visualTransformation = PasswordVisualTransformation(),
      modifier = Modifier.width(300.dp)
    )

    Spacer(modifier = Modifier.height(16.dp))

    //Login Button
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.Center
    ){

      // Login button
      Button(
        onClick = {
          when(loginViewModel.checkFields()){
            1 -> Toast.makeText(context,"Empty Email Field", Toast.LENGTH_LONG).show()
            2 -> Toast.makeText(context,"Empty or Invalid Password",Toast.LENGTH_LONG).show()
            0 -> {
              nativeAuth.signIn(uiState.emailId,uiState.password,context,toProduct)

            }
          }
        }
      ) {
        Text(
          text = stringResource(id = R.string.login_btn_text),
          fontSize = 16.sp
        )
      }
    }


    Spacer(modifier = Modifier.height(48.dp))

    Row(
      horizontalArrangement = Arrangement.SpaceBetween,
      modifier = Modifier
        .fillMaxWidth()
    ) {
      //Forgot Password TextButton
      TextButton(onClick = {  }) {//TODO: Add forgot password functionality
        Text(text = stringResource(id = R.string.forgot_password_text))
      }

      //Create Account TextButton
      TextButton(onClick = { toSignUp() }) {
        Text(text = stringResource(id = R.string.create_account_text))
      }
    }

  }
}


// Social Login Composable
// -> Icon for the social site
// -> Sign in Text
// -> the above two arranged in a stylized button
// * Pass in action for social login button as parameter
@Composable
fun SocialLoginButton(
  @DrawableRes icon : Int,
  iconDescription : String,
  buttonTxt : String,
  action : () -> Unit,
  modifier: Modifier = Modifier,
  buttonTxtSize : Int = 16
){
  Button(onClick = action) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      modifier = modifier
    ) {
      Image(
        painter = painterResource(id = icon),
        contentDescription = iconDescription,
        contentScale = ContentScale.Fit,
        modifier = Modifier.clip(shape = CircleShape)
      )

      Spacer(modifier = Modifier.width(12.dp))

      Text(
        text = buttonTxt,
        fontSize = buttonTxtSize.sp
      )
    }
  }
}

@Preview(
  showSystemUi = true,
  showBackground = true
)
@Composable
fun LoginScreenPreview(){
  LoginScreen()
}
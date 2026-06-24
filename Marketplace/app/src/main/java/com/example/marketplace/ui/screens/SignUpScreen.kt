package com.example.marketplace.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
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
import com.example.marketplace.data.User
import com.example.marketplace.ui.viewmodels.SignUpViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(
  modifier : Modifier = Modifier,
  toLogin : () -> Unit = {},
  signUpViewModel: SignUpViewModel = viewModel()
){
  val uiState by signUpViewModel.uiState.collectAsState()
  val context = LocalContext.current
  val nativeAuth = NativeAuth()
  Column(
    modifier = modifier
      .fillMaxSize(),
    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally
  ) {
    //Title Text
    Text(
      text = stringResource(id = R.string.signup_title),
      fontSize = 36.sp
    )

    Spacer(modifier = Modifier.height(40.dp))

    //Username Textfield
    TextField(
      value = uiState.username,
      onValueChange = {signUpViewModel.setUsername(it)},
      label = { Text(text = stringResource(id = R.string.username_label)) },
      singleLine = true,
      keyboardOptions = KeyboardOptions.Default.copy(
        imeAction = ImeAction.Next
      ),
      leadingIcon = {Icon(Icons.Filled.Person,null)},
      modifier = Modifier.width(300.dp)
    )

    Spacer(modifier = Modifier.height(12.dp))

    //Contact Number Textfield
    TextField(
      value = uiState.contactNumber,
      onValueChange = {signUpViewModel.setContactNumber(it)},
      label = { Text(text = stringResource(id = R.string.contact_number_label)) },
      singleLine = true,
      keyboardOptions = KeyboardOptions.Default.copy(
        imeAction = ImeAction.Next,
        keyboardType = KeyboardType.Number
      ),
      leadingIcon = {Icon(Icons.Filled.Call,null)},
      modifier = Modifier.width(300.dp)
    )

    Spacer(modifier = Modifier.height(12.dp))

    //Email Textfield
    TextField(
      value = uiState.emailId,
      onValueChange = {signUpViewModel.setEmailId(it)},
      label = { Text(text = stringResource(id = R.string.email_id_label)) },
      singleLine = true,
      keyboardOptions = KeyboardOptions.Default.copy(
        imeAction = ImeAction.Next,
        keyboardType = KeyboardType.Email
      ),
      leadingIcon = {Icon(Icons.Filled.Email,null)},
      modifier = Modifier.width(300.dp)
    )

    Spacer(modifier = Modifier.height(12.dp))

    //Password Textfield
    TextField(
      value = uiState.password,
      onValueChange = {signUpViewModel.setPassword(it)},
      label = { Text(text = stringResource(id = R.string.password_label)) },
      singleLine = true,
      keyboardOptions = KeyboardOptions.Default.copy(
        imeAction = ImeAction.Next,
        keyboardType = KeyboardType.Password
      ),
      visualTransformation = PasswordVisualTransformation(),
      modifier = Modifier.width(300.dp)
    )

    Spacer(modifier = Modifier.height(12.dp))

    //Confirm Password Textfield
    TextField(
      value = uiState.confirmPassword,
      onValueChange = {signUpViewModel.setConfirmPassword(it)},
      label = { Text(text = stringResource(id = R.string.confirm_password_label)) },
      singleLine = true,
      keyboardOptions = KeyboardOptions.Default.copy(
        imeAction = ImeAction.Done,
        keyboardType = KeyboardType.Password
      ),
      visualTransformation = PasswordVisualTransformation(),
      modifier = Modifier.width(300.dp)
    )

    Spacer(modifier = Modifier.height(24.dp))

    //Sign Up button
    Button(
      onClick = {
        when(signUpViewModel.checkFields()){
          1 -> Toast.makeText(context,"Username cannot be empty",Toast.LENGTH_LONG).show()
          2 -> Toast.makeText(context,"Contact number cannot be empty",Toast.LENGTH_LONG).show()
          3 -> Toast.makeText(context,"Empty or Invalid Email",Toast.LENGTH_LONG).show()
          4 -> Toast.makeText(context,"Empty or Short Password",Toast.LENGTH_LONG).show()
          5 -> Toast.makeText(context,"Empty Confirm Password",Toast.LENGTH_LONG).show()
          6 -> Toast.makeText(context,"Password and Confirm Password Do Not Match",Toast.LENGTH_LONG).show()
          0 -> {

            val cu = User(
            uiState.username,
            uiState.contactNumber,
            uiState.emailId
          )
            nativeAuth.signUp(uiState.emailId,uiState.password,cu,context,toLogin)
            signUpViewModel.resetForm()
          }
        }


      }
    ) {
      Text(
        text = stringResource(id = R.string.signup_btn_text),
        fontSize = 16.sp
      )
    }

    Spacer(modifier = Modifier.height(36.dp))

    TextButton(onClick = { toLogin() }) {
      Text(
        text = stringResource(id = R.string.already_account_btn_text),
        fontSize = 14.sp
      )
    }
  }

}


@Preview(
  showSystemUi = true,
  showBackground = true
)
@Composable
fun SignUpScreenPreview(){
  SignUpScreen()
}
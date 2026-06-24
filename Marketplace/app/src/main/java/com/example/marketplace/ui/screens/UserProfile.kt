package com.example.marketplace.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.marketplace.R
import com.example.marketplace.auth.NativeAuth
import com.example.marketplace.data.Storehouse
import com.example.marketplace.data.User
import com.example.marketplace.ui.viewmodels.UserProfileViewModel

// UserProfile composable
// -> Profile picture
// -> User details (name, contact no., email)
// -> Delete profile button
@Composable
fun UserProfile(
  uid : String,
  modifier: Modifier = Modifier,
  userProfileViewModel: UserProfileViewModel = viewModel(),
  deleteProfileAction : () -> Unit = {},
  signOutAction : () -> Unit = {},
  toLogin : () -> Unit = {}
) {
  Column(
    horizontalAlignment = Alignment.CenterHorizontally,
    modifier = modifier
      .padding(12.dp)
      .fillMaxWidth()
  ) {
    val uiState by userProfileViewModel.uiState.collectAsState()
    val storehouse = Storehouse()
    storehouse.getUser(uid, userProfileViewModel)
    val user = uiState.user
    // TODO: add loading spinner TwT
    Spacer(modifier = Modifier.height(20.dp))

    Column(
      modifier = Modifier
        .fillMaxWidth()
    ) {

      AsyncImage(
        model =
        if (user.img.isNotEmpty()) {
          user.img[0]
        } else {
          R.drawable.person_icon
        },
        contentDescription = null,
        contentScale = ContentScale.Fit,
        modifier = Modifier
          .height(200.dp)
          .clip(CircleShape)
          .fillMaxWidth()
      )
      Spacer(modifier = Modifier.width(24.dp))

      Text(
        text = "Username: ${user.name}",
        fontSize = 20.sp,
        modifier = Modifier.padding(vertical = 8.dp)
      )
      Text(
        text = "Contact no.: ${user.contactNumber}",
        fontSize = 20.sp,
        modifier = Modifier.padding(vertical = 8.dp)
      )
      Text(
        text = "E-mail: ${user.email}",
        fontSize = 20.sp,
        modifier = Modifier.padding(vertical = 8.dp)
      )
    }

    Spacer(modifier = Modifier.height(20.dp))

    //Sign out
    Button(onClick = {
      signOutAction()
      userProfileViewModel.resetUser()
    }) {
      Text(text = stringResource(id = R.string.sign_out_button_text))
    }

    Spacer(modifier = Modifier.height(52.dp))

    var isDeleteAlert by remember {
      mutableStateOf(false)
    }

    if(isDeleteAlert){
      AlertDialog(
        onDismissRequest = {
          isDeleteAlert = false
        },
        confirmButton = {
          TextButton(onClick = {
            storehouse.deleteUser(NativeAuth().getCurrentUid(),toLogin)
            isDeleteAlert = false
          }) {
            Text(text = "Confirm Profile Deletion")
          }
        },
        dismissButton = {
          TextButton(onClick = {
            isDeleteAlert = false
          }) {
            Text(text = "Cancel")
          }
        },
        title = {
          Text(text = "DELETE USER PROFILE")
        },
        text = {
          Text(text = "Deleting user profile is a PERMANENT, irreversible action. Are you sure you want to delete your profile?")
        }
      )
    }

    //Delete profile button
    Button(
      onClick = {

        isDeleteAlert = true
      },
      colors = ButtonDefaults.outlinedButtonColors(Color.Red),
      shape = RectangleShape,
      modifier = Modifier.align(Alignment.End)
    ) {
      Text(text = stringResource(id = R.string.delete_profile_button_text), color = Color.White)
    }


  }

}

@Preview(
  showSystemUi = true,
  showBackground = true
)
@Composable
fun UserProfilePreview() {
  UserProfile(
    uid = "bruh",
    modifier = Modifier
      .padding(12.dp)
  )
}
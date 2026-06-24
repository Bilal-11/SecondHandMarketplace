package com.example.marketplace.ui.screens

import android.widget.Toast
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.marketplace.R
import com.example.marketplace.auth.NativeAuth
import com.example.marketplace.data.Storehouse
import com.example.marketplace.ui.viewmodels.UserProfileViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(
  uid : String,
  modifier: Modifier = Modifier,
  toUserProfile : () -> Unit,
  userProfileViewModel: UserProfileViewModel = viewModel()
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
    val ctx = LocalContext.current

    // TODO: add loading spinner TwT
    Spacer(modifier = Modifier.height(20.dp))

    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      modifier = Modifier
        .fillMaxWidth()
    ) {

      Button(
        onClick = {
        /*TODO*/
        },
        shape = RectangleShape,
        colors = ButtonDefaults.outlinedButtonColors(Color.White),
        modifier = Modifier.border(4.dp, Color(236,104,52))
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
      }


      Spacer(modifier = Modifier.width(24.dp))

      TextField(
        value = uiState.unameEdit,
        onValueChange = {userProfileViewModel.setUnameEdit(it)},
        label = {Text(text = "New Name")},
        modifier = Modifier.padding(vertical = 8.dp)
      )
      TextField(
        value = uiState.ucontactEdit,
        onValueChange = {userProfileViewModel.setUcontactEdit(it)},
        label = {Text(text = "New Contact Number")},
        modifier = Modifier.padding(vertical = 8.dp)
      )
      Text(
        text = uiState.uemailEdit,
        modifier = Modifier.padding(vertical = 8.dp)
      )
    }

    Spacer(modifier = Modifier.height(36.dp))

    //Save changes
    Button(onClick = {
      var nm = ""
      var cn = ""
      if(uiState.user.contactNumber != uiState.ucontactEdit){
        cn = uiState.ucontactEdit
      }

      if(uiState.user.name != uiState.unameEdit){
        nm = uiState.unameEdit
      }

      if(cn != ""){
        storehouse.editUserContactNo(cn,NativeAuth().getCurrentUid())
      }

      if(nm != ""){
        storehouse.editUserName(nm,NativeAuth().getCurrentUid())
      }

      Toast.makeText(ctx,"Profile changes saved",Toast.LENGTH_SHORT).show()
      toUserProfile()

    }) {
      Text(text = "Save Changes")
    }




  }

}
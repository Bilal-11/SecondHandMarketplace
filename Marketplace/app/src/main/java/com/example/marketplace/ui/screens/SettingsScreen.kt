package com.example.marketplace.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.marketplace.R
import com.example.marketplace.ui.viewmodels.SettingsViewModel

//TODO: Implement Permission Handling!

// Settings Screen Composable
// -> Permissions sections (Phone, Email, Notifications)
// -> Themes section (3 or so themes)
// -> Other settings section (Empty for now)
@Composable
fun SettingsScreen(
  modifier: Modifier = Modifier,
  settingsViewModel: SettingsViewModel = viewModel() //viewmodel here for now
){
  val uiState by settingsViewModel.uiState.collectAsState()

  Column(
    modifier = modifier.fillMaxWidth()
  ) {
    // Permissions section title
    Text(
      text = stringResource(id = R.string.permissions_section_title),
      fontSize = 32.sp
    )

    Spacer(modifier = Modifier.height(12.dp))

    // Phone permission
    permissionSwitch(
      permissionName = stringResource(id = R.string.phone_switch_text),
      switchState = uiState.phone,
      switchOnCheckedHandler = {settingsViewModel.setPhonePermission(it)}
    )

    Spacer(modifier = Modifier.height(4.dp))

    // Email permission
    permissionSwitch(
      permissionName = stringResource(id = R.string.email_switch_text),
      switchState = uiState.email,
      switchOnCheckedHandler = {settingsViewModel.setEmailPermission(it)}
    )

    Spacer(modifier = Modifier.height(4.dp))

    // Notifications permission
    permissionSwitch(
      permissionName = stringResource(id = R.string.notifications_switch_text),
      switchState = uiState.notifications,
      switchOnCheckedHandler = {settingsViewModel.setNotificationsPermission(it)}
    )

    Spacer(modifier = Modifier.height(24.dp))

    // Theme section title
    Text(
      text = stringResource(id = R.string.theme_section_title), //Implement in Theme.kt
      fontSize = 32.sp
    )
    Spacer(modifier = Modifier.height(24.dp))

    Row {
      Button(
        onClick = { /*TODO*/ },
        colors = ButtonDefaults.outlinedButtonColors(containerColor = Color(125,61,227)),
        modifier = Modifier.height(150.dp).width(150.dp),
        shape = RoundedCornerShape(12.dp)
      ) {
        Text(
          text = "Default SHM",
          color = Color.Black,
          fontSize = 20.sp
        )
      }

      Spacer(modifier = Modifier.width(12.dp))

      Button(
        onClick = { /*TODO*/ },
        colors = ButtonDefaults.outlinedButtonColors(containerColor = Color(237,117,33)),
        modifier = Modifier.height(150.dp).width(150.dp),
        shape = RoundedCornerShape(12.dp)
      ) {
        Text(
          text = "Summer",
          color = Color.Black,
          fontSize = 20.sp
        )
      }
    }


  }
}

// Permission Switch Composable
// -> Name of permission
// -> Associated switch
// Both components arranged in a row
// (*) Can add thumb icon to switch
@Composable
fun permissionSwitch(
  permissionName : String,
  switchState : Boolean,
  switchOnCheckedHandler : (Boolean) -> Unit,
  modifier: Modifier = Modifier
){
  Row(
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
    modifier = modifier.fillMaxWidth()
  ) {
    Text(
      text = permissionName,
      fontSize = 24.sp
    )
    Switch(checked = switchState, onCheckedChange = switchOnCheckedHandler)
  }
}

@Preview(
  showSystemUi = true,
  showBackground = true
)
@Composable
fun SettingsScreenPreview() {
  SettingsScreen(
    modifier = Modifier
      .padding(12.dp)
  )
}
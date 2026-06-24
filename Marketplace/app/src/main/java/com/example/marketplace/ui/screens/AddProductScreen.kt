package com.example.marketplace.ui.screens

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeightIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.ExposedDropdownMenuDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.marketplace.R
import com.example.marketplace.auth.NativeAuth
import com.example.marketplace.data.Product
import com.example.marketplace.data.Storehouse
import com.example.marketplace.ui.viewmodels.AddProductViewModel

val tagList = listOf<String>(
  "Accessory",
  "Bathroom stuff",
  "Gym",
  "Vehicle or Cycle",
  "Electronics",
  "Calculator",
  "Mobile Phones",
  "Laptop or PC",
  "Decor",
  "Footwear",
  "Clothes",
  "Notes",
  "Textbooks",
  "Subscription",
  "Tickets",
  "Food articles",
  "Plants",
  "Kitchen utilities",
  "Home appliances",
  "Furniture",
  "Stationary items",
  "Others"
)


@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterialApi::class)
@Composable
fun AddProductScreen(
  modifier : Modifier = Modifier,
  addProductViewModel: AddProductViewModel = viewModel()
){
  val uiState by addProductViewModel.uiState.collectAsState()
  val context = LocalContext.current
  val storehouse = Storehouse()
  storehouse.getUser(NativeAuth().getCurrentUid(),addProductViewModel)

  var selectedImageUris by remember{
    mutableStateOf<List<Uri>>(emptyList())
  }

  val photoLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.PickMultipleVisualMedia(),
    onResult ={uris -> selectedImageUris = uris }
  )

  var isExpanded by remember {
    mutableStateOf(false)
  }

  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .padding(12.dp),
    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally
  ) {

    item {
      //Title Text
      Text(
        text = stringResource(id = R.string.add_product_title),
        fontSize = 36.sp
      )

      Spacer(modifier = Modifier.height(36.dp))

      LazyRow(
        modifier = Modifier.requiredHeightIn(min = 12.dp,max=200.dp)
      ) {
        items(selectedImageUris){uri->
          AsyncImage(
            model = uri,
            contentDescription = null,
            contentScale = ContentScale.Crop
          )
          Spacer(modifier = Modifier.width(12.dp))
        }
      }
      
      Button(onClick = {
        photoLauncher.launch(
          PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
        )
      }) {
        Text(
          text = "Select Images",
          fontSize = 12.sp
        )
      }
      
      Spacer(modifier = Modifier.height(36.dp))

      //Product Name Textfield
      TextField(
        value = uiState.name,
        onValueChange = { addProductViewModel.setName(it) },
        label = { Text(text = stringResource(id = R.string.product_name_label)) },
        singleLine = true,
        keyboardOptions = KeyboardOptions.Default.copy(
          imeAction = ImeAction.Next
        ),
        modifier = Modifier.width(300.dp)
      )

      Spacer(modifier = Modifier.height(12.dp))

      //Price Textfield
      TextField(
        value = uiState.price,
        onValueChange = { addProductViewModel.setPrice(it) },
        label = { Text(text = stringResource(id = R.string.price_label)) },
        singleLine = true,
        keyboardOptions = KeyboardOptions.Default.copy(
          imeAction = ImeAction.Next
        ),
        modifier = Modifier.width(300.dp)
      )

      Spacer(modifier = Modifier.height(12.dp))

      ExposedDropdownMenuBox(
        expanded = isExpanded,
        onExpandedChange = {isExpanded = it}
      ) {
        TextField(
          value = uiState.tags,
          onValueChange = {},
          readOnly = true,
          label = { Text(text = stringResource(id = R.string.tags_label)) },
          trailingIcon = {
            ExposedDropdownMenuDefaults.TrailingIcon(expanded = isExpanded)
          },
          modifier = Modifier
            .width(300.dp)
            .menuAnchor()
        )

        ExposedDropdownMenu(
          expanded = isExpanded,
          onDismissRequest = { isExpanded = false }
        ) {
          for(tag in tagList){
            DropdownMenuItem(
              text = {
                Text(text = tag)         
              },
              onClick = {
                addProductViewModel.setTags(tag)
                isExpanded = false
              }
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      //Specifications Textfield
      TextField(
        value = uiState.specifications,
        onValueChange = { addProductViewModel.setSpecifications(it) },
        label = { Text(text = stringResource(id = R.string.specifications_label)) },
        singleLine = false,
        keyboardOptions = KeyboardOptions.Default.copy(
          imeAction = ImeAction.Done
        ),
        modifier = Modifier
          .width(300.dp)
          .height(120.dp),
        maxLines = 5
      )

      Spacer(modifier = Modifier.height(24.dp))

      //Add Product button
      Button(onClick = {

        val product = Product(
          uiState.name,
          uiState.price,
          uiState.tags,
          uiState.specifications,
          NativeAuth().getCurrentUid(),
          sellerName = uiState.currentUser.name,
          sellerContactNumber = uiState.currentUser.contactNumber,
          sellerEmail = uiState.currentUser.email,
          false
        )

        Storehouse().saveProduct(product,selectedImageUris)
        addProductViewModel.resetForm()
        selectedImageUris = emptyList()
        Toast.makeText(context, "Product added successfully", Toast.LENGTH_SHORT).show()
      }) {
        Text(
          text = stringResource(id = R.string.add_product_button_text),
          fontSize = 16.sp
        )
      }
    }

  }



}


@Preview(
  showSystemUi = true,
  showBackground = true
)
@Composable
fun AddProductScreenPreview(){
  AddProductScreen()
}

package com.example.marketplace.ui.screens

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeightIn
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.startActivity
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.marketplace.R
import com.example.marketplace.auth.NativeAuth
import com.example.marketplace.data.Product
import com.example.marketplace.data.Storehouse
import com.example.marketplace.ui.viewmodels.ProductViewModel


// Product Screen Composable
// -> Search Box Composable
// -> Filter button
// -> Lazy column of ProductItems / Lazy grid of ProductItems (based on screen size)
// * Add the three buttons implementations for the product items
// * Preserve the lazycolumn scroll state through bottom nav bar navigations
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductScreen(
  isCart : Boolean,
  modifier: Modifier = Modifier,
  productViewModel: ProductViewModel = viewModel()
){
  val uiState by productViewModel.uiState.collectAsState()
  val prodList = uiState.colProds
  val idList = uiState.colIds
  val storehouse = Storehouse()


  if(isCart){
    storehouse.getCart(NativeAuth().getCurrentUid(),productViewModel)
  }else{
    storehouse.getAllProducts(productViewModel)
  }

  if(uiState.searchTerm == ""){
    productViewModel.setColProds(uiState.prodList)
    productViewModel.setColIds(uiState.idList)
  }

  var isFilterExpanded by remember {
    mutableStateOf(false)
  }



  val fl = tagList.toMutableList()
  fl.add(0,"None")
  val filterList = fl.toList()
  val (selectedOption, onOptionSelected) = remember { mutableStateOf(filterList[0]) }

  Column(
    modifier = modifier
  ) {
    Row {
      //Search Box Composable
      SearchBox(
        searchFieldState = uiState.searchTerm,
        searchOnValueChange = {
          productViewModel.setSearchTerm(it)
        },
        searchAction = {
          if(uiState.searchTerm == ""){
            productViewModel.setColProds(uiState.prodList)
            productViewModel.setColIds(uiState.idList)
          }
          else{
            val pdl = mutableListOf<Product>()
            val idl = mutableListOf<String>()
            for(prod in prodList){
              if(prod.name.contains(uiState.searchTerm,true)){
                val idx = prodList.indexOf(prod)
                pdl.add(prod)
                idl.add(idList[idx])
              }
              else{
                continue
              }
            }

            productViewModel.setColProds(pdl.toList())
            productViewModel.setColIds(idl.toList())

          }
        }
      )

      Spacer(modifier = Modifier.width(12.dp))

      ExposedDropdownMenuBox(
        expanded = isFilterExpanded,
        onExpandedChange = {isFilterExpanded = it},
        modifier = Modifier
      ) {
        //Filter button
        Button(
          onClick = {

          },
          shape = RectangleShape,
          modifier = Modifier
            .height(56.dp)
            .requiredWidth(64.dp)
            .menuAnchor()
        ) {
          Icon(
            painter = painterResource(id = R.drawable.filter_icon),
            contentDescription = stringResource(id = R.string.filter_button_text),
            tint = Color.White
          )
        }
        ExposedDropdownMenu(
          expanded = isFilterExpanded,
          onDismissRequest = { isFilterExpanded = false },
          modifier = Modifier
            .width(250.dp)
            .selectableGroup()
        ) {
          filterList.forEach {text ->

            DropdownMenuItem(
              text = {
                Row(
                  Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .selectable(
                      selected = (text == selectedOption),
                      onClick = {
                        onOptionSelected(text)
                        if (text == "None") {
                          productViewModel.setColProds(uiState.prodList)
                          productViewModel.setColIds(uiState.idList)
                          productViewModel.setSearchTerm("")
                          return@selectable
                        }

                        productViewModel.setSearchTerm(" ")

                        val pdl = mutableListOf<Product>()
                        val idl = mutableListOf<String>()
                        for (prod in uiState.prodList) {
                          if (prod.tags == text) {
                            val idx = uiState.prodList.indexOf(prod)
                            pdl.add(prod)
                            idl.add(uiState.idList[idx])
                          } else {
                            continue
                          }
                        }

                        productViewModel.setColProds(pdl.toList())
                        productViewModel.setColIds(idl.toList())
                      },
                      role = Role.RadioButton
                    )
                    .padding(horizontal = 16.dp),
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  RadioButton(
                    selected = (text == selectedOption),
                    onClick = null
                  )
                  Text(
                    text = text,
                    modifier = Modifier.padding(start = 16.dp)
                  )
                }
              },
              onClick = {

              }
            )

          }
        }



      }

    }
    
    Spacer(modifier = Modifier.height(12.dp))



    LazyColumn {
      items(prodList){product ->
        val index = prodList.indexOf(product)
        val id = idList[index]
        ProductItem(
          product = product,
          id = id,
          isCart = isCart,
          modifier = Modifier
            .padding(12.dp)
        )

      }
    }



  }
}


// Product Item Composable
// One post in the product gallery
// -> Product Image
// -> Product Information
// -> Three buttons in a row
// --> Contact Seller (Whatsapp, Phone, Email)
// --> Add/Remove from cart
// --> Options (Report, Mark as Claimed, Edit)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductItem(
  product: Product,
  id : String,
  isCart: Boolean,
  modifier: Modifier = Modifier
){
  val ctx = LocalContext.current

  Card(
    modifier = modifier
      .fillMaxWidth()
      .border(2.dp, Color(60, 60, 60), RoundedCornerShape(12.dp))
  ){
    LazyRow(
      modifier = Modifier.requiredHeightIn(max = 200.dp)
    ) {

        items(
          if(product.imgs.isNotEmpty()){
            product.imgs
          }
          else{
            listOf(R.drawable.producticon)
          }
        ) { uri ->
          AsyncImage(
            model = uri,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
              .height(200.dp)
              .fillMaxWidth()
          )
          Spacer(modifier = Modifier.width(12.dp))
        }

    }

    Text(
      text = "Product name: ${product.name}",
      fontSize = 20.sp,
      modifier = Modifier.padding(start = 4.dp)
    )
    Text(
      text = "Price: ${product.price}",
      fontSize = 20.sp,
      modifier = Modifier.padding(start = 4.dp)
    )
    Text(
      text = "Seller: ${product.sellerName}",
      fontSize = 20.sp,
      modifier = Modifier.padding(start = 4.dp)
    )
    Text(
      text = "Tags: ${product.tags}",
      fontSize = 20.sp,
      modifier = Modifier.padding(start = 4.dp)
    )

    Text(
      text = "Specifications: ${product.specifications}",
      fontSize = 20.sp,
      modifier = Modifier.padding(start = 4.dp)
    )

    var isExpanded by remember {
      mutableStateOf(false)
    }

    var isExpanded2 by remember {
      mutableStateOf(false)
    }

    var isDeleteAlert by remember {
      mutableStateOf(false)
    }

    var isMarkSoldAlert by remember {
      mutableStateOf(false)
    }

    if(isDeleteAlert){
      AlertDialog(
        onDismissRequest = {
          isDeleteAlert = false
        },
        confirmButton = {
          TextButton(onClick = {
            Storehouse().deleteProduct(id)
            isDeleteAlert = false
          }) {
            Text(text = "Confirm")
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
          Text(text = "DELETE PRODUCT")
        },
        text = {
          Text(text = "Deleting a product PERMANENTLY removes it from the app. Are you sure you want to delete this product?")
        }
      )
    }

    if(isMarkSoldAlert){
      AlertDialog(
        onDismissRequest = {
          isMarkSoldAlert = false
        },
        confirmButton = {
          TextButton(onClick = {
            Storehouse().deleteProduct(id)
            isMarkSoldAlert = false
          }) {
            Text(text = "Confirm")
          }
        },
        dismissButton = {
          TextButton(onClick = {
            isMarkSoldAlert = false
          }) {
            Text(text = "Cancel")
          }
        },
        title = {
          Text(text = "MARK PRODUCT AS SOLD")
        },
        text = {
          Text(text = "Marking a product as sold PERMANENTLY removes it from the app. Are you sure you want to mark this product as sold?")
        }
      )
    }

    Row(
      modifier = Modifier
    ){
      // Contact Seller Button
      ExposedDropdownMenuBox(
        expanded = isExpanded,
        onExpandedChange = {isExpanded = it},
        modifier = Modifier
          .weight(1f)
          .height(53.dp)
      ) {
        Button(
          onClick = { },
          shape = RectangleShape,
          colors = ButtonDefaults.outlinedButtonColors(containerColor = Color(236,104,52)),
          modifier = Modifier
            .menuAnchor()
        ) {
          Text(text = stringResource(id = R.string.contact_seller_button_text), color = Color.White)
        }

        ExposedDropdownMenu(
          expanded = isExpanded,
          onDismissRequest = { isExpanded = false }
        ) {
          DropdownMenuItem(
            text = {
              Text(
                text = "Phone call"
              )
            },
            onClick = {
              val u = Uri.parse("tel:"+product.sellerContactNumber)
              val i = Intent(Intent.ACTION_DIAL,u)
              try {
                ctx.startActivity(i)
              }catch (s : SecurityException){
                /*TODO*/
              }
              isExpanded = false
            }
          )

          DropdownMenuItem(
            text = {
              Text(text = "E-mail")
            },
            onClick = {
              val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_EMAIL,arrayOf(product.sellerEmail))
                putExtra(Intent.EXTRA_SUBJECT,"Deal request from Second-Hand Marketplace app")
                putExtra(Intent.EXTRA_TEXT,"I wanted to contact you regarding your product " + product.name + ". *Fill in the rest*")
              }
              if(intent.resolveActivity(ctx.packageManager) != null){
                startActivity(ctx,intent,null)
              }
              isExpanded = false
            }
          )

          DropdownMenuItem(
            text = {
              Text(text = "WhatsApp")
            },
            onClick = {
              if(isWhatsappInstalled(ctx)){
                val msg = "Hi. I wanted to contact you regarding your product, " + product.name + " from the Second Hand Marketplace app."
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://api.whatsapp.com/send?phone="+product.sellerContactNumber+"&text="+msg))
                startActivity(ctx,intent,null)
              }
              else{
                Toast.makeText(ctx,"WhatsApp not installed on this device",Toast.LENGTH_SHORT)
              }
              isExpanded = false
            }
          )

        }
      }

      // Add to cart button
      Button(
        onClick = {
          if(isCart){
            Storehouse().removeFromCart(NativeAuth().getCurrentUid(),id)
          }
          else{
            Storehouse().addToCart(NativeAuth().getCurrentUid(),id)
          }

        },
        shape = RectangleShape,
        colors = ButtonDefaults.outlinedButtonColors(containerColor = Color(0xFF6650a4)),
        modifier = Modifier
          .weight(1f)
          .height(53.dp)//THIS IS SO WRONG!
      ) {
        Text(text = stringResource(id =
        if(isCart){
          R.string.remove_cart_button_text
        }
        else{
            R.string.add_cart_button_text
        }
        ),
          color = Color.White
        )
      }

      // Options Button
      ExposedDropdownMenuBox(
        expanded = isExpanded2,
        onExpandedChange = {isExpanded2 = it},
        modifier = Modifier
          .weight(1f)
          .height(53.dp)
      ) {
        Button(
          onClick = { },
          shape = RectangleShape,
          colors = ButtonDefaults.outlinedButtonColors(containerColor = Color(37,182,147)),
          modifier = Modifier
            .height(53.dp)
            .menuAnchor()
        ) {
          Text(text = stringResource(id = R.string.options_button_text),color = Color.White)
        }

        ExposedDropdownMenu(
          expanded = isExpanded2,
          onDismissRequest = { isExpanded2 = false },
          modifier = Modifier.width(100.dp)
        ) {
          if(product.seller == NativeAuth().getCurrentUid())
          {
            DropdownMenuItem(
              text = {
                Text(text = "Mark product as Sold",modifier = Modifier.padding(horizontal = 2.dp))
                Divider(
                  modifier = Modifier.padding(vertical = 2.dp),
                  thickness = 2.dp
                )
              },
              onClick = {
                isMarkSoldAlert = true
                isExpanded2 = false
              }
            )
            DropdownMenuItem(
              text = {
                Text(text = "Delete product post",modifier = Modifier.padding(horizontal = 2.dp))
                Divider(
                  modifier = Modifier.padding(vertical = 2.dp),
                  thickness = 2.dp
                )
              },
              onClick = {
                isDeleteAlert = true
                isExpanded2 = false
              }
            )

          }
        }
      }



    }

  }
}

// Search Box Composable
// -> TextField for entering search term
// -> Button for actioning the search
// -> TextField and Button are joined together
// * Keyboard action for search box text field
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBox(
  modifier: Modifier = Modifier,
  searchFieldState : String,
  searchOnValueChange : (String) -> Unit,
  searchAction : () -> Unit
){
  Row(
    modifier = modifier
  ){
    // Search field
    OutlinedTextField(
      value = searchFieldState,
      onValueChange = searchOnValueChange,
      shape = RectangleShape,
      singleLine = true,
      keyboardOptions = KeyboardOptions.Default.copy(
        imeAction = ImeAction.Search
      ),
      keyboardActions = KeyboardActions(onSearch = { searchAction() }),
      modifier = Modifier.fillMaxWidth(0.6f) //Hard coded value just to make the search box and filter button look fine together
    )

    // Search Button
    Button(
      onClick = searchAction,
      shape = RectangleShape,
      modifier = Modifier.height(56.dp)
    ) {
      Icon(
        imageVector = Icons.Filled.Search,
        contentDescription = stringResource(id = R.string.search_button_text)
      )
    }

  }
}

fun isWhatsappInstalled(
  context : Context
) : Boolean {
  var whatsappInstalled : Boolean
  try{
    context.packageManager.getPackageInfo("com.whatsapp",PackageManager.GET_ACTIVITIES)
    whatsappInstalled = true
  }
  catch (e:PackageManager.NameNotFoundException){
    whatsappInstalled = false
  }

  return whatsappInstalled
}


@Preview(
  showSystemUi = true,
  showBackground = true
)
@Composable
fun ProductScreenPreview() {
  ProductScreen(
    isCart = false,
    modifier = Modifier
      .padding(12.dp)
  )
}
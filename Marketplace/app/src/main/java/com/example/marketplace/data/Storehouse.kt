package com.example.marketplace.data

import android.net.Uri
import com.example.marketplace.auth.NativeAuth
import com.example.marketplace.ui.viewmodels.AddProductViewModel
import com.example.marketplace.ui.viewmodels.ProductViewModel
import com.example.marketplace.ui.viewmodels.UserProfileViewModel
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.google.firebase.storage.ktx.storage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import kotlin.random.Random

class Storehouse {
  private val userCollection = Firebase.firestore.collection("Users")
  private val productCollection = Firebase.firestore.collection("Products")
  private val cartCollection = Firebase.firestore.collection("Carts")
  private val storage = Firebase.storage.reference


  fun saveUser(user : User, uid : String) = CoroutineScope(Dispatchers.IO).launch {
    try{
      userCollection.document(uid).set(user).await()
    }
    catch (e:Exception){

    }
  }

  fun getUser(uid: String, upvm : UserProfileViewModel) {
    CoroutineScope(Dispatchers.IO).launch {
      try{
        val querySnapshot = userCollection.document(uid).get().await()
        val name = querySnapshot.data?.get("name").toString()
        val email = querySnapshot.data?.get("email").toString()
        val contactNumber = querySnapshot.data?.get("contactNumber").toString()

        withContext(Dispatchers.Main){
          upvm.setUser(User(name,contactNumber,email))
          upvm.setUemailEdit(email)
        }

      }
      catch (e:Exception){

      }

    }

  }

  fun getUser(uid: String, apvm : AddProductViewModel) {
    CoroutineScope(Dispatchers.IO).launch {
      try{
        val querySnapshot = userCollection.document(uid).get().await()
        val name = querySnapshot.data?.get("name").toString()
        val email = querySnapshot.data?.get("email").toString()
        val contactNumber = querySnapshot.data?.get("contactNumber").toString()

        withContext(Dispatchers.Main){
          apvm.setCurrentUser(User(name,contactNumber,email))
        }

      }
      catch (e:Exception){

      }

    }

  }




  fun saveProduct(product : Product,uris : List<Uri>) = CoroutineScope(Dispatchers.IO).launch {
    try{
      val imgList = mutableListOf<Uri>()
      for(uri in uris){
        val filename = "image/" + NativeAuth().getCurrentUid()+ "/" + product.name + (0..10000).random().toString()

        val downloadUrl = storage.child(filename)
          .putFile(uri).await()
          .storage.downloadUrl.await()
        imgList.add(downloadUrl)
      }
      product.imgs = imgList.toList()
      productCollection.document().set(product).await()
    }
    catch (e:Exception){

    }
  }

  fun getAllProducts(pvm : ProductViewModel) {

    productCollection
      .addSnapshotListener{querySnapshot, firebaseFirestoreException ->
      firebaseFirestoreException?.let{
        return@addSnapshotListener
      }

      querySnapshot?.let{
        val prodList = mutableListOf<Product>()
        val idList = mutableListOf<String>()
        for(document in querySnapshot.documents){
          val name = document.data?.get("name").toString()
          val price = document.data?.get("price").toString()
          val tags = document.data?.get("tags").toString()
          val specifications = document.data?.get("specifications").toString()
          val seller = document.data?.get("seller").toString()
          val sellerName = document.data?.get("sellerName").toString()
          val sellerContactNumber = document.data?.get("sellerContactNumber").toString()
          val sellerEmail = document.data?.get("sellerEmail").toString()
          val sold = document.data?.get("sold").toString()
          val imgs = document.get("imgs") as List<Uri>

          val prod = Product(
            name = name,
            price = price,
            tags = tags,
            specifications = specifications,
            seller = seller,
            sellerName = sellerName,
            sellerContactNumber = sellerContactNumber,
            sellerEmail = sellerEmail,
            isSold = sold.toBoolean(),
            imgs = imgs
          )
          prodList.add(prod)
          idList.add(document.id)
        }

        pvm.getProdList(prodList.toList())
        pvm.getIdList(idList.toList())

      }

    }

  }

  fun createCart(uid : String) = CoroutineScope(Dispatchers.IO).launch {
    try{
      val cart = Cart(emptyList())
      cartCollection.document(uid).set(cart).await()
    }
    catch (e:Exception){

    }
  }

  fun addToCart(uid: String,pid : String) = CoroutineScope(Dispatchers.IO).launch {
    try {
      val present = cartCollection.whereArrayContains("savedProducts",pid).get().await()
      var p = false
      for(doc in present){
        if(doc.id == uid)
        {
          p = true
          break
        }
      }

      if(p){
        return@launch
      }
      cartCollection.document(uid).update("savedProducts",FieldValue.arrayUnion(pid)).await()
    }
    catch (e:Exception){

    }
  }

  fun removeFromCart(uid: String,pid : String) = CoroutineScope(Dispatchers.IO).launch {
    try {
      cartCollection.document(uid).update("savedProducts",FieldValue.arrayRemove(pid)).await()

    }
    catch (e:Exception){

    }
  }

  fun getCart(uid : String, pvm : ProductViewModel) {
    cartCollection.document(uid).addSnapshotListener(){querySnapshot, firebaseFirestoreException ->
      firebaseFirestoreException?.let{
        return@addSnapshotListener
      }

      querySnapshot?.let {
        val cart = it.get("savedProducts") as List<String>
        getProductList(cart,pvm)
      }

    }
  }

  fun getProductList(idList : List<String>, pvm : ProductViewModel) = CoroutineScope(Dispatchers.IO).launch {
    try {
      val prodList = mutableListOf<Product>()
      for(idee in idList){
        val document = productCollection.document(idee).get().await()

        val name = document.data?.get("name").toString()
        val price = document.data?.get("price").toString()
        val tags = document.data?.get("tags").toString()
        val specifications = document.data?.get("specifications").toString()
        val seller = document.data?.get("seller").toString()
        val sellerName = document.data?.get("sellerName").toString()
        val sellerContactNumber = document.data?.get("sellerContactNumber").toString()
        val sellerEmail = document.data?.get("sellerEmail").toString()
        val sold = document.data?.get("sold").toString()
        val imgs = document.get("imgs") as List<Uri>

        val prod = Product(
          name = name,
          price = price,
          tags = tags,
          specifications = specifications,
          seller = seller,
          sellerName = sellerName,
          sellerContactNumber = sellerContactNumber,
          sellerEmail = sellerEmail,
          isSold = sold.toBoolean(),
          imgs = imgs
        )
        prodList.add(prod)
      }

      withContext(Dispatchers.Main){
        pvm.getProdList(prodList.toList())
        pvm.getIdList(idList)
      }

    }
    catch (e : Exception){

    }
  }


  fun deleteProduct(pid : String) = CoroutineScope(Dispatchers.IO).launch {
    try{
      val querySnapshot = cartCollection.whereArrayContains("savedProducts",pid).get().await()
      for(doc in querySnapshot){
        val uid = doc.id
        cartCollection.document(uid).update("savedProducts",FieldValue.arrayRemove(pid)).await()
      }

      productCollection.document(pid).delete().await()
      //firebase storage
    }
    catch (e : Exception){

    }
  }

  fun deleteUser(uid : String, toLogin : () -> Unit) = CoroutineScope(Dispatchers.IO).launch {
    try {
      val querySnapshot = productCollection.whereEqualTo("seller",uid).get().await()
      for(doc in querySnapshot){
        val pid = doc.id
        deleteProduct(pid)
      }

      cartCollection.document(uid).delete().await()
      userCollection.document(uid).delete().await()

      NativeAuth().deleteUser(toLogin)

    }
    catch (e : Exception){

    }
  }

  fun editUserContactNo(contactNo : String, uid : String) = CoroutineScope(Dispatchers.IO).launch {
    try{
      userCollection.document(uid).update("contactNumber",contactNo).await()
      val querySnapshot = productCollection.whereEqualTo("seller",uid).get().await()
      for(doc in querySnapshot){
        val pid = doc.id
        productCollection.document(pid).update("sellerContactNumber",contactNo).await()
      }
    }
    catch (e : Exception){

    }
  }

  fun editUserName(name : String, uid : String) = CoroutineScope(Dispatchers.IO).launch {
    try{
      userCollection.document(uid).update("name",name).await()
      val querySnapshot = productCollection.whereEqualTo("seller",uid).get().await()
      for(doc in querySnapshot){
        val pid = doc.id
        productCollection.document(pid).update("sellerName",name).await()
      }
    }
    catch (e : Exception){

    }
  }

}


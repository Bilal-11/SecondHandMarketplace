package com.example.marketplace.auth

import android.content.Context
import android.widget.Toast
import com.example.marketplace.data.Storehouse
import com.example.marketplace.data.User
import com.example.marketplace.ui.viewmodels.UserProfileViewModel
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class NativeAuth() {
  private val auth = Firebase.auth
  private val storehouse = Storehouse()


  fun signUp(email : String, password : String, user : User, context: Context, toLogin : () -> Unit){

    auth.createUserWithEmailAndPassword(email,password).addOnCompleteListener{
      if(it.isSuccessful){
        Toast.makeText(context,"Sign Up successful", Toast.LENGTH_LONG).show()
        val currentUser = auth.currentUser
        if (currentUser != null) {
          storehouse.saveUser(user,currentUser.uid)
          storehouse.createCart(currentUser.uid)
        }
        auth.signOut()
        toLogin()
      }
      else{
        val t = 1+3/*TODO: Remove these*/
        Toast.makeText(context,"Sign Up NOT successful. Try again.",Toast.LENGTH_LONG).show()
      }
    }

  }

  fun signIn(email : String, password : String, context: Context,toProduct : () -> Unit){
    auth.signInWithEmailAndPassword(email,password).addOnCompleteListener{
      if(it.isSuccessful){
        val t = 1+3
        val currentUser = auth.currentUser
        if(currentUser != null){
          val Uid = currentUser.uid

          val p = 1+3
        }
        Toast.makeText(context,"Login successful", Toast.LENGTH_SHORT).show()
        toProduct()
      } else{
        val t = 1+3
        Toast.makeText(context,"Login Failed. Try again.", Toast.LENGTH_LONG).show()
      }
    }
  }

  fun signOut(){
    val str = getCurrentUid()
    auth.signOut()
  }


  fun getCurrentUid(): String{
    val currentUser = auth.currentUser
    if(currentUser != null) {
      val Uid = currentUser.uid
      return Uid
    }
    return "nullz" //error check for "nullz"
  }

  fun deleteUser(toLogin: () -> Unit){
    val currentUser = auth.currentUser
    if(currentUser != null) {
      currentUser.delete().addOnCompleteListener {
        if(it.isSuccessful){
          toLogin()
        }
        else{

        }
      }

    }
  }

}
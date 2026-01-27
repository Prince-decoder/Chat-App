package com.ChatApp

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ChatApp.DataManagement.AuthViewModel
import com.ChatApp.DataManagement.Results

@Composable
fun LoginPage(navController: NavController,
              authViewModel: AuthViewModel)
{
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val result  by authViewModel.authResults.observeAsState()
    val context = LocalContext.current

    Column(modifier = Modifier.fillMaxSize()
        .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally)
    {
        OutlinedTextField(value = email,
            onValueChange = {
                email= it
            }, label = { Text("Email") },
            modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = password,
            onValueChange = {
                password= it
            }, label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth())

        Button(onClick = {
            authViewModel.login(email = email, password = password)
            when(result)
            {
                is Results.Success ->{
                    navController.navigate(Screens.ChatRoomList.route)
                }
                is Results.Error -> {

                }
                else -> {
                    email = ""
                    password = ""
                    Toast.makeText(context,"Retry !", Toast.LENGTH_SHORT).show()
                }
            }
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Log_in")
        }



        Row(modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center)
        {
            Text("Don't have account ?")
            TextButton(onClick = {
                navController.navigate(Screens.Register.route)
            })
            {
                Text("Register")
            }
        }
    }
}

//@Preview(showSystemUi = true)
//@Composable
//fun demo()
//{
//    LoginPage()
//}
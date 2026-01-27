package com.ChatApp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ChatApp.DataManagement.AuthViewModel

@Composable
fun RegisterPage(
    authViewModel: AuthViewModel,navController: NavController)
{
    var Fname by remember { mutableStateOf("") }
    var Lname by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize()
        .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally)
    {
        OutlinedTextField(value = Fname,
            onValueChange = {
                Fname= it
            }, label = {Text("First Name")},
            modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = Lname,
            onValueChange = {
                Lname= it
            }, label = {Text("Last Name")},
            modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = email,
            onValueChange = {
                email= it
            }, label = {Text("email")},
            modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = password,
            onValueChange = {
                password= it
            }, label = {Text("Password")},
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(10.dp))
        Button(onClick = {
            authViewModel.signUp(email = email, firstname = Fname, lastname = Lname, password = password)
            email=""
            password =""
            Fname=""
            Lname= ""
            navController.navigate(Screens.Login.route)
        }, modifier = Modifier.fillMaxWidth())
        {
             Text("Sign Up")
        }

        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically)
        {
            Text("Already have an account ?")
            TextButton(onClick = {
                navController.navigate(Screens.Login.route)
            })
            {
                Text("Log_in")
            }
        }
    }

}


//@Preview(showSystemUi = true)
//@Composable
//fun demo()
//{
//    RegisterPage()
//}
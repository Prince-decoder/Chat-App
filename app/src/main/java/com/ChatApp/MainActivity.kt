package com.ChatApp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ChatApp.ui.theme.Practice_FiredatabaseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            Practice_FiredatabaseTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavigationControl(modifier = Modifier.padding(innerPadding),navController)
                }
            }
        }
    }
}

@Composable
fun NavigationControl(modifier: Modifier,navHostController: NavHostController)
{

    // need change further
    NavHost(navController = navHostController, startDestination = Screens.Register.route)
    {
        composable(Screens.Register.route)
        {
            RegisterPage(navHostController)
        }
        composable(Screens.Login.route)
        {
            LoginPage(navHostController)
        }
        composable(Screens.ChatRoomList.route)
        {
            ChatListRoomPage()
        }
        composable(Screens.ChatRoom.route) {  }
    }
}
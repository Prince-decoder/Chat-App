package com.ChatApp

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ChatApp.ChatData.RoomViewModel
import com.ChatApp.DataManagement.AuthViewModel
import com.ChatApp.ui.theme.Practice_FiredatabaseTheme

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val roomViewModel: RoomViewModel = viewModel()
            val authViewModel: AuthViewModel= viewModel()
            val navController = rememberNavController()
            Practice_FiredatabaseTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavigationControl(modifier = Modifier.padding(innerPadding),navController, authViewModel = authViewModel, roomViewModel = roomViewModel)
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun NavigationControl(modifier: Modifier,navHostController: NavHostController
,authViewModel: AuthViewModel,roomViewModel: RoomViewModel)
{
    val startDestination = if (authViewModel.inLoggedIn) {
        Screens.Login.route       // already registered → login
    } else {
        Screens.Register.route    // new user → register
    }

    // need change further
    NavHost(navController = navHostController, startDestination = startDestination)
    {
        composable(Screens.Register.route)
        {
            RegisterPage(navController = navHostController, authViewModel = authViewModel)
        }
        composable(Screens.Login.route)
        {
            LoginPage(navController = navHostController, authViewModel = authViewModel)
        }
        composable(Screens.ChatRoomList.route)
        {
            ChatListRoomPage(navController = navHostController,roomViewModel = roomViewModel)
        }
        composable(Screens.ChatRoom.route)
        {
            val roomId: String = it.arguments?.getString("roomId")?:""
            ChatRoomPage(roomId = roomId)
        }
    }
}
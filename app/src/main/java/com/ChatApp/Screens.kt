package com.ChatApp

sealed class Screens(val route: String) {
    object Login : Screens("Login")
    object Register: Screens("Sign_in")
    object ChatRoomList: Screens("ChatRoomList")
    object ChatRoom: Screens("ChatRoom")
}
package com.ChatApp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ChatApp.ChatData.Room
import com.ChatApp.ChatData.RoomViewModel

@Composable
fun ChatListRoomPage(navController: NavController,
                     roomViewModel: RoomViewModel)
{
    val rooms by roomViewModel.rooms.observeAsState(emptyList())
    var showDialog by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize()
        .padding(20.dp))
    {
        Text("Chat Rooms", fontSize = 20.sp,
            fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(rooms){
                RoomItem(it, navController = navController)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))


        Button(onClick = {
            showDialog = true
        }, modifier = Modifier.fillMaxWidth())
        {
            Text("Create Room")
        }
    }
    if(showDialog)
    {
        AlertDialog(onDismissRequest = {
            showDialog= false
        }, text = {
            OutlinedTextField(modifier = Modifier.fillMaxWidth(),
                value = name,
                onValueChange = {
                    name= it
                }, singleLine = true)
        }, confirmButton = {
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween)
            {
                Button(onClick = {
                    if(name.isNotBlank())
                    {
                        showDialog=false
                        roomViewModel.createRoom(name)
                    }
                }) {
                    Text("Add")
                }
                Button(onClick = {})
                {
                    Text("Cancel")
                }
            }
        }, title = {
            Text("Create a new room")
        })
    }
}


@Composable
fun RoomItem(room: Room,navController: NavController)
{
    Row(modifier = Modifier.fillMaxWidth()
        .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween)
    {
        Text(text = room.name, fontSize = 20.sp,
            fontWeight = FontWeight.Bold)
        OutlinedButton(onClick = {
            navController.navigate("${Screens.ChatRoom.route}/${room.id}")
        })
        {
            Text("Join")
        }
    }
}
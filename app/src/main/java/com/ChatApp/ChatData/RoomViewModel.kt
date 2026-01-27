package com.ChatApp.ChatData

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ChatApp.DataManagement.Injection
import com.ChatApp.DataManagement.Results
import kotlinx.coroutines.launch

class RoomViewModel: ViewModel()
{
    private val _rooms = MutableLiveData<List<Room>>()
    val rooms: LiveData<List<Room>> get() = _rooms
    private val roomRepository: RoomRepository
    init {
        roomRepository= RoomRepository(Injection.instance())
        listenForRoomUpdates()
    }

    fun createRoom(name : String)
    {
        viewModelScope.launch {
            roomRepository.createRoom(name = name)
        }
    }

    private fun listenForRoomUpdates() {
        viewModelScope.launch {
            // .collect will run as long as the ViewModel is alive.
            // Every time the repository's Flow emits a new result, this code will run.
            roomRepository.getRoomsRealtime().collect { result ->
                when (result) {
                    is Results.Success -> {
                        // Update the LiveData with the new list of rooms.
                        // Your UI will automatically react to this change.
                        _rooms.value = result.data
                    }
                    is Results.Error -> {
                        // Optionally handle the error, e.g., show a message.
                        // For now, we'll do nothing.
                    }
                }
            }
        }
    }
}
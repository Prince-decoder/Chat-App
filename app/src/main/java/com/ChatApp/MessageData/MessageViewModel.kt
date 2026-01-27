package com.ChatApp.MessageData

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ChatApp.DataManagement.Injection
import com.ChatApp.DataManagement.Results
import com.ChatApp.DataManagement.UserData
import com.ChatApp.DataManagement.UserRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch

class MessageViewModel : ViewModel() {

    private val messageRepository: MessageRepository
    private val userRepository: UserRepository
    init {
        messageRepository = MessageRepository(Injection.instance())
        userRepository = UserRepository(FirebaseAuth.getInstance(),
            Injection.instance()
        )
        loadCurrentUser()
    }
    private val _messages= MutableLiveData<List<Message>>()
    val messages: LiveData<List<Message>> get() = _messages
    private val _roomId = MutableLiveData<String>()
    private  val _currentUser = MutableLiveData<UserData>()
    val currentUser : LiveData<UserData> get() = _currentUser

    private fun loadCurrentUser()
    {
        viewModelScope.launch {
            when(val result = userRepository.getCurrentUser())
            {
                is Results.Success<*> -> _currentUser.value = result.data as UserData?
                is Results.Error ->
                {

                }
            }
        }
    }

    fun loadMessages()
    {
        viewModelScope.launch {

                messageRepository.getChatMessages(_roomId.value.toString())
                    .collect { _messages.value= it }
        }
    }
    fun sendMessage(text: String) {
        if (_currentUser.value != null) {
            val message = Message(
                senderFirstName = _currentUser.value!!.firstname,
                senderId = _currentUser.value!!.email,
                text = text,
                timestamp = System.currentTimeMillis(),
                isSentByCurrentUser = true
            )
            viewModelScope.launch {
                when (messageRepository.sendMessage(_roomId.value.toString(), message)) {
                    is Results.Success -> Unit
                    is Results.Error -> {

                    }
                }
            }
        }
    }

    fun setRoomId(roomId: String) {
        _roomId.value = roomId
        loadMessages()
    }
}
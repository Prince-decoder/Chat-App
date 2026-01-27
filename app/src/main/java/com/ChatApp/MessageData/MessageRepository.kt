package com.ChatApp.MessageData

import androidx.room.util.copy
import com.ChatApp.DataManagement.Results
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import java.lang.Exception
import kotlin.jvm.java

class MessageRepository(private val firestore: FirebaseFirestore) {



    suspend fun sendMessage(roomId: String, message: Message): Results<Unit> =
        try {
        firestore.collection("rooms").document(roomId)
            .collection("messages").add(message).await()
        Results.Success(Unit)
    } catch (e: Exception) {
        Results.Error(e)
    }

    fun getChatMessages(roomId: String): Flow<List<Message>> = callbackFlow {
        val subscription = firestore.collection("rooms").document(roomId)
            .collection("messages")
            .orderBy("timestamp")
            .addSnapshotListener { querySnapshot, _ ->
                querySnapshot?.let {
                    trySend(it.documents.map { doc ->
                        doc.toObject(Message::class.java)!!.copy()
                    }).isSuccess
                }
            }

        awaitClose { subscription.remove() }
    }
}
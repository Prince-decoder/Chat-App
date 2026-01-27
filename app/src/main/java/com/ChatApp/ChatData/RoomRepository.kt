package com.ChatApp.ChatData

import com.ChatApp.DataManagement.Results
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow



class RoomRepository (private val firestore: FirebaseFirestore) {
    suspend fun createRoom(name: String): Results<Unit> =
        try {
            val room = Room(name = name)
            firestore.collection("rooms").add(room).await()
            Results.Success(Unit)
        } catch (e: Exception) {
            Results.Error(e)
        }

    suspend fun getRooms(): Results<List<Room>> =
        try {
            val querySnapshot = firestore.collection("rooms").get().await()
            val rooms = querySnapshot.documents.map {
                it.toObject(Room::class.java)!!.copy(id = it.id)
            }
            Results.Success(rooms)
        } catch (e: Exception) {
            Results.Error(e)
        }
    fun getRoomsRealtime(): Flow<Results<List<Room>>> = callbackFlow {
        // Create a reference to the "rooms" collection in Firestore
        val collection = firestore.collection("rooms")

        // Attach a snapshot listener to the collection
        val listener = collection.addSnapshotListener { snapshot, error ->
            if (error != null) {
                // If there's an error, send it through the flow and close
                trySend(Results.Error(error))
                close()
                return@addSnapshotListener
            }

            if (snapshot != null) {
                // Map the documents to your Room data class
                val rooms = snapshot.documents.map {
                    it.toObject(Room::class.java)!!.copy(id = it.id)
                }
                // "trySend" will emit the new list to the collector (your ViewModel)
                trySend(Results.Success(rooms))
            }
        }

        // This block is called when the coroutine that collects the flow is cancelled.
        // It's crucial for cleaning up the listener to prevent memory leaks.
        awaitClose {
            listener.remove()
        }
    }


}
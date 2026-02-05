package com.example.todo_list.data

import com.example.todo_list.domain.ToDo
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class FirebaseToDoRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) : ToDoRepository {

    private fun todosCollectionRef(ownerId: String) =
        firestore.collection("users").document(ownerId).collection("todos")

    override fun observeTodos(ownerId: String): Flow<List<ToDo>> = callbackFlow {
        val registration: ListenerRegistration = todosCollectionRef(ownerId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    val todos = snapshot.documents.mapNotNull { doc ->
                        try {
                            val id = doc.id
                            val title = doc.getString("title") ?: ""
                            val description = doc.getString("description")
                            val isCompleted = doc.getBoolean("isCompleted") ?: false
                            val owner = doc.getString("ownerId") ?: ownerId
                            val createdAt = doc.getLong("createdAt")
                            val updatedAt = doc.getLong("updatedAt")
                            val dateMillis = doc.getLong("dateMillis")     // ← NOVO
                            val timeMillis = doc.getLong("timeMillis")     // ← NOVO
                            ToDo(
                                id = id,
                                title = title,
                                description = description,
                                dateMillis = dateMillis,                    // ← NOVO
                                timeMillis = timeMillis,                    // ← NOVO
                                isCompleted = isCompleted,
                                ownerId = owner,
                                createdAt = createdAt,
                                updatedAt = updatedAt
                            )
                        } catch (_: Exception) {
                            null
                        }
                    }
                    trySend(todos)
                }
            }
        awaitClose { registration.remove() }
    }

    override suspend fun addTodo(todo: ToDo): Result<String> = try {
        val data = mapOf(
            "title" to todo.title,
            "description" to todo.description,
            "dateMillis" to todo.dateMillis,     // ← NOVO
            "timeMillis" to todo.timeMillis,     // ← NOVO
            "isCompleted" to todo.isCompleted,
            "ownerId" to todo.ownerId,
            "createdAt" to (todo.createdAt ?: System.currentTimeMillis()),
            "updatedAt" to (todo.updatedAt ?: System.currentTimeMillis())
        )
        val docRef = todosCollectionRef(todo.ownerId).add(data).await()
        Result.success(docRef.id)
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun updateTodo(todo: ToDo): Result<Unit> = try {
        val data = mapOf(
            "title" to todo.title,
            "description" to todo.description,
            "isCompleted" to todo.isCompleted,
            "ownerId" to todo.ownerId,
            "updatedAt" to System.currentTimeMillis()
        )
        todosCollectionRef(todo.ownerId).document(todo.id).set(data).await()
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun deleteTodo(id: String, ownerId: String): Result<Unit> = try {
        todosCollectionRef(ownerId).document(id).delete().await()
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }
}

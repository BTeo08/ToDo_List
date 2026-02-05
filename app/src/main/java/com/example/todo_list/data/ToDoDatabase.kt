package com.example.todo_list.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [ToDoEntity:: class],
    version = 1,
)
abstract class ToDoDatabase: RoomDatabase() {

    abstract val toDoDao : ToDoDao
    companion object {
        @Volatile
        private var INSTANCE: ToDoDatabase? = null

        fun getDatabase(context: Context): ToDoDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ToDoDatabase::class.java,
                    "todo-app"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
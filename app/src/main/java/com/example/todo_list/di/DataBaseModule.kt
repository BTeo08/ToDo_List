package com.example.todo_list.di

import android.content.Context
import com.example.todo_list.data.ToDoDao
import com.example.todo_list.data.ToDoDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataBaseModule {
    @Provides
    @Singleton
    fun provideToDoDatabase(@ApplicationContext context: Context):
            ToDoDatabase = ToDoDatabase.getDatabase(context)

    @Provides
    fun provideToDoDao(db: ToDoDatabase): ToDoDao = db.toDoDao
}
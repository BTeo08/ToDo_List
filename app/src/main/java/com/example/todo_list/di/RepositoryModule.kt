package com.example.todo_list.di

import com.example.todo_list.data.AuthRepository
import com.example.todo_list.data.FirebaseAuthRepository
import com.example.todo_list.data.FirebaseToDoRepository
import com.example.todo_list.data.ToDoRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideAuthRepository(auth: FirebaseAuth): AuthRepository = FirebaseAuthRepository(auth)

    @Provides
    @Singleton
    fun provideToDoRepository(firestore: FirebaseFirestore): ToDoRepository = FirebaseToDoRepository(firestore)
}

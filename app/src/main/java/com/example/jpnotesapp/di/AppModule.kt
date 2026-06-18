package com.example.jpnotesapp.di

import android.content.Context
import com.example.jpnotesapp.data.room.database.TaskDAO
import com.example.jpnotesapp.data.room.database.TaskDataBase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideTaskDatabase(@ApplicationContext context: Context) : TaskDataBase{
        return TaskDataBase.getDatabase(context)
    }

    @Provides
    @Singleton
    fun provideTaskDao(taskDataBase: TaskDataBase): TaskDAO{
            return taskDataBase.taskDao
    }

}
package com.example.jpnotesapp.repository

import com.example.jpnotesapp.data.room.database.TaskDAO
import com.example.jpnotesapp.data.room.database.TaskDataBase
import com.example.jpnotesapp.data.room.database.TaskItem
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class TaskRepository @Inject  constructor(private val dao: TaskDAO) {


    fun getAllTasks(): Flow<List<TaskItem>> {

       return dao.getAllTasks()
    }

    suspend fun insertTask(task: TaskItem) {
        dao.insert(task)
    }

    suspend fun updateTask(task: TaskItem){
        dao.update(task)
    }

    suspend fun deleteTask(task: TaskItem){
        dao.delete(task)
    }
}

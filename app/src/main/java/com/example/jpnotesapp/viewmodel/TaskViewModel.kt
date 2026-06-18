package com.example.jpnotesapp.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jpnotesapp.data.room.database.TaskDataBase
import com.example.jpnotesapp.data.room.database.TaskItem
import com.example.jpnotesapp.repository.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(private val repository: TaskRepository): ViewModel() {

    val allTasks = repository.getAllTasks().stateIn(
        scope = viewModelScope,
        SharingStarted.WhileSubscribed(5000L),
        emptyList()
    )

    fun addTask(task: TaskItem){
        viewModelScope.launch {
            repository.insertTask(task)
        }
    }

    fun updateTask(task: TaskItem){
        viewModelScope.launch {
            repository.updateTask(task)
        }
    }

    fun deleteTask(task: TaskItem) {
        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }


}
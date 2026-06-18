package com.example.jpnotesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import com.example.jpnotesapp.data.room.database.TaskDataBase
import com.example.jpnotesapp.repository.TaskRepository
import com.example.jpnotesapp.ui.screens.TaskScreen
import com.example.jpnotesapp.ui.theme.JPNotesAppTheme
import com.example.jpnotesapp.viewmodel.TaskViewModel
import com.example.jpnotesapp.viewmodel.TaskViewModelFactory
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private lateinit var taskViewModel: TaskViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 1. create database object
//
//        val database = TaskDataBase.getDatabase(this)
//
//        // 2. create repo with db
//
//        val repository = TaskRepository(database.taskDao)
//
//        // 3. create view model factory
//
//        val factory = TaskViewModelFactory(repository)
//
//        // 4. create view model
//        val viewModel = ViewModelProvider(
//                this,
//                factory,
//        )[TaskViewModel::class.java]

        enableEdgeToEdge()
        setContent {
            JPNotesAppTheme {
               TaskScreen()
            }
        }
    }
}


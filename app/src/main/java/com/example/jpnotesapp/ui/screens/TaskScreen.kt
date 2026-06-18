package com.example.jpnotesapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.jpnotesapp.R
import com.example.jpnotesapp.data.room.database.TaskItem
import com.example.jpnotesapp.ui.theme.Content
import com.example.jpnotesapp.ui.theme.Text
import com.example.jpnotesapp.ui.theme.Theme
import com.example.jpnotesapp.viewmodel.TaskViewModel
import dagger.hilt.android.lifecycle.HiltViewModel

//@Preview(showBackground = true, showSystemUi = true)
@Composable
//fun TaskScreen(){
fun TaskScreen(viewModel: TaskViewModel = hiltViewModel()) {

    var taskToEdit by remember { mutableStateOf<TaskItem?>(null) }
    var showEditDialog by remember { mutableStateOf(false) }
    val notes by viewModel.allTasks.collectAsState(initial = emptyList())

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    taskToEdit = null
                    showEditDialog = true
                },
                shape = RoundedCornerShape(20.dp),
                containerColor = Theme,
                contentColor = Content,
                elevation = FloatingActionButtonDefaults.elevation(
                    defaultElevation = 8.dp
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add"
                )

                Text(
                    text = "Add Task"
                )
            }
        }
    ) { innerPadding ->

        // Screen Content

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),

            ) {
            Text(
                text = "My Tasks",
                style = MaterialTheme.typography.headlineLarge
                    .copy(
                        color = Content,
                        fontWeight = FontWeight.Bold
                    ),
            )

            if (!notes.isEmpty()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceAround,
                ) {
                    Text(
                        text = buildAnnotatedString {
                            withStyle(
                                SpanStyle(
                                    color = Color.Green,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp
                                )
                            ) {
                                append("${notes.count { it.isDone }}")
                            }
                            append(" Completed ")
                        },
                        style = MaterialTheme.typography.labelLarge
                            .copy(
                                color = Text,
                                fontWeight = FontWeight.SemiBold,

                                ),
                    )

                    Text(
                        text = buildAnnotatedString {
                            withStyle(
                                SpanStyle(
                                    color = MaterialTheme.colorScheme.error,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp

                                )
                            ) {
                                append("${notes.count { !it.isDone }}")
                            }
                            append(" Pending ")
                        },
                        style = MaterialTheme.typography.labelLarge
                            .copy(
                                color = Text,
                                fontWeight = FontWeight.SemiBold
                            ),
                    )

                }
            }

            // task items

            if (notes.isEmpty()) {

                Box(
                    modifier = Modifier.fillMaxHeight(),
                    contentAlignment = Alignment.Center
                ) {

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Icon(
                            painter = painterResource(R.drawable.no_tasks),
                            contentDescription = "tasks empty",
                            tint = Theme
                        )

                        Text(
                            text = "No Tasks Added Yet",
                            style = MaterialTheme.typography.labelLarge
                                .copy(
                                    color = Color.Red,
                                    fontWeight = FontWeight.SemiBold
                                ),
                            textAlign = TextAlign.Center
                        )
                    }
                }

            } else {

                LazyColumn(
                    modifier = Modifier.fillMaxHeight(),
                    contentPadding = PaddingValues(bottom = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    items(notes) { task ->
                        TaskItemCard(
                            task = task,
                            onEditClick = {
                                taskToEdit = task
                                showEditDialog = true
                            },
                            onCheckClick = { checked ->
                                viewModel.updateTask(
                                    TaskItem(
                                        id = task.id,
                                        taskName = task.taskName,
                                        isDone = checked
                                    )
                                )
                            },
                            onDeleteClick = {
                                viewModel.deleteTask(task)
                            }
                        )

                    }

                }

            }

        }

    }

    if (showEditDialog) {
        TaskEditor(
            task = taskToEdit,
            onCancel = {
                showEditDialog = false
                taskToEdit = null
            },
            onSave = { newName ->
                if (taskToEdit == null) {
                    viewModel.addTask(TaskItem(taskName = newName, isDone = false))
                } else {
                    taskToEdit?.let { currentTask ->
                        viewModel.updateTask(currentTask.copy(taskName = newName))
                    }

                }
                showEditDialog = false
                taskToEdit = null
            }
        )
    }

}


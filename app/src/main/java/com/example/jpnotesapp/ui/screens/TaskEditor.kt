package com.example.jpnotesapp.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jpnotesapp.data.room.database.TaskItem
import com.example.jpnotesapp.ui.theme.Content
import com.example.jpnotesapp.ui.theme.Theme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskEditor(
    task: TaskItem?,
    onCancel : ()-> Unit,
    onSave : (String)-> Unit
) {

    var taskName by remember { mutableStateOf(task?.taskName ?: "") }

    ModalBottomSheet(
        modifier = Modifier.fillMaxWidth()
            .padding(16.dp)
            .navigationBarsPadding(),
        onDismissRequest = {onCancel()},
        containerColor = Color.White
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = if(task == null) "Create New Task" else "Edit Task",
                color = Content,
                fontSize = 24.sp,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold
            )

            OutlinedTextField(
                value = taskName,
                onValueChange = {it->
                    taskName = it
                },
                label = {
                    Text(
                        text = "Task Name",
                        color = Content.copy(0.9f),
                        fontWeight = FontWeight.SemiBold
                    )
                },
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Red.copy(0.8f),
                    unfocusedBorderColor = Theme.copy(0.9f),
                    focusedLabelColor = Color.Red.copy(0.8f)
                )

            )

            OutlinedButton(
                onClick = {
                    onSave(taskName.trim())
                },
                enabled = taskName.isNotBlank(),
                border = BorderStroke(
                    width = 1.dp,
                    color = Content
                ),
                colors = ButtonDefaults.outlinedButtonColors(

                )

            ) {
                Text(
                    text = "Submit",
                    color = Theme,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

    }

}
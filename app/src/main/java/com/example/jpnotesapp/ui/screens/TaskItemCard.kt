package com.example.jpnotesapp.ui.screens

import android.content.res.Resources
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jpnotesapp.data.room.database.TaskItem
import com.example.jpnotesapp.ui.theme.Content
import com.example.jpnotesapp.ui.theme.Text
import com.example.jpnotesapp.ui.theme.Theme


@Composable
fun TaskItemCard(
task: TaskItem,
onEditClick: () -> Unit,
onDeleteClick:() -> Unit,
onCheckClick: (Boolean) -> Unit
) {

    var context = LocalContext.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.LightGray

        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        )
    ) {

        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Checkbox(
                checked = task.isDone,
                onCheckedChange = { checked->
                    onCheckClick(checked)
                },
                colors = CheckboxDefaults.colors(
                    checkedColor = Theme,
                    uncheckedColor = Content,
                    checkmarkColor = Color.Red

                )
            )
            Text(
                text = task.taskName,

                color = if (task.isDone) Color.Red else Color.Black,
                textDecoration = if(task.isDone) TextDecoration.LineThrough else TextDecoration.None,
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        onEditClick()
                        if(task.isDone) {
                            Toast.makeText(context, "Edit false", Toast.LENGTH_SHORT).show()
                        } else{
                            Toast.makeText(context, "Edit true", Toast.LENGTH_SHORT).show()

                        }
                    },
                    enabled = if (task.isDone) false else true
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edit",
                        tint = Text
                    )
                }

                IconButton(
                    onClick = {
                        onDeleteClick()
                    }
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Delete,
                        contentDescription = "Delete",
                        tint = Color.Red
                    )
                }
            }
        }




    }

}
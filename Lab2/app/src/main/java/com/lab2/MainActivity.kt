package com.lab2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.lab2.ui.theme.Lab2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab2Theme {
                MainActivityScreen()
            }
        }
    }
}

@Composable
fun MainActivityScreen() {
    val tasksList = remember { mutableStateListOf<TaskItem>() }
    val taskId = remember { mutableStateOf("") }
    val taskName = remember { mutableStateOf("") }
    val taskDetails = remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFECEFF1)),
    ) {
        LazyColumn(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(16.dp)
                .weight(1f)
        ) {
            items(tasksList) { task ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .background(Color.White),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(8.dp)
                    ) {
                        Column {
                            Text(text = "ID: ${task.id}", fontWeight = FontWeight.Bold)
                            Text(text = "Name: ${task.name}")
                            Text(text = "Details: ${task.details}")
                        }
                    }
                    Button(
                        onClick = { tasksList.remove(task) },
                        colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.pink)),
                        modifier = Modifier
                            .padding(end = 8.dp)
                    ) {
                        Text("Delete")
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            TextField(
                value = taskId.value,
                onValueChange = { taskId.value = it },
                label = { Text("ID", color = colorResource(id = R.color.pink)) },
                colors = TextFieldDefaults.colors(focusedIndicatorColor = colorResource(id = R.color.pink), cursorColor = colorResource(id = R.color.pink)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            )
            TextField(
                value = taskName.value,
                onValueChange = { taskName.value = it },
                label = { Text("Name", color = colorResource(id = R.color.pink)) },
                colors = TextFieldDefaults.colors(focusedIndicatorColor = colorResource(id = R.color.pink), cursorColor = colorResource(id = R.color.pink)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            )
            TextField(
                value = taskDetails.value,
                onValueChange = { taskDetails.value = it },
                label = { Text("Details", color = colorResource(id = R.color.pink)) },
                colors = TextFieldDefaults.colors(focusedIndicatorColor = colorResource(id = R.color.pink), cursorColor = colorResource(id = R.color.pink)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            )
            Button(
                onClick = {
                    if (taskId.value.isNotBlank() && taskName.value.isNotBlank() && taskDetails.value.isNotBlank())
                    {
                        tasksList.add(TaskItem(taskId.value, taskName.value, taskDetails.value))
                        taskId.value = ""
                        taskName.value = ""
                        taskDetails.value = ""
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.pink)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Add")
            }
        }
    }
}

data class TaskItem(val id: String, val name: String, val details: String)

@Preview
@Composable
fun MainActivityPreview() {
    Lab2Theme {
        MainActivityScreen()
    }
}

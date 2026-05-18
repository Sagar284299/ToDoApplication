package com.example.todoapp.screens

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.todoapp.viewmodel.ToDoViewModel
import java.util.Calendar

@Composable
fun AddTaskScreen(

    navController: NavController,
    viewModel: ToDoViewModel
) {
    val context =
        LocalContext.current
    var task by remember {
        mutableStateOf("")
    }
    var dueDate by remember {
        mutableStateOf("")
    }
    Column(
        modifier =
        Modifier
            .fillMaxSize().padding(16.dp)
    ) {
        OutlinedTextField(
            value = task,
            onValueChange = {
                task = it
            },
            label = {
                Text("Task")
            },
            modifier =
            Modifier.fillMaxWidth()
        )

        Spacer(
            modifier =
            Modifier.height(10.dp)
        )
        OutlinedTextField(
            value = dueDate,
            onValueChange = {},
            readOnly = true,
            label = {
                Text("Select Date")
            },
            modifier =
            Modifier.fillMaxWidth()
        )
        Spacer(
            modifier =
            Modifier.height(10.dp)
        )
        Button(
            onClick = {
                val calendar =
                    Calendar.getInstance()
                DatePickerDialog(
                    context,
                    { _, year, month, day ->
                        dueDate =
                            "$day/${month + 1}/$year"
                    },
                    calendar.get(
                        Calendar.YEAR
                    ),
                    calendar.get(
                        Calendar.MONTH
                    ),
                    calendar.get(
                        Calendar.DAY_OF_MONTH
                    )
                ).show()
            },
            modifier =
            Modifier.fillMaxWidth()

        ) {
            Text(
                "Pick Date"
            )
        }
        Spacer(
            modifier =
            Modifier.height(20.dp)
        )
        Button(
            onClick = {
                if(task.isNotBlank()) {
                    viewModel.addTask(
                        task,

                        dueDate
                    )
                    navController.navigate(
                        "allTasks"
                    )
                }
            },
            modifier =
            Modifier.fillMaxWidth()
        ) {
            Text("Save Task")
        }
    }
}
package com.example.todoapp

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todoapp.navigation.AppNavigation
import com.example.todoapp.ui.theme.ToDoAppTheme
import com.example.todoapp.viewmodel.ToDoViewModel
import java.util.Calendar

class MainActivity : ComponentActivity() {

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ToDoAppTheme {
                //TodoScreen()
                AppNavigation()
            }
        }
    }
}

//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun TodoScreen(
//    viewModel: ToDoViewModel =
//        viewModel(
//            factory =
//            ToDoViewModelFactory(
//                LocalContext.current
//                    .applicationContext
//            )
//        )
//) {
//    val context =
//        LocalContext.current
//    var task by remember {
//        mutableStateOf("")
//    }
//    var dueDateTime by remember {
//        mutableStateOf("")
//    }
//    val taskList = viewModel.getFilteredTasks()
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = {
//                    Text(
//                        text = "To-Do App",
//                        fontWeight =
//                        FontWeight.Bold
//                    )
//                }
//            )
//        }
//
//    ) { innerPadding ->
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(innerPadding)
//                .padding(16.dp)
//
//        ) {
//
//            OutlinedTextField(
//                value = task,
//                onValueChange = {
//                    task = it
//                },
//                label = {
//                    Text("Enter Task")
//                },
//
//                modifier =
//                Modifier.fillMaxWidth()
//
//            )
//            Spacer(
//                modifier =
//                Modifier.height(10.dp)
//            )
//            OutlinedTextField(
//                value = dueDateTime,
//                onValueChange = {},
//                readOnly = true,
//                label = {
//                    Text("Select Due Date")
//                },
//
//                modifier =
//                Modifier.fillMaxWidth()
//            )
//            Spacer(
//                modifier =
//                Modifier.height(10.dp)
//            )
//            Button(
//                onClick = {
//                    val currentDate = Calendar.getInstance()
//                    DatePickerDialog(context,
//                        { _, year, month, day -> val selectedDate = "$day/${month + 1}/$year"   // after user selects the date callback is going to executes
//
//                            TimePickerDialog(context,
//                                { _, hour, minute ->
//                                    dueDateTime = "$selectedDate  $hour:$minute"
//                                },
//
//                                currentDate.get(Calendar.HOUR_OF_DAY),
//
//                                currentDate.get(Calendar.MINUTE), true
//
//                            ).show()
//
//                        },
//
//                        currentDate.get(Calendar.YEAR),
//
//                        currentDate.get(Calendar.MONTH),
//
//                        currentDate.get(Calendar.DAY_OF_MONTH)
//
//                    ).show()
//                },
//                modifier =
//                Modifier.fillMaxWidth()
//            ) {
//                Text(
//                    "Pick Due Date & Time"
//                )
//            }
//            Spacer(
//                modifier =
//                Modifier.height(10.dp)
//            )
//
//            Button(
//                onClick = {
//                    if(task.isNotBlank()){
//                        viewModel.addTask(task, dueDateTime)
//                        task = ""
//                        dueDateTime = ""
//                    }
//                },
//                modifier =
//                Modifier.fillMaxWidth()
//            ) {
//                Text("Add Task")
//            }
//            Spacer(
//                modifier =
//                Modifier.height(20.dp)
//            )
//            Row(
//                modifier =
//                Modifier.fillMaxWidth(),
//
//                horizontalArrangement =
//                Arrangement.SpaceEvenly
//            ) {
//                Button(
//                    onClick = {
//                        viewModel.currentFilter.value = TaskFilter.ALL  // here currentfilter stores the current active filter
//                    }
//                ) {
//                    Text("All")
//                }
//
//                Button(
//                    onClick = {
//                        viewModel.currentFilter.value = TaskFilter.COMPLETED  // Compose recomposes automatically.
//                    }
//                ) {
//                    Text("Completed")
//                }
//
//                Button(
//                    onClick = {
//                        viewModel.currentFilter.value = TaskFilter.PENDING
//                    }
//                ) {
//                    Text("Pending")
//                }
//            }
//            Spacer(
//                modifier =
//                Modifier.height(20.dp)
//            )
//            LazyColumn(
//                verticalArrangement =
//                Arrangement.spacedBy(10.dp)
//
//            ) {
//                itemsIndexed(taskList) { index, currentTask ->
//                    TaskItem(
//                        task = currentTask,
//                        viewModel = viewModel,
//                        onDelete = {
//                            viewModel.deleteTask(currentTask)
//                        },
//                        onMoveUp = {
//                            if(index > 0){
//                                viewModel.moveTask(index, index - 1)
//                            }
//                        },
//                        onMoveDown = {
//                            if(index < taskList.lastIndex){
//                                viewModel.moveTask(
//                                    index,
//                                    index + 1
//                                )
//                            }
//                        }
//                    )
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun TaskItem(
//
//    task: ToDo,
//    viewModel: ToDoViewModel,
//    onDelete: () -> Unit,
//    onMoveUp: () -> Unit,
//    onMoveDown: () -> Unit
//) {
//
//    Card(
//        modifier =
//        Modifier.fillMaxWidth(),
//        elevation =
//        CardDefaults.cardElevation(
//            defaultElevation = 4.dp
//        )
//    ) {
//        Column(
//            modifier =
//            Modifier.padding(14.dp)
//
//        ) {
//            Row(
//                modifier =
//                Modifier.fillMaxWidth(),
//
//                horizontalArrangement =
//                Arrangement.SpaceBetween,
//
//                verticalAlignment =
//                Alignment.CenterVertically
//
//            ) {
//                Row(
//                    verticalAlignment =
//                    Alignment.CenterVertically
//
//                ) {
//                    Checkbox(
//                        checked =
//                        task.isCompleted,
//                        onCheckedChange = { viewModel.toggleTask(task)
//                        }
//                    )
//                    Column {
//
//                        Text(
//                            text = task.title,
//
//                            style =
//                            MaterialTheme
//                                .typography
//                                .bodyLarge
//                        )
//
//                        Text(
//                            text =
//                            "Due: ${task.dueDateTime}",
//
//                            style =
//                            MaterialTheme
//                                .typography
//                                .bodySmall
//                        )
//                    }
//                }
//
//                IconButton(
//                    onClick = {
//                        onDelete()
//                    }
//                ) {
//
//                    Icon(
//                        imageVector =
//                        Icons.Default.Delete,
//
//                        contentDescription =
//                        "Delete"
//                    )
//
//                }
//
//            }
//
//            Spacer(
//                modifier =
//                Modifier.height(10.dp)
//            )
//
//            Row(
//
//                horizontalArrangement =
//                Arrangement.spacedBy(10.dp)
//
//            ) {
//
//                Button(
//                    onClick = {
//                        onMoveUp()
//                    }
//                ) {
//                    Text("↑")
//                }
//
//                Button(
//                    onClick = {
//                        onMoveDown()
//                    }
//                ) {
//                    Text("↓")
//                }
//
//            }
//
//        }
//
//    }
//
//}
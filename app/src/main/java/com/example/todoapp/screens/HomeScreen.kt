package com.example.todoapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.todoapp.ToDo
import com.example.todoapp.api.ToDoResponse
import com.example.todoapp.viewmodel.ToDoViewModel

@Composable
fun HomeScreen(

    viewModel: ToDoViewModel

) {

    LaunchedEffect(Unit) {

        viewModel.fetchApiTodos()
    }

    val pendingTasks =

        viewModel.taskList.filter {

            !it.isCompleted
        }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)

    ) {

        Text(

            text = "Pending Local Tasks",

            style =
            MaterialTheme
                .typography
                .headlineSmall,

            fontWeight =
            FontWeight.Bold
        )

        Spacer(
            modifier =
            Modifier.height(20.dp)
        )

        if (pendingTasks.isEmpty()) {

            Text(

                text =
                "No Pending Tasks",

                style =
                MaterialTheme
                    .typography
                    .bodyLarge
            )
        }

        else {

            LazyColumn(

                verticalArrangement =
                Arrangement.spacedBy(10.dp)

            ) {

                items(pendingTasks) { task ->

                    PendingTaskItem(

                        task = task,

                        viewModel = viewModel
                    )
                }
            }
        }

        Spacer(
            modifier =
            Modifier.height(25.dp)
        )

        HorizontalDivider()

        Spacer(
            modifier =
            Modifier.height(20.dp)
        )

        Text(

            text = "Online API Tasks",

            style =
            MaterialTheme
                .typography
                .headlineSmall,

            fontWeight =
            FontWeight.Bold
        )

        Spacer(
            modifier =
            Modifier.height(20.dp)
        )

        LazyColumn(

            verticalArrangement =
            Arrangement.spacedBy(10.dp)

        ) {

            items(viewModel.apiTasks) { apiTask ->

                ApiTaskItem(
                    apiTask = apiTask
                )
            }
        }
    }
}

@Composable
fun PendingTaskItem(

    task: ToDo,

    viewModel: ToDoViewModel

) {

    Card(

        modifier =
        Modifier.fillMaxWidth(),

        elevation =
        CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )

    ) {

        Row(

            modifier =
            Modifier
                .fillMaxWidth()
                .padding(14.dp),

            horizontalArrangement =
            Arrangement.SpaceBetween,

            verticalAlignment =
            Alignment.CenterVertically
        ) {

            Column {

                Text(

                    text = task.title,

                    style =
                    MaterialTheme
                        .typography
                        .bodyLarge
                )

                Spacer(
                    modifier =
                    Modifier.height(4.dp)
                )

                Text(

                    text =
                    "Due: ${task.dueDateTime}",

                    style =
                    MaterialTheme
                        .typography
                        .bodySmall
                )
            }

            Checkbox(

                checked =
                task.isCompleted,

                onCheckedChange = {

                    viewModel.toggleTask(task)
                }
            )
        }
    }
}

@Composable
fun ApiTaskItem(

    apiTask: ToDoResponse

) {

    Card(

        modifier =
        Modifier.fillMaxWidth(),

        elevation =
        CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )

    ) {

        Column(

            modifier =
            Modifier.padding(14.dp)

        ) {

            Text(

                text = apiTask.title,

                style =
                MaterialTheme
                    .typography
                    .bodyLarge
            )

            Spacer(
                modifier =
                Modifier.height(6.dp)
            )

            Text(

                text =
                if(apiTask.completed)
                    "Completed"
                else
                    "Pending",

                style =
                MaterialTheme
                    .typography
                    .bodySmall
            )
        }
    }
}
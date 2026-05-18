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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todoapp.TaskFilter
import com.example.todoapp.ToDo
import com.example.todoapp.viewmodel.ToDoViewModel
import org.burnoutcrew.reorderable.ReorderableItem
import org.burnoutcrew.reorderable.detectReorderAfterLongPress
import org.burnoutcrew.reorderable.rememberReorderableLazyListState
import org.burnoutcrew.reorderable.reorderable

@Composable
fun AllTasksScreen(

    viewModel: ToDoViewModel

) {
    var selectedDate by remember {

        mutableStateOf("")
    }
    val taskList =

        if(selectedDate.isBlank()) {

            viewModel.getFilteredTasks()
        }

        else {

            viewModel.getTasksByDate(
                selectedDate
            )
        }


    val reorderState =

        rememberReorderableLazyListState(

            onMove = { from, to ->

                viewModel.moveTask(

                    from.index,

                    to.index
                )
            }
        )



    Column(

        modifier =
        Modifier
            .fillMaxSize()
            .padding(16.dp)

    ) {
        Row(
            modifier =
            Modifier.fillMaxWidth(),

            horizontalArrangement =
            Arrangement.SpaceEvenly

        ) {
            Button(
                onClick = {
                    viewModel.currentFilter.value =
                        TaskFilter.ALL
                }
            ) {

                Text("All")
            }

            Button(

                onClick = {

                    viewModel.currentFilter.value =
                        TaskFilter.COMPLETED
                }
            ) {
                Text("Completed")
            }
            Button(
                onClick = {
                    viewModel.currentFilter.value =
                        TaskFilter.PENDING
                }
            ) {

                Text("Pending")
            }
        }

        Spacer(
            modifier =
            Modifier.height(20.dp)
        )
        OutlinedTextField(

            value = selectedDate,

            onValueChange = {

                selectedDate = it
            },

            label = {

                Text("Filter By Date")
            },

            placeholder = {

                Text("Example: 18/5/2026")
            },

            modifier =
            Modifier.fillMaxWidth()
        )

        Spacer(
            modifier =
            Modifier.height(20.dp)
        )

        LazyColumn(

            state =
            reorderState.listState,

            modifier =
            Modifier.reorderable(
                reorderState
            ),

            verticalArrangement =
            Arrangement.spacedBy(10.dp)

        ) {

            itemsIndexed(

                items = taskList,

                key = { _, item ->

                    item.id
                }

            ) { _, task ->

                ReorderableItem(

                    reorderableState =
                    reorderState,

                    key = task.id

                ) {

                    TaskItem(

                        task = task,

                        viewModel = viewModel,

                        modifier =
                        Modifier
                            .fillMaxWidth()
                            .detectReorderAfterLongPress(
                                reorderState
                            )
                    )
                }
            }
        }
    }
}

@Composable
fun TaskItem(

    task: ToDo,

    viewModel: ToDoViewModel,

    modifier: Modifier =
        Modifier

) {

    Card(

        modifier = modifier,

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
                    text = task.title
                )

                Spacer(
                    modifier =
                    Modifier.height(4.dp)
                )

                Text(
                    text =
                    "Due: ${task.dueDateTime}"
                )
            }



            Row(

                verticalAlignment =
                Alignment.CenterVertically
            ) {


                Checkbox(

                    checked =
                    task.isCompleted,

                    onCheckedChange = {

                        viewModel.toggleTask(task)
                    }
                )

                IconButton(

                    onClick = {

                        viewModel.deleteTask(task)
                    }
                ) {

                    Icon(

                        imageVector =
                        Icons.Default.Delete,

                        contentDescription =
                        "Delete"
                    )
                }
            }
        }
    }
}
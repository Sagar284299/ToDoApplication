package com.example.todoapp.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.todoapp.viewmodel.ToDoViewModel
import com.example.todoapp.ToDoViewModelFactory
import com.example.todoapp.screens.AddTaskScreen
import com.example.todoapp.screens.AllTasksScreen
import com.example.todoapp.screens.HomeScreen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {

    val navController =
        rememberNavController()

    val context =
        LocalContext.current

    val viewModel: ToDoViewModel =
        viewModel(
            factory = ToDoViewModelFactory(context.applicationContext)
        )
    val drawerState =
        rememberDrawerState(
            DrawerValue.Closed
        )

    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    text = "Menu"
                )
                NavigationDrawerItem(
                    label = {
                        Text("Home")
                    },

                    selected = false,
                    onClick = {
                        navController.navigate("home")  // here compose removes current screen and loads another one
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )
                NavigationDrawerItem(

                    label = {
                        Text("Add Task")
                    },
                    selected = false,
                    onClick = {
                        navController.navigate("addTask")
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )

                NavigationDrawerItem(
                    label = {
                        Text("All Tasks")
                    },
                    selected = false,
                    onClick = {
                        navController.navigate("allTasks")
                        scope.launch {
                            drawerState.close()
                        }
                    }
                )
            }
        }
    ) {

        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text("ToDo App")
                    },
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    drawerState.open()
                                }
                            }
                        ) {
                            Icon(
                                imageVector =
                                Icons.Default.Menu,

                                contentDescription =
                                "Menu"
                            )
                        }
                    }
                )
            }

        ) { innerPadding ->
            NavHost(
                navController =
                navController,
                startDestination = "home",
                modifier =
                Modifier.padding(
                    innerPadding
                )
            ) {
                composable("home") {
                    HomeScreen(viewModel)
                }
                composable("addTask") {
                    AddTaskScreen(
                        navController,
                        viewModel
                    )
                }
                composable("allTasks") {
                    AllTasksScreen(
                        viewModel
                    )
                }
            }
        }
    }
}
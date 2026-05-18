package com.example.todoapp.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.TaskFilter
import com.example.todoapp.ToDo
import com.example.todoapp.ToDoRepository
import com.example.todoapp.api.ToDoResponse
import kotlinx.coroutines.launch

////class ToDoViewModel(context: Application) : AndroidViewModel(context) {
////                                                                           application context
////    private val dao = DatabaseProvider.getDatabase(context).toDoDao()  // this means here viewmodel itself creating dependencies
////
////    var taskList = mutableStateListOf<ToDo>()
////        private set
////    init {
////        loadTasks()
////    }
////
////class ToDoViewModel(
////    context: Application
////) : AndroidViewModel(context) {
////
////    private val dao =
////        DatabaseProvider
////            .getDatabase(context)
////            .toDoDao()
////
//
//class ToDoViewModel(private val repository: ToDoRepository) : ViewModel() {
//
//    var taskList = mutableStateListOf<ToDo>()
//        private set
//    var currentFilter = mutableStateOf(TaskFilter.ALL)
//    init {
//        loadTasks()
//    }
//    private fun loadTasks() {
//        viewModelScope.launch {
//            // val tasks=dao.getAllTasks()
//            val tasks = repository.getAllTasks()
//            Log.d("ROOM_DB", "Tasks Loaded: ${tasks.size}")
//            taskList.clear()
//            taskList.addAll(tasks)
//        }
//    }
//    fun addTask(title: String, dueDateTime: String) {
//        viewModelScope.launch {
//            repository.insertTask(
//                ToDo(
//                    title = title,
//                    dueDateTime = dueDateTime,
//                    position = taskList.size
//                )
//            )
//
//            loadTasks()
//        }
//    }
//    fun deleteTask(task: ToDo) {
//        viewModelScope.launch {
//            repository.deleteTask(task)
//            Log.d("ROOM_DB", "Task Deleted: ${task.title}")
//            loadTasks()
//        }
//    }
//    fun toggleTask(task: ToDo) {
//        viewModelScope.launch {
//            repository.updateTask(
//                task.copy(
//                    isCompleted = !task.isCompleted
//                )
//            )
//            loadTasks()
//        }
//    }
//
//    fun getFilteredTasks(): List<ToDo> {
//        return when(currentFilter.value){
//
//            TaskFilter.ALL -> taskList
//            TaskFilter.COMPLETED -> taskList.filter { it.isCompleted }
//            TaskFilter.PENDING -> taskList.filter { !it.isCompleted }
//        }
//    }
//
//    fun moveTask(fromIndex: Int, toIndex: Int) {
//        viewModelScope.launch {
//            val mutableList = taskList.toMutableList()
//
//            val movedTask = mutableList.removeAt(fromIndex)
//
//            mutableList.add(toIndex, movedTask)
//            val updatedList =
//                mutableList.mapIndexed {
//                        index,
//                        task ->
//                    task.copy(
//                        position = index
//                    )
//                }
//            updatedList.forEach {
//                repository.updateTask(it)
//            }
//            taskList.clear()
//            taskList.addAll(updatedList)
//        }
//    }
//}
//


class ToDoViewModel(
    private val repository: ToDoRepository
) : ViewModel() {

    var taskList = mutableStateListOf<ToDo>()
        private set

    var apiTasks = mutableStateListOf<ToDoResponse>()
        private set

    var currentFilter =
        mutableStateOf(TaskFilter.ALL)

    init {
        loadTasks()
    }

    private fun loadTasks() {
        viewModelScope.launch {
            val tasks = repository.getAllTasks()

            Log.d(
                "ROOM_DB",
                "Tasks Loaded: ${tasks.size}"
            )

            taskList.clear()
            taskList.addAll(tasks)
        }
    }

    fun addTask(
        title: String,
        dueDateTime: String
    ) {
        viewModelScope.launch {
            repository.insertTask(

                ToDo(
                    title = title,
                    dueDateTime = dueDateTime
                )
            )
            loadTasks()
        }
    }

    fun deleteTask(
        task: ToDo
    ) {

        viewModelScope.launch {
            repository.deleteTask(task)
            Log.d(
                "ROOM_DB",
                "Task Deleted: ${task.title}"
            )

            loadTasks()
        }
    }

    fun toggleTask(
        task: ToDo
    ) {

        viewModelScope.launch {
            repository.updateTask(
                task.copy(
                    isCompleted = !task.isCompleted
                )
            )

            loadTasks()
        }
    }
    fun getFilteredTasks():
            List<ToDo> {

        return when (
            currentFilter.value
        ) {

            TaskFilter.ALL -> taskList

            TaskFilter.COMPLETED -> taskList.filter {
                    it.isCompleted
                }

            TaskFilter.PENDING -> taskList.filter {
                    !it.isCompleted
                }
        }
    }

    fun moveTask(
        fromIndex: Int,
        toIndex: Int
    ) {

        val mutableList = taskList.toMutableList()

        val movedItem = mutableList.removeAt(fromIndex)

        mutableList.add(
            toIndex,
            movedItem
        )
        taskList.clear()
        taskList.addAll(mutableList)
    }

    fun getTasksByDate(
        selectedDate: String
    ): List<ToDo> {
        if(selectedDate.isBlank()) {
            return getFilteredTasks()
        }
        return getFilteredTasks().filter {
            it.dueDateTime.contains(
                selectedDate
            )
        }
    }
    fun fetchApiTodos() {
        viewModelScope.launch {
            try {
                val todos = repository.fetchTodosFromApi()
                apiTasks.clear()
                apiTasks.addAll(
                    todos.take(10)
                )
                Log.d(
                    "API_SUCCESS",
                    "Fetched ${todos.size} Todos"
                )
            } catch (e: Exception) {
                Log.d(
                    "API_ERROR", e.message.toString()
                )
            }
        }
    }
}
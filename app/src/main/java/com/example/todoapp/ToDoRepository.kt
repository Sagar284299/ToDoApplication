package com.example.todoapp

import com.example.todoapp.api.RetrofitInstance
import com.example.todoapp.api.ToDoResponse

class ToDoRepository(private val dao: ToDoDao)
{
    suspend fun getAllTasks(): List<ToDo>
    {
        return dao.getAllTasks()
    }
    suspend fun insertTask(task: ToDo) {
        dao.insertTask(task)
    }
    suspend fun deleteTask(task: ToDo) {
        dao.deleteTask(task)
    }
    suspend fun updateTask(task: ToDo) {
        dao.updateTask(task)
    }

    suspend fun fetchTodosFromApi():
            List<ToDoResponse> {

        return RetrofitInstance.api.getTodos()
    }
}
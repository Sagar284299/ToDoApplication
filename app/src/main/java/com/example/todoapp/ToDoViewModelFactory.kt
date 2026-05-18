package com.example.todoapp

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.todoapp.viewmodel.ToDoViewModel

class ToDoViewModelFactory(private val context: Context) : ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        val database = DatabaseProvider.getDatabase(context)

        val dao = database.toDoDao()

        val repository = ToDoRepository(dao)

        return ToDoViewModel(repository) as T // here viewModel will gets the Repo dependency
    }
}
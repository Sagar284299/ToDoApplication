package com.example.todoapp

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface ToDoDao {

    @Insert
    suspend fun insertTask(
        task: ToDo
    )
    @Delete
    suspend fun deleteTask(
        task: ToDo
    )
    @Update
    suspend fun updateTask(
        task: ToDo
    )

    @Query("SELECT * FROM tasks ORDER BY position ASC")
    suspend fun getAllTasks(): List<ToDo>

}
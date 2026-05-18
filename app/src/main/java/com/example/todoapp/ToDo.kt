package com.example.todoapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class ToDo(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val title: String = "",

    val isCompleted: Boolean = false,

    val dueDateTime: String = "",

    val position: Int = 0
)


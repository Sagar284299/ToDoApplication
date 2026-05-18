package com.example.todoapp

import android.content.Context
import androidx.room.Room

object DatabaseProvider {

    private var INSTANCE: ToDoDatabase? = null

    fun getDatabase(context: Context): ToDoDatabase {

        if (INSTANCE == null) {

            INSTANCE = Room.databaseBuilder(
                context.applicationContext,
                ToDoDatabase::class.java,
                "todo_database"
            ).build()
        }
        return INSTANCE!!
    }
}

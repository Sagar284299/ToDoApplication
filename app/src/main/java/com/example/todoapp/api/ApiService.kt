package com.example.todoapp.api

import retrofit2.http.GET

interface ApiService {

    @GET("todos")
    suspend fun getTodos():
            List<ToDoResponse>
}

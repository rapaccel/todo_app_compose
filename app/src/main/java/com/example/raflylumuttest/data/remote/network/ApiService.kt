package com.example.raflylumuttest.data.remote.network

import com.example.raflylumuttest.data.remote.response.ListTodosResponseItem
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("todos")
    suspend fun getTodos(): List<ListTodosResponseItem>

    @GET("todos/{id}")
    suspend fun getTodoById(
        @Path("id") id: Int
    ): ListTodosResponseItem

}
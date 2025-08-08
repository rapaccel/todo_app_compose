package com.example.raflylumuttest.domain.repository

import com.example.raflylumuttest.data.model.UiState
import com.example.raflylumuttest.domain.model.TodoModel
import kotlinx.coroutines.flow.Flow

interface TodoRepository {
    fun getAllTodo(): Flow<UiState<List<TodoModel>>>
    fun getTodoById(todoId: Int): Flow<UiState<TodoModel>>
}
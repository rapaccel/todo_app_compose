package com.example.raflylumuttest.domain.useCase

import com.example.raflylumuttest.domain.repository.TodoRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TodoUseCaseImpl @Inject constructor(private val todoRepository: TodoRepository) : TodoUseCase {

    override fun getAllTodo() = todoRepository.getAllTodo()

    override fun getTodoById(todoId: Int) = todoRepository.getTodoById(todoId)
}
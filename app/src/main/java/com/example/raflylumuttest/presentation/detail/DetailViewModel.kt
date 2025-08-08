package com.example.raflylumuttest.presentation.detail

import androidx.lifecycle.ViewModel
import com.example.raflylumuttest.domain.useCase.TodoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val todoUseCase: TodoUseCase
) : ViewModel() {
    fun getTodoById(todoId: Int) = todoUseCase.getTodoById(todoId)
}
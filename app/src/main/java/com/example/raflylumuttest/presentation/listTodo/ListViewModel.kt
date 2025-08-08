package com.example.raflylumuttest.presentation.listTodo

import androidx.lifecycle.ViewModel
import com.example.raflylumuttest.domain.useCase.TodoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ListViewModel @Inject constructor(private val todoUseCase: TodoUseCase): ViewModel() {
    val todos = todoUseCase.getAllTodo()
}
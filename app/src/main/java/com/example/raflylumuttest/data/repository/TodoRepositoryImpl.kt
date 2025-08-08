package com.example.raflylumuttest.data.repository

import com.example.raflylumuttest.data.model.UiState
import com.example.raflylumuttest.data.remote.RemoteDataSource
import com.example.raflylumuttest.data.remote.network.ApiResponse
import com.example.raflylumuttest.data.remote.response.ListTodosResponseItem
import com.example.raflylumuttest.data.remote.response.toDomainModel
import com.example.raflylumuttest.domain.model.TodoModel
import com.example.raflylumuttest.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TodoRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource,
): TodoRepository {

    override fun getAllTodo(): Flow<UiState<List<TodoModel>>> {
        return remoteDataSource.getAllTodo().map { response ->
            when (response) {
                is ApiResponse.Success -> {
                    val modelData= response.data.map { it.toDomainModel() }
                    UiState.Success(modelData)
                }
                is ApiResponse.Empty -> {
                    UiState.Success(emptyList())
                }
                is ApiResponse.Error -> {
                    UiState.Error(response.errorMessage)
                }
            }
        }
    }

    override fun getTodoById(todoId: Int): Flow<UiState<TodoModel>> {
        return remoteDataSource.getTodoById(todoId).map { response ->
            when (response) {
                is ApiResponse.Success -> {
                    val todoModel = response.data.toDomainModel()
                    UiState.Success(todoModel)
                }
                is ApiResponse.Empty -> {
                    UiState.Error("Todo not found")
                }
                is ApiResponse.Error -> {
                    UiState.Error(response.errorMessage)
                }
            }
        }
    }

}
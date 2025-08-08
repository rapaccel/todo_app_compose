package com.example.raflylumuttest.data.remote

import com.example.raflylumuttest.data.remote.network.ApiResponse
import com.example.raflylumuttest.data.remote.network.ApiService
import com.example.raflylumuttest.data.remote.response.ListTodosResponseItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RemoteDataSource @Inject constructor(private val apiService: ApiService) {


     fun getAllTodo(): Flow<ApiResponse<List<ListTodosResponseItem>>>{
         return flow {
                try {
                    val response = apiService.getTodos()

                    if (response.isNotEmpty()) {
                        emit(ApiResponse.Success(response))
                    } else {
                        emit(ApiResponse.Empty)
                    }
                } catch (e: Exception) {
                    emit(ApiResponse.Error(e.toString()))
                }
         }
     }

    fun getTodoById(todoId: Int): Flow<ApiResponse<ListTodosResponseItem>> {
        return flow {
            try {
                val response = apiService.getTodoById(todoId)
                emit(ApiResponse.Success(response))
            } catch (e: Exception) {
                emit(ApiResponse.Error(e.toString()))
            }
        }
    }

}
package com.example.raflylumuttest.presentation.detail
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.raflylumuttest.data.model.UiState

@Composable
fun detailScreen(
    todoId: Int,
    viewModel: DetailViewModel = hiltViewModel()
) {
    val data = viewModel.getTodoById(todoId).collectAsState(initial = UiState.Loading).value
    when (data) {
        is UiState.Loading -> {
            CircularProgressIndicator(
                modifier = Modifier
                    .fillMaxSize()
                    .wrapContentSize(align = Alignment.Center)
            )
        }

        is UiState.Success -> {

            Box(modifier = Modifier.fillMaxSize().padding(20.dp), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                    Card {
                        Text(
                            text = "Title: ${data.data?.title}",
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                    Card(modifier = Modifier.padding(top = 8.dp)) {
                        Text(
                            text = "Complete: ${data.data?.isCompleted}",
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                    Card(modifier = Modifier.padding(top = 8.dp)) {
                        Text(
                            text = "UserId: ${data.data?.userId}",
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }

        }

        is UiState.Error -> {
            Text(
                text = "Error: ${data.message}",
                modifier = Modifier.wrapContentSize(align = Alignment.Center)
            )

        }
    }
}
package com.example.raflylumuttest.presentation.listTodo

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.raflylumuttest.data.model.UiState
import com.example.raflylumuttest.domain.model.TodoModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    viewModel: ListViewModel = hiltViewModel(),
    navController : NavController
){
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Rafly Test") }
            )
        }
    ) { innerPadding ->
        val uiState = viewModel.todos.collectAsState(initial = UiState.Loading).value
        Box(modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()) {
            when (uiState) {
                is UiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                is UiState.Success -> {
                    ListContent(
                        todo = uiState.data ?: emptyList(),
                        modifier = Modifier,
                        navController = navController
                    )
                }

                is UiState.Error -> {
                    Text(
                        text = uiState.message.toString(),
                        modifier = Modifier.align(Alignment.Center),
                    )
                }
            }
        }
    }
}

@Composable
fun ListContent(
    todo: List<TodoModel>,
    modifier: Modifier= Modifier,
    navController: NavController
) {
    LazyColumn(modifier= modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        items(todo.size) { index ->
            val todo = todo[index]
            val isCompleted = if (todo.isCompleted) "Completed" else "Not Completed"
            Card(modifier = modifier.clickable(
                onClick = {
                    navController.navigate("detail/${todo.id}")
                }
            )) {
                Column {
                    Text(
                        text = todo.title.toString(),
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxSize()
                    )
                    Text(

                        text = isCompleted,
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                            .padding(bottom = 16.dp)
                            .fillMaxSize()
                    )
                }
            }
        }
    }
}
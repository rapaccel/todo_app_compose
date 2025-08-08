package com.example.raflylumuttest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.raflylumuttest.presentation.listTodo.ListScreen
import com.example.raflylumuttest.ui.theme.RaflyLumutTestTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RaflyLumutTestTheme {
                val navController = rememberNavController()
                NavHost(
                    navController= navController,
                    startDestination = "list",
                ){
                    composable("list") {
                        ListScreen(navController = navController)
                    }
                    composable(
                        route = "detail/{todoId}",
                        arguments = listOf(
                            navArgument("todoId") { type = NavType.IntType }
                        )
                    ) { backStackEntry ->
                        val todoId = backStackEntry.arguments?.getInt("todoId") ?: 0
                        com.example.raflylumuttest.presentation.detail.detailScreen(todoId = todoId)
                    }
                }
            }
        }
    }
}

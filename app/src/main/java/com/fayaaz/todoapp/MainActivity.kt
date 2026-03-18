package com.fayaaz.todoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.fayaaz.todoapp.presentation.TodoListScreen
import com.fayaaz.todoapp.ui.theme.TodoAppTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * The single Activity that hosts the entire Compose navigation graph.
 *
 * Annotated with [AndroidEntryPoint] so that Hilt can inject dependencies
 * into this Activity and its child composables via [hiltViewModel].
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TodoAppTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    TodoListScreen()
                }
            }
        }
    }
}

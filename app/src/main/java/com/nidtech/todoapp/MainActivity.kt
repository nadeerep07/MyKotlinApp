package com.nidtech.todoapp


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import com.nidtech.todoapp.ui.theme.TodoAppTheme
import androidx.compose.ui.graphics.Color
import com.nidtech.todoapp.ui.theme.CounterScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       // enableEdgeToEdge()
        setContent {
            TodoAppTheme {
                Column{
                    CounterScreen()
                }
            }
        }
    }
}


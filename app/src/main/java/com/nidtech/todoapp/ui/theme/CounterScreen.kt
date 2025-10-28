package com.nidtech.todoapp.ui.theme

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier


@Composable
fun CounterScreen() {

    var count =0


    Text("$count")

    Button(onClick = {
        count++
    }){
Text("Click")
    }
}


package com.nidtech.todoapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun CustomColumn(modifier: Modifier = Modifier) {
//    Column(
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center,
//        modifier = Modifier.fillMaxSize().background(Color.Yellow)
//    ) {
//        Text(text = "Hello")
//        Text(text = "World")
//
//
//        Button(onClick = { /*TODO*/ }) {
//            Text(text = "Click Me")
//        }
//    }

//
//    Box {
//        Image(
//    painter = painterResource(R.drawable.ic_launcher_foreground), contentDescription = null)
//
//    }

    LazyColumn(modifier = Modifier.fillMaxSize().background(Color.Yellow)){
        items(100){ index ->
            Text(text = "Hello $index", modifier = Modifier.padding(14.dp))
        }
    }

}


@Composable
@Preview(showSystemUi = true )
fun ColumnLayoutPreview(modifier: Modifier = Modifier) {
CustomColumn()

}
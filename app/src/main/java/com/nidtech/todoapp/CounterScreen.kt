package com.nidtech.todoapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun CounterScreen() {


    var count by remember { mutableStateOf(0) }



    Column(
//        modifier = Modifer.align(Alignment.CenterHorizontally)
        verticalArrangement = Arrangement.Center, // center vertically
        horizontalAlignment = Alignment.CenterHorizontally // center horizontally
    ) {


        Text(
            "$count",
            modifier = Modifier.padding(56.dp),
            color = colorResource(id = R.color.purple_700),
            fontSize = 74.sp
        )
        Button(
            onClick = {
                count++

            },
            modifier = Modifier.padding(56.dp),
        ) {
            Text("Click", modifier = Modifier.padding(16.dp), fontSize = 24.sp)
        }

    }


}


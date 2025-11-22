package com.kuzmina

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Text(
                modifier = Modifier.background(color=Color.Gray).padding(30.dp, 16.dp, 25.dp, 32.dp).width(60.dp),

                text = "Hello world",
                fontWeight = FontWeight.Bold,
                color = Color.Red,
                fontSize = 20.sp,
                fontFamily = FontFamily.Cursive)

        }
        println("hello world")
    }


}


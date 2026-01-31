package com.example.momdad

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import com.example.momdad.ui.theme.MomDadTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("SuspiciousIndentation")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MomDadTheme {
                Box(modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFDFF51FB)),
                    contentAlignment = Alignment.Center,

                ){
                    Text(
                        text = "HelloAlignmentAtCenter",
                        color = Color.Blue,
                        fontSize = 24.sp
                    )
                }
            }
        }
    }
}
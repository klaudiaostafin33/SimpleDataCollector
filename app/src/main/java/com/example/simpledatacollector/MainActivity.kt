package com.example.simpledatacollector

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.simpledatacollector.navigation.NavGraph
import com.example.simpledatacollector.ui.theme.SimpleDataCollectorTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SimpleDataCollectorTheme {
                NavGraph()
            }
        }
    }
}
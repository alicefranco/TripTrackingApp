package com.example.triptracking

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.triptracking.presentation.TripTrackingRoot
import com.example.triptracking.ui.theme.TripTrackingTheme

class MainActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TripTrackingTheme {
                TripTrackingRoot()
            }
        }
    }
}
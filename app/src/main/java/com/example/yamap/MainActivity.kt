package com.example.yamap

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.yamap.ui.theme.YamapTheme
import com.yandex.mapkit.MapKitFactory

private var isMapKitInitialized = false

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (!isMapKitInitialized) {
            val apiKey = assets.open("api_key.txt").bufferedReader().readText().trim()
            MapKitFactory.setApiKey(apiKey)
            MapKitFactory.initialize(this)
            isMapKitInitialized = true
        }
        setContent {
            YamapTheme {
                MapScreen()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        MapKitFactory.getInstance().onStart()
    }

    override fun onStop() {
        MapKitFactory.getInstance().onStop()
        super.onStop()
    }
}
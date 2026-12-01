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
            MapKitFactory.setApiKey("6d82316e-7ec1-4a7e-9145-d994f7d3a591")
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
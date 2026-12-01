package com.example.yamap

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.yandex.mapkit.geometry.Point
import com.yandex.mapkit.map.CameraPosition
import com.yandex.mapkit.map.InputListener
import com.yandex.mapkit.map.Map
import com.yandex.mapkit.mapview.MapView

@Composable
fun MapScreen() {
    val context = LocalContext.current
    val searchText = remember { mutableStateOf("") }
    val distanceText = remember { mutableStateOf("Расстояние: 0 м") }
    val points = remember { mutableListOf<Point>() }
    val mapView = remember { mutableStateOf<MapView?>(null) }

    val tapListener = remember {
        object : InputListener {
            override fun onMapTap(map: Map, point: Point) {
                points.add(point)
                distanceText.value = updateMap(mapView.value, points)
            }

            override fun onMapLongTap(map: Map, point: Point) {}
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(12.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = searchText.value,
                onValueChange = { searchText.value = it },
                label = { Text("Введите адрес") },
                modifier = Modifier.weight(1f)
            )
            Button(
                onClick = {
                    val point = findAddress(context, searchText.value)
                    if (point != null) {
                        points.add(point)
                        distanceText.value = updateMap(mapView.value, points)
                        mapView.value?.mapWindow?.map?.move(
                            CameraPosition(point, 14f, 0f, 0f)
                        )
                    }
                },
                modifier = Modifier.padding(start = 8.dp, top = 8.dp)
            ) {
                Text("Найти")
            }
        }

        Text(
            text = distanceText.value,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Button(
            onClick = {
                points.clear()
                distanceText.value = updateMap(mapView.value, points)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Очистить карту")
        }

        AndroidView(
            factory = { ctx ->
                MapView(ctx).apply {
                    mapWindow.map.move(CameraPosition(Point(58.1408, 52.6742), 12f, 0f, 0f))
                    mapWindow.map.addInputListener(tapListener)
                    onStart()
                    mapView.value = this
                }
            },
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 8.dp)
        )
    }
}
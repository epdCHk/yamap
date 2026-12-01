package com.example.yamap

import android.content.Context
import android.graphics.Color
import android.location.Geocoder
import android.location.Location
import com.yandex.mapkit.geometry.Circle
import com.yandex.mapkit.geometry.Point
import com.yandex.mapkit.geometry.Polyline
import com.yandex.mapkit.mapview.MapView

fun findAddress(context: Context, query: String): Point? {
    if (query.isBlank()) return null
    try {
        val addresses = Geocoder(context).getFromLocationName(query, 1)
        if (!addresses.isNullOrEmpty()) {
            return Point(addresses[0].latitude, addresses[0].longitude)
        }
    } catch (e: Exception) {
    }
    return null
}

fun updateMap(mapView: MapView?, points: MutableList<Point>): String {
    if (points.size > 3) {
        points.removeAt(0)
    }

    val mapObjects = mapView?.mapWindow?.map?.mapObjects ?: return "Расстояние: 0 м"
    mapObjects.clear()

    for (p in points) {
        mapObjects.addCircle(Circle(p, 5f)).apply {
            fillColor = Color.RED
            strokeColor = Color.WHITE
            strokeWidth = 2f
        }
    }

    if (points.size == 3) {
        val p1 = points[0]
        val p2 = points[1]
        val p3 = points[2]

        mapObjects.addPolyline(Polyline(listOf(p1, p2)))
        mapObjects.addPolyline(Polyline(listOf(p2, p3)))
        mapObjects.addPolyline(Polyline(listOf(p1, p3)))

        val results = FloatArray(1)
        Location.distanceBetween(p1.latitude, p1.longitude, p2.latitude, p2.longitude, results)
        val d1 = results[0].toInt()
        Location.distanceBetween(p2.latitude, p2.longitude, p3.latitude, p3.longitude, results)
        val d2 = results[0].toInt()
        Location.distanceBetween(p1.latitude, p1.longitude, p3.latitude, p3.longitude, results)
        val d3 = results[0].toInt()

        val total = d1 + d2 + d3
        return "Расстояние: $total м ($d1 + $d2 + $d3)"
    }

    return "Расстояние: 0 м"
}
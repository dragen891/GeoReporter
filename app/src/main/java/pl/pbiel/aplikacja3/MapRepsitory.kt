package pl.pbiel.aplikacja3

import androidx.compose.runtime.mutableStateListOf

object MapRepository {

    private var counter = 0

    val points = mutableStateListOf<MapPoint>()

    fun addPoint(lat: Double, lon: Double) {
        counter++
        points.add(
            MapPoint(
                id = counter,
                latitude = lat,
                longitude = lon
            )
        )
    }

    fun removePoint(point: MapPoint) {
        points.remove(point)
    }
}
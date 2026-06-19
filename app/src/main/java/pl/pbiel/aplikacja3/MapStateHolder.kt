package pl.pbiel.aplikacja3

import androidx.compose.runtime.mutableStateOf
import org.osmdroid.util.GeoPoint

data class MapState(
    val zoom: Double = 16.0,
    val center: GeoPoint = GeoPoint(50.0617, 19.9373) // Kraków
)

class MapStateHolder {
    var mapState = mutableStateOf(MapState())
        private set

    fun updateZoom(zoom: Double) {
        mapState.value = mapState.value.copy(zoom = zoom)
    }

    fun updateCenter(geoPoint: GeoPoint) {
        mapState.value = mapState.value.copy(center = geoPoint)
    }

    fun updateMapState(zoom: Double, center: GeoPoint) {
        mapState.value = MapState(zoom = zoom, center = center)
    }
}
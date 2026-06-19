package pl.pbiel.aplikacja3.pages

import android.annotation.SuppressLint
import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import pl.pbiel.aplikacja3.MapRepository
import pl.pbiel.aplikacja3.MapStateHolder
import android.view.MotionEvent
import android.app.AlertDialog
import android.os.SystemClock


@SuppressLint("ClickableViewAccessibility")
@Composable

fun MapViewOSM(
    modifier: Modifier = Modifier,
    mapStateHolder: MapStateHolder,
    onMapReady: (MapView) -> Unit
) {

    var lastClickTime = 0L

    AndroidView(
        modifier = modifier,
        factory = { context ->
            MapView(context).apply {
                setTileSource(TileSourceFactory.MAPNIK)
                setMultiTouchControls(true)
                controller.setZoom(mapStateHolder.mapState.value.zoom)
                controller.setCenter(mapStateHolder.mapState.value.center)


                setOnTouchListener { _, event ->

                    if (event.action == MotionEvent.ACTION_UP) {

                        val currentTime = SystemClock.elapsedRealtime()

                        if (currentTime - lastClickTime < 300) {

                            val geoPoint = projection.fromPixels(
                                event.x.toInt(),
                                event.y.toInt()
                            ) as GeoPoint

                            MapRepository.addPoint(
                                geoPoint.latitude,
                                geoPoint.longitude
                            )

                            updateMarkers(this, context)
                        }

                        lastClickTime = currentTime
                    }

                    false
                }

                onMapReady(this)
            }
        }
    )
}

fun updateMarkers(mapView: MapView, context: Context) {

    mapView.overlays.clear()

    MapRepository.points.forEachIndexed { index, point ->

        val marker = Marker(mapView)

        marker.position = GeoPoint(point.latitude, point.longitude)

        marker.setAnchor(
            Marker.ANCHOR_CENTER,
            Marker.ANCHOR_BOTTOM
        )

        marker.title = "Punkt ${index + 1}"

        marker.snippet = "Szerokość: ${point.latitude}\nDługość: ${point.longitude}"

        marker.setOnMarkerClickListener { clickedMarker, mapView ->

            AlertDialog.Builder(context)
                .setTitle(clickedMarker.title)
                .setMessage(clickedMarker.snippet)
                .setPositiveButton("OK", null)

                .setNegativeButton("Usuń") { _, _ ->

                    mapView.overlays.remove(clickedMarker)

                    mapView.invalidate()
                }
                .show()

            true
        }

        mapView.overlays.add(marker)
    }

    mapView.invalidate()
}


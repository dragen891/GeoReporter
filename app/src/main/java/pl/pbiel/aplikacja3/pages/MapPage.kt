package pl.pbiel.aplikacja3.pages

import android.Manifest
import android.content.pm.PackageManager
import androidx.compose.foundation.layout.*
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberPermissionState
import com.google.android.gms.location.LocationServices
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import com.google.accompanist.permissions.isGranted
import pl.pbiel.aplikacja3.MapRepository
import pl.pbiel.aplikacja3.MapStateHolder


@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun MapPage(
    modifier: Modifier = Modifier,
    mapStateHolder: MapStateHolder
) {
    val mapViewState = remember { mutableStateOf<MapView?>(null) }
    val context = LocalContext.current
    val fusedLocationClient = remember {
        LocationServices.getFusedLocationProviderClient(context)
    }
    val locationPermissionState =
        rememberPermissionState(Manifest.permission.ACCESS_FINE_LOCATION)

    Box(
        modifier = modifier.fillMaxSize()
    ) {

        MapViewOSM(
            modifier = Modifier.fillMaxSize(),
            mapStateHolder = mapStateHolder
        ) { mapView ->
            mapViewState.value = mapView
            updateMarkers(mapView, context)
        }

        Column(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FloatingActionButton(
                onClick = {
                    mapViewState.value?.controller?.zoomIn()
                },
                modifier = Modifier.size(48.dp),
                containerColor = Color.White
            ) {
                Text("+")
            }

            FloatingActionButton(
                onClick = {
                    mapViewState.value?.controller?.zoomOut()
                },
                modifier = Modifier.size(48.dp),
                containerColor = Color.White
            ) {
                Text("-")
            }
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FloatingActionButton(
                onClick = onClick@{
                    if (locationPermissionState.status.isGranted) {

                        if (
                            ActivityCompat.checkSelfPermission(
                                context,
                                Manifest.permission.ACCESS_FINE_LOCATION
                            ) != PackageManager.PERMISSION_GRANTED
                        ) return@onClick

                        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                            location?.let {
                                val geoPoint = GeoPoint(it.latitude, it.longitude)

                                mapViewState.value?.let { mapView ->

                                    MapRepository.addPoint(
                                        lat = it.latitude,
                                        lon = it.longitude
                                    )

                                    mapView.controller.animateTo(geoPoint)

                                    val marker = Marker(mapView)
                                    marker.position = geoPoint
                                    marker.setAnchor(
                                        Marker.ANCHOR_CENTER,
                                        Marker.ANCHOR_BOTTOM
                                    )

                                    val pointId = MapRepository.points.size
                                    marker.title = """
                                        Punkt $pointId
                                        Lat: ${"%.6f".format(it.latitude)}
                                        Lon: ${"%.6f".format(it.longitude)}
                                    """.trimIndent()

                                    mapView.overlays.add(marker)
                                    mapView.invalidate()
                                }
                            }
                        }

                    } else {
                        locationPermissionState.launchPermissionRequest()
                    }
                },
                modifier = Modifier
                    .width(140.dp)
                    .height(56.dp),
                containerColor = Color.Red,
                contentColor = Color.White
            ) {
                Text(
                    text = "Dodaj pinezkę",
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
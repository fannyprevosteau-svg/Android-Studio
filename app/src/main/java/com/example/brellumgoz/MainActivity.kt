package com.example.brellumgoz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.CameraPosition
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val startLocation = LatLng(48.8566, 2.3522) // Paris
            val cameraPositionState = rememberCameraPositionState {
                position = CameraPosition.fromLatLngZoom(startLocation, 10f)
            }

            GoogleMap(
                cameraPositionState = cameraPositionState
            ) {
                // ✅ Ajout d’un marqueur avec MarkerState
                Marker(
                    state = MarkerState(position = startLocation),
                    title = "Paris",
                    snippet = "Capitale de la France"
                )
            }
        }
    }
}

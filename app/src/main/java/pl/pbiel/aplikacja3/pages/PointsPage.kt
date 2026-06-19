package pl.pbiel.aplikacja3.pages

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pl.pbiel.aplikacja3.MapRepository
import pl.pbiel.aplikacja3.NoteRepository

@Composable
fun PointsPage(modifier: Modifier = Modifier) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Zapisane punkty:",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            items(MapRepository.points) { point ->

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(text = "ID: ${point.id}")
                        Text(text = "Lat: ${point.latitude}")
                        Text(text = "Lon: ${point.longitude}")
                    }

                    Button(
                        onClick = {
                            MapRepository.removePoint(point)
                        }
                    ) {
                        Text("Usuń")
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Notatki z formularza:",
                    fontSize = 20.sp
                )

                Spacer(modifier = Modifier.height(12.dp))
            }

            items(NoteRepository.notes) { note ->

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Text(
                        text = note,
                        modifier = Modifier.weight(1f)
                    )

                    Button(
                        onClick = {
                            NoteRepository.removeNote(note)
                        }
                    ) {
                        Text("Usuń")
                    }
                }
            }
        }
    }
}
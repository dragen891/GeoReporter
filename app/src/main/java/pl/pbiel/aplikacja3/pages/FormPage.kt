package pl.pbiel.aplikacja3.pages

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import pl.pbiel.aplikacja3.NoteRepository

@Composable
fun FormPage(modifier: Modifier = Modifier) {

    val context = LocalContext.current

    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Formularz terenowy",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nazwa miejsca") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Opis") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {

                NoteRepository.addNote(
                    "Nazwa: $name\nOpis: $description"
                )

                Toast.makeText(
                    context,
                    "Dane zapisane",
                    Toast.LENGTH_SHORT
                ).show()

                name = ""
                description = ""
            }
        ) {
            Text("Zapisz")
        }
    }
}
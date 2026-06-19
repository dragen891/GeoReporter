package pl.pbiel.aplikacja3.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun InfoPage(modifier: Modifier = Modifier) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF577BC1))
            .verticalScroll(rememberScrollState())
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "GeoReporter",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Text(
                    text = "Opis aplikacji",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text =
                        "Aplikacja GeoReporter służy do terenowego " +
                                "zbierania danych przestrzennych oraz tworzenia " +
                                "notatek powiązanych z lokalizacją GPS."
                )

                Text(
                    text = "Funkcje aplikacji",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text =
                        "- dodawanie punktów na mapie\n" +
                                "- wyświetlanie współrzędnych GPS\n" +
                                "- usuwanie punktów\n" +
                                "- tworzenie notatek terenowych\n" +
                                "- przegląd zapisanych danych"
                )

                Text(
                    text = "Instrukcja",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text =
                        "1. Przejdź do zakładki Map\n" +
                                "2. Kliknij dwukrotnie mapę aby dodać punkt\n" +
                                "3. Kliknij marker aby wyświetlić informacje\n" +
                                "4. Użyj formularza do dodania notatek"
                )

            }
        }
    }
}
package pl.pbiel.aplikacja3

import android.os.Bundle
import android.content.Context.MODE_PRIVATE
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import org.osmdroid.config.Configuration as OsmdroidConfig
import pl.pbiel.aplikacja3.MainScreen
import pl.pbiel.myapplication.ui.theme.MyApplicationTheme
import org.osmdroid.config.Configuration as  OsmroidConfig

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // init osmdroid
        val ctx = applicationContext
        val prefs = ctx.getSharedPreferences("osmdroid", android.content.Context.MODE_PRIVATE)

        OsmroidConfig.getInstance().load(ctx, prefs)
        OsmroidConfig.getInstance().userAgentValue = ctx.packageName
        setContent {
            MyApplicationTheme {
                MainScreen()
            }
        }
    }
}

//data class MapPoint(
//    val id: Int,
//    val latitude: Double,
//    val longitude: Double
//)
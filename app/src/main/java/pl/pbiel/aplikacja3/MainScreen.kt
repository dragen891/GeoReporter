package pl.pbiel.aplikacja3

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import pl.pbiel.aplikacja3.pages.FormPage
import pl.pbiel.aplikacja3.pages.HomePage
import pl.pbiel.aplikacja3.pages.InfoPage
import pl.pbiel.aplikacja3.pages.MapPage
import pl.pbiel.aplikacja3.pages.PointsPage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(modifier: Modifier = Modifier) {

    val navItemList = listOf(
        NavItem("Home", Icons.Default.Home),
        NavItem("Map", Icons.Default.Place),
        NavItem("Points", Icons.Default.List),
        NavItem("Form", Icons.Default.Edit),
        NavItem("Info", Icons.Default.Info)
    )

    var selectedIndex by remember { mutableIntStateOf(1) }
    val mapStateHolder = remember { MapStateHolder() }

    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar() {
                navItemList.forEachIndexed { index, navItem ->
                    NavigationBarItem(
                        selected = selectedIndex == index,
                        onClick = { selectedIndex = index },
                        icon = { Icon(imageVector = navItem.icon, contentDescription = "Icon") },
                        label = { Text(text = navItem.label) }
                    )
                }
            }
        },
//        topBar = {
//            TopAppBar(
//                title = { Text("Moja Aplikacja") },
//                actions = {
//                    IconButton(onClick = { expanded = true }) {
//                        Icon(Icons.Default.MoreVert, "Menu")
//                    }
//                    DropdownMenu(
//                        expanded = expanded,
//                        onDismissRequest = { expanded = false }
//                    ) {
//                        DropdownMenuItem(
//                            text = { Text("Home", fontSize = 18.sp) },
//                            onClick = { selectedIndex = 0; expanded = false }
//                        )
//                        DropdownMenuItem(
//                            text = { Text("Map", fontSize = 18.sp) },
//                            onClick = { selectedIndex = 1; expanded = false}
//                        )
//                        DropdownMenuItem(
//                            text = { Text("Info", fontSize = 18.sp) },
//                            onClick = { selectedIndex = 2; expanded = false }
//                        )
//                    }
//                }
//            )
//        }
    ) { innerPadding ->
        ContentScreen(
            modifier = Modifier
                .padding(innerPadding),
            selectedIndex,
            mapStateHolder)
    }
}


@Composable
fun ContentScreen(
    modifier: Modifier = Modifier,
    selectedIndex: Int,
    mapStateHolder: MapStateHolder
) {

    when(selectedIndex) {

        0 -> HomePage(modifier = modifier)

        1 -> MapPage(
            modifier = modifier,
            mapStateHolder = mapStateHolder
        )

        2 -> PointsPage(modifier = modifier)

        3 -> FormPage(modifier = modifier)

        4 -> InfoPage(modifier = modifier)
    }
}
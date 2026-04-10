package com.example.bottomnavfab

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppNavigation()
        }
    }
}

@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val currentRoute = currentRoute(navController)

    val context = LocalContext.current
    var expanded by remember { mutableStateOf(false) }

    Scaffold(

        bottomBar = {
            if (currentRoute != "ubication") {
                BottomBar(navController)
            }
        },

        floatingActionButton = {

            Column {

                if (expanded) {

                    FloatingActionButton(
                        onClick = {
                            val intent = Intent(Settings.ACTION_LOCALE_SETTINGS)
                            context.startActivity(intent)
                            expanded = false
                        },
                        modifier = Modifier.padding(bottom = 8.dp)
                    ) {
                        Icon(Icons.Default.Language, contentDescription = "Idioma")
                    }

                    FloatingActionButton(
                        onClick = {

                            val intent = Intent(Intent.ACTION_SEND)
                            intent.type = "text/plain"
                            intent.putExtra(Intent.EXTRA_TEXT, "Hola desde mi app")

                            context.startActivity(intent)
                            expanded = false
                        },
                        modifier = Modifier.padding(bottom = 8.dp)
                    ) {
                        Icon(Icons.Default.Share, contentDescription = "Compartir")
                    }
                }

                FloatingActionButton(
                    onClick = { expanded = !expanded }
                ) {
                    Icon(Icons.Default.Add, contentDescription = "FAB")
                }

            }

        }

    ) { padding ->

        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(padding)
        ) {

            composable("home") {
                Screen("Home", Color.Red)
            }

            composable("search") {
                Screen("Search", Color.Green)
            }

            composable("profile") {
                Screen("Profile", Color.Blue)
            }

            composable("settings") {
                Screen("Settings", Color.Yellow)
            }

            composable("ubication") {
                Screen("Ubication", Color.Gray)
            }

        }

    }

}

@Composable
fun BottomBar(navController: NavHostController) {

    NavigationBar {

        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, null) },
            label = { Text("Home") },
            selected = false,
            onClick = { navController.navigate("home") }
        )

        NavigationBarItem(
            icon = { Icon(Icons.Default.Search, null) },
            label = { Text("Search") },
            selected = false,
            onClick = { navController.navigate("search") }
        )

        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, null) },
            label = { Text("Profile") },
            selected = false,
            onClick = { navController.navigate("profile") }
        )

        NavigationBarItem(
            icon = { Icon(Icons.Default.Settings, null) },
            label = { Text("Settings") },
            selected = false,
            onClick = { navController.navigate("settings") }
        )

        NavigationBarItem(
            icon = { Icon(Icons.Default.LocationOn, null) },
            label = { Text("Ubication") },
            selected = false,
            onClick = { navController.navigate("ubication") }
        )

    }

}

@Composable
fun currentRoute(navController: NavHostController): String? {

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    return navBackStackEntry?.destination?.route

}

@Composable
fun Screen(title: String, color: Color) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(color),

        verticalArrangement = Arrangement.Center

    ) {

        Text(
            text = title,
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.headlineMedium
        )

        Image(
            painter = painterResource(android.R.drawable.ic_menu_gallery),
            contentDescription = null,
            modifier = Modifier
                .size(100.dp)
                .padding(16.dp)
        )

    }

}
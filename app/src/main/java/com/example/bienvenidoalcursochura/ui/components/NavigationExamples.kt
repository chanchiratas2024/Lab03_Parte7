package com.example.exploracioncomponentes.ui.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun BottomNavigationExample() {
    var selectedItem by remember { mutableStateOf(0) }
    val items = listOf("Home", "Profile", "Settings")
    Scaffold(
        bottomBar = {
            NavigationBar {
                items.forEachIndexed { index, label ->
                    NavigationBarItem(
                        selected = selectedItem == index,
                        onClick = { selectedItem = index },
                        label = { Text(label) },
                        icon = { Icon(Icons.Filled.Home, contentDescription = label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Text(
            text = "Seleccionado: ${items[selectedItem]}",
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBottomNav() {
    BottomNavigationExample()
}

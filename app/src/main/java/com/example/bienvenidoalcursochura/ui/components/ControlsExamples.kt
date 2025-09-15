package com.example.exploracioncomponentes.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource

@Composable
fun AlertDialogExample() {
    var openDialog by remember { mutableStateOf(true) }
    if (openDialog) {
        AlertDialog(
            onDismissRequest = { openDialog = false },
            title = { Text("Alerta") },
            text = { Text("¿Deseas continuar?") },
            confirmButton = {
                TextButton(onClick = { openDialog = false }) { Text("OK") }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAlertDialog() {
    AlertDialogExample()
}

@Composable
fun CardExample() {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("Card Title", style = MaterialTheme.typography.titleLarge)
            Text("Este es un ejemplo de Card")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCard() {
    CardExample()
}

@Composable
fun CheckboxExample() {
    var checked by remember { mutableStateOf(false) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = checked, onCheckedChange = { checked = it })
        Text(if (checked) "Seleccionado" else "No seleccionado")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCheckbox() {
    CheckboxExample()
}

@Composable
fun FloatingActionButtonExample() {
    FloatingActionButton(onClick = { }) {
        Icon(Icons.Filled.Home, contentDescription = "FAB")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFab() {
    FloatingActionButtonExample()
}

@Composable
fun ProgressBarExample() {
    CircularProgressIndicator()
}

@Preview(showBackground = true)
@Composable
fun PreviewProgressBar() {
    ProgressBarExample()
}

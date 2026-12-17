package com.example.myapplication

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import kotlin.random.Random

@Composable
fun HomePage(debtList: List<DebtModel>, onAddPress: () -> Unit) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = {

            }) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        }
    ) {innerPadding ->
        LazyColumn(modifier = Modifier.padding(innerPadding)) {
            items(debtList) {
                DebtCard(it)
            }
        }
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewHomePage() {
    HomePage(
        debtList = List(50) { index ->
            DebtModel(
                fullName = "Aqilbek ${index}",
                owesMe = true,
                amount = 100000.0 + 100000.0 * Random.nextDouble(),
                date = "12.12.2026",
                id = 1,
                note = ""
            )
        },
        onAddPress = {}
    )
}
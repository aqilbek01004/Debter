package com.example.myapplication

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun DebtCard(debt: DebtModel) {
    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically, modifier = Modifier
                .fillMaxWidth()
                .padding(
                    vertical = 8.dp, horizontal = 12.dp
                )
        ) {
            Icon(Icons.Default.AccountCircle, contentDescription = null)
            Spacer(modifier = Modifier.width(10.dp))
            Column() {
                Text(debt.fullName)
                Text("${debt.amount} som", fontWeight = FontWeight.Bold)
            }
        }
        HorizontalDivider()
    }

}

@Preview(showBackground = true)
@Composable
fun PreviewDebtCard() {
    DebtCard(
        debt = DebtModel(
            fullName = "Karamatdin",
            owesMe = true,
            amount = 100000.0,
            date = "12.12.2026",
            id = 0,
            note = ""
        )
    )
}
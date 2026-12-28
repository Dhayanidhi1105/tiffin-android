
package com.dhaya.tiffin.presentation.kitchendetails

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dhaya.tiffin.data.model.Kitchen

@Composable
fun KitchenDetailsScreen(
    kitchen: Kitchen,
    onBackClick: () -> Unit,
    onSubscribeClick: () -> Unit,
    isPaid: Boolean = false,
    modifier: Modifier = Modifier
) {
    val days = listOf(
        "Monday",
        "Tuesday",
        "Wednesday",
        "Thursday",
        "Friday",
        "Saturday",
        "Sunday"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        TextButton(onClick = onBackClick) {
            Text("← Back to kitchens")
        }

        Text(
            text = kitchen.name,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = kitchen.cuisine,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("₹${kitchen.price} / meal")
                    Text("★ ${kitchen.rating}")
                }

                Text(
                    text = if (kitchen.isVegetarian) {
                        "Vegetarian"
                    } else {
                        "Non-vegetarian"
                    },
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        Text(
            text = "Weekly Menu",
            style = MaterialTheme.typography.titleLarge
        )

        kitchen.weeklyMenu.forEachIndexed { index, meal ->
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = days.getOrElse(index) {
                            "Day ${index + 1}"
                        },
                        style = MaterialTheme.typography.labelLarge
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = meal,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }

        Button(
            onClick = onSubscribeClick,
            enabled = !isPaid,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (isPaid) {
                    "Subscription Active ✓"
                } else {
                    "Subscribe"
                }
            )
        }
    }
}

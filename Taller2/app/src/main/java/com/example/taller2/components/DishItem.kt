package com.example.taller2.components

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.taller2.model.Dish

@Composable
fun DishItem(dish: Dish) {

    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {

        Column(modifier = Modifier.padding(12.dp)) {

            AsyncImage(
                model = dish.imageUrl,
                contentDescription = dish.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = dish.name, style = MaterialTheme.typography.titleMedium)

            Text(text = dish.description)

            Spacer(modifier = Modifier.height(8.dp))

            Button(onClick = {
                Toast.makeText(
                    context,
                    "${dish.name} agregado al carrito",
                    Toast.LENGTH_SHORT
                ).show()
            }) {
                Text("Agregar al carrito")
            }
        }
    }
}
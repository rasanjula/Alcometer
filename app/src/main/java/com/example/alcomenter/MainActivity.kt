package com.example.alcomenter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AlcometerScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlcometerScreen() {

    var weightText by remember { mutableStateOf("") }

    var bottles by remember { mutableIntStateOf(0) }
    var hours by remember { mutableIntStateOf(0) }

    var isMale by remember { mutableStateOf(true) }

    var result by remember { mutableStateOf(0.0) }

    fun calculate() {
        val weight = weightText.toDoubleOrNull() ?: 0.0
        val liters = bottles * 0.33
        val grams = liters * 8 * 4.5
        val burning = weight / 10.0
        val gramsLeft = grams - (burning * hours)

        val genderFactor = if (isMale) 0.7 else 0.6
        val bac = if (weight > 0) gramsLeft / (weight * genderFactor) else 0.0

        result = if (bac > 0) bac else 0.0
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Alcometer", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = weightText,
            onValueChange = { weightText = it },
            label = { Text("Weight (kg)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Text(text = "Bottles: $bottles")
        Slider(
            value = bottles.toFloat(),
            onValueChange = { bottles = it.toInt() },
            valueRange = 0f..10f,
            steps = 9,
            modifier = Modifier.fillMaxWidth()
        )

        Text(text = "Hours: $hours")
        Slider(
            value = hours.toFloat(),
            onValueChange = { hours = it.toInt() },
            valueRange = 0f..10f,
            steps = 9,
            modifier = Modifier.fillMaxWidth()
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = isMale,
                onClick = { isMale = true }
            )
            Text("Male")

            Spacer(modifier = Modifier.width(16.dp))

            RadioButton(
                selected = !isMale,
                onClick = { isMale = false }
            )
            Text("Female")
        }

        Button(
            onClick = { calculate() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate")
        }

        Text(
            text = "Result: ${"%.2f".format(result)}",
            style = MaterialTheme.typography.titleLarge
        )
    }
}

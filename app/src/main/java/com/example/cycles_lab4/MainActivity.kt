package com.example.cycles_lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cycles_lab4.ui.theme.Cycles_lab4Theme
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Cycles_lab4Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoopsScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun LoopsScreen(modifier: Modifier = Modifier) {
    var nText by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Лабораторная: циклы (вариант 3)",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(Modifier.height(8.dp))
        Text(text = "S = 1/sin1 + 1/(sin1+sin2) + ... + 1/(sin1+...+sin n)")
        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = nText,
            onValueChange = {
                nText = it
                error = null
            },
            label = { Text("n (натуральное число)") },
            isError = error != null,
            supportingText = {error?.let { Text(it) } },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )
        Spacer(Modifier.height(16.dp))

        Button(onClick = {
            val message = validateN(nText)
            error = message
            result = if (message == null) {
                "S = %.8f".format(calculateSum(nText.trim().toInt()))
            } else {
                ""
            }

        }) {
            Text("Вычислить")
        }
        Spacer(Modifier.height(16.dp))

        Text(text = result, style = MaterialTheme.typography.titleLarge)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoopsScreenPreview() {
    Cycles_lab4Theme {
        LoopsScreen()
    }
}
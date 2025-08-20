package com.example.convertermoeda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.border
import androidx.compose.foundation.background
import java.text.DecimalFormat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ConverterScreen()
        }
    }
}

@Composable
fun ConverterScreen() {
    var inputValue by remember { mutableStateOf("") }
    var resultValue by remember { mutableStateOf("") }
    var isDollarToReal by remember { mutableStateOf(true) }

    fun convertCurrency() {
        val rate = 5.5
        val value = inputValue.toDoubleOrNull()

        if (value != null) {
            val result = if (isDollarToReal) {
                value * rate
            } else {
                value / rate
            }

            val decimalFormat = DecimalFormat("#.##")
            resultValue = decimalFormat.format(result)
        } else {
            resultValue = "Entrada inválida"
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(Color(0xFF121212)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp))
                .background(Color(0xFF121212))
        ) {
            BasicTextField(
                value = inputValue,
                onValueChange = { inputValue = it },
                textStyle = MaterialTheme.typography.bodyLarge.copy(color = Color.White),
                modifier = Modifier.padding(16.dp),
                decorationBox = { innerTextField ->
                    if (inputValue.isEmpty()) {
                        Text(text = "Digite o valor", style = MaterialTheme.typography.bodyLarge, color = Color.Gray)
                    }
                    innerTextField()
                }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Dólar para Real", color = Color.White)
            RadioButton(
                selected = isDollarToReal,
                onClick = { isDollarToReal = true }
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text("Real para Dólar", color = Color.White)
            RadioButton(
                selected = !isDollarToReal,
                onClick = { isDollarToReal = false }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { convertCurrency() },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6200EE))
        ) {
            Text("Converter", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Resultado: $resultValue",
            style = MaterialTheme.typography.bodyLarge,
            color = Color.White
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ConverterPreview() {
    MaterialTheme(colorScheme = darkColorScheme()) {
        ConverterScreen()
    }
}

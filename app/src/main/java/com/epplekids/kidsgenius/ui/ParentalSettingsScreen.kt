package com.epplekids.kidsgenius.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.epplekids.kidsgenius.LocalParentalControlManager

@Composable
fun ParentalSettingsScreen(onBack: () -> Unit) {
    val parentalControlManager = LocalParentalControlManager.current
    var pin by remember { mutableStateOf("") }
    var isAuthenticated by remember { mutableStateOf(false) }
    var timeLimit by remember { mutableStateOf("30") }

    if (!isAuthenticated) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Enter Parental PIN", style = MaterialTheme.typography.headlineMedium)
            OutlinedTextField(
                value = pin,
                onValueChange = { pin = it },
                label = { Text("PIN") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.padding(vertical = 16.dp)
            )
            Button(onClick = {
                // Simple check, in real app use secure PIN
                if (pin == "1234") {
                    isAuthenticated = true
                }
            }) {
                Text("Enter")
            }
            Button(onClick = onBack) {
                Text("Back")
            }
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            Text("Parental Settings", style = MaterialTheme.typography.headlineMedium)
            OutlinedTextField(
                value = timeLimit,
                onValueChange = { timeLimit = it },
                label = { Text("Daily Time Limit (minutes)") },
                modifier = Modifier.padding(vertical = 16.dp)
            )
            Button(onClick = {
                // Save settings
            }) {
                Text("Save")
            }
            Button(onClick = onBack) {
                Text("Back")
            }
        }
    }
}
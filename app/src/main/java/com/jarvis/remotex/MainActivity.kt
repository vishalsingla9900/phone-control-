package com.jarvis.remotex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    RemoteSupportHome()
                }
            }
        }
    }
}

@Composable
private fun RemoteSupportHome() {
    var pairingCode by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("JARVIS REMOTE X", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))
        Text("Consent-based Android remote support")
        Spacer(Modifier.height(24.dp))
        Text(
            "Pair only with someone who agrees to the session. " +
                "Screen sharing, camera sharing, microphone access and remote assistance " +
                "will each require their own visible approval. The device owner can stop a session."
        )
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(
            value = pairingCode,
            onValueChange = { pairingCode = it.filter(Char::isDigit).take(6) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("6-digit pairing code") },
            singleLine = true
        )
        Spacer(Modifier.height(12.dp))
        Button(
            onClick = { /* Pairing backend is intentionally not wired yet. */ },
            enabled = pairingCode.length == 6,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Continue")
        }
        Spacer(Modifier.height(12.dp))
        Text(
            "Setup screen only — no connection or device access is active yet.",
            style = MaterialTheme.typography.bodySmall
        )
    }
}

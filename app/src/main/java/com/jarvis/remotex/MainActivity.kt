package com.jarvis.remotex

import android.app.Activity
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    private val screenCaptureLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK && result.data != null) {
                val serviceIntent = Intent(this, ScreenSessionService::class.java).apply {
                    putExtra(ScreenSessionService.EXTRA_RESULT_CODE, result.resultCode)
                    putExtra(ScreenSessionService.EXTRA_RESULT_DATA, result.data)
                }
                androidx.core.content.ContextCompat.startForegroundService(this, serviceIntent)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize()) {
                    Column(
                        Modifier.fillMaxSize().padding(24.dp),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text("JARVIS REMOTE X", style = MaterialTheme.typography.headlineMedium)
                        Spacer(Modifier.height(8.dp))
                        Text("Consent-based Android remote support")
                        Spacer(Modifier.height(20.dp))
                        Text(
                            "Screen sharing can start only after you press the button and approve " +
                                "Android's own screen-capture prompt. An ongoing notification stays visible."
                        )
                        Spacer(Modifier.height(20.dp))
                        Button(
                            onClick = {
                                val manager = getSystemService(MediaProjectionManager::class.java)
                                screenCaptureLauncher.launch(manager.createScreenCaptureIntent())
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("Approve screen session") }
                        Spacer(Modifier.height(8.dp))
                        OutlinedButton(
                            onClick = {
                                startService(Intent(this@MainActivity, ScreenSessionService::class.java).apply {
                                    action = ScreenSessionService.ACTION_STOP
                                })
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("Stop screen session") }
                        Spacer(Modifier.height(16.dp))
                        Text(
                            "This milestone manages the visible Android permission and foreground-session " +
                                "lifecycle only. It does not transmit screen content to another phone. " +
                                "Pairing, encrypted transport and a live viewer are not implemented.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}


package com.example.week7_nomor2

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.week7_nomor2.ui.routing.AppNavAlternate

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            setContent {
                AppRoot()
            }
        } catch (t: Throwable) {
            Log.e("MainActivity", "Startup composition failed", t)
            // fallback UI if synchronous composition throws
            setContent {
                FallbackErrorScreen()
            }
        }
    }
}

@Composable
private fun AppRoot() {
    MaterialTheme {
        Surface(color = Color(0xFF121212), modifier = Modifier.fillMaxSize()) {
            AppNavAlternate()
        }
    }
}

@Composable
private fun FallbackErrorScreen() {
    MaterialTheme {
        Surface(color = Color(0xFF121212), modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "Startup error — check Logcat", color = Color(0xFFe0c07a))
            }
        }
    }
}

package com.gramavasathi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.gramavasathi.navigation.GramaVasathiNavGraph
import com.gramavasathi.ui.theme.GramaVasathiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GramaVasathiTheme {
                GramaVasathiNavGraph()
            }
        }
    }
}

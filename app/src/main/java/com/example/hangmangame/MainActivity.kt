package com.example.hangmangame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.hangmangame.ui.theme.HangManGameTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.hangmangame.ui.game.GameScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HangManGameTheme {
                val gameViewModel : HangViewModel = viewModel()
                GameScreen(viewModel = gameViewModel)
            }
        }
    }
}

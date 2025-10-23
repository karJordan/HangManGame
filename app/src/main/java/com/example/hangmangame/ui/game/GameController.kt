package com.example.hangmangame.ui.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


    @Composable
    fun GameKeyboard(
        alphabet: List<Char>,
        guessed: Set<Char>,
        gameOver: Boolean,
        onLetterClick: (Char) -> Unit
    ) {
        alphabet.chunked(7).forEach { row ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.padding(vertical = 4.dp)
            ) {
                row.forEach { letter ->
                    val alreadyGuessed = guessed.contains(letter)
                    Button(
                        onClick = { onLetterClick(letter) },
                        enabled = !alreadyGuessed && !gameOver,
                        shape = CircleShape,
                        modifier = Modifier.size(40.dp),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                            Text(letter.toString(), style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            }
        }
    }

    @Composable
    fun GameControls(// displays end game and keyboard
        alphabet: List<Char>,
        guessed: Set<Char>,
        gameOver: Boolean,
        message: String,
        onLetterClick: (Char) -> Unit,
        onRestart: () -> Unit,
    ) {
        if (gameOver) {
            Text(message)
            Spacer(Modifier.height(8.dp))
            Button(onClick = onRestart) { Text("Restart") }
            Spacer(Modifier.height(16.dp))
        }
        GameKeyboard(alphabet, guessed, gameOver, onLetterClick)

    }


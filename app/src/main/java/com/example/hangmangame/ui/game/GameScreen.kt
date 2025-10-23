package com.example.hangmangame.ui.game

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.hangmangame.HangViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(viewModel: HangViewModel) {
    val message = if (viewModel.livesLeft > 0) {
        "You Win!"
    } else {
        "Game Over!\n Word was: ${viewModel.getCurrentWord()}"
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Hangman Game") }
            )
        }
    ) { innerPadding ->
        GameScreen(
            livesLeft = viewModel.livesLeft,
            displayWord = viewModel.displayWord,
            guessed = viewModel.guessedLetters,
            onLetterClick = { letter -> viewModel.guessLetter(letter) },
            gameOver = viewModel.gameOver,
            message = message,
            onRestart = { viewModel.startNewGame() },
            modifier = Modifier
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
                .fillMaxSize()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewGame() {
    val lives = 3
    val display = " T E S T"
    val guess = setOf('A', 'B')
    val game = false
    val message = "!Game Over word was Android!"

    GameScreen(
        livesLeft = lives, displayWord = display, guessed = guess, onLetterClick = {},
        gameOver = game, message = message, onRestart = {}
    )
}

@Composable
fun GameScreen(
    livesLeft: Int,
    displayWord: String,
    guessed: Set<Char>,
    onLetterClick: (Char) -> Unit,
    gameOver: Boolean,
    message: String,
    onRestart: () -> Unit,
    modifier: Modifier = Modifier
) {
    val alphabet = ('A'..'Z').toList()
    val configuration = LocalConfiguration.current
    val isPortrait =
        configuration.orientation == Configuration.ORIENTATION_PORTRAIT

    if (isPortrait) {
        // --- portrait layout ---
        Column(
            modifier = modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Lives left: $livesLeft")
            LifeIconsRow(livesLeft)
            Spacer(Modifier.height(16.dp))
            HangmanPlatform(livesLeft = livesLeft, gameOver = gameOver)
            Spacer(Modifier.height(16.dp))
            Text(displayWord, style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(24.dp))
            GameControls(
                alphabet = alphabet,
                guessed = guessed,
                gameOver = gameOver,
                message = message,
                onLetterClick = onLetterClick,
                onRestart = onRestart
            )
        }
    } else {
        Row(
            modifier = modifier
                .padding(16.dp)
                .fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            // Left side: lives + gallows
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f)
            ) {
                Text("Lives left: $livesLeft")
                LifeIconsRow(livesLeft)
                Spacer(Modifier.height(8.dp))
                HangmanPlatform(livesLeft = livesLeft, gameOver = gameOver)
            }

            // Right side: display word above keyboard
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                Text(displayWord, style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(16.dp))

                if (gameOver) {
                    Text(message)
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = onRestart) { Text("Restart") }
                    Spacer(Modifier.height(16.dp))
                }

                // Keyboard below display word
                GameKeyboard(
                    alphabet = alphabet,
                    guessed = guessed,
                    gameOver = gameOver,
                    onLetterClick = onLetterClick
                )
            }
        }
    }
}



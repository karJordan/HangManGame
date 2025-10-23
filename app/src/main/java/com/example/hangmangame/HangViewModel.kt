package com.example.hangmangame

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class HangViewModel : ViewModel() {

    // list that holds words used for the game
    private val words = listOf(
        "ANDROID", "KOTLIN", "COMPOSE", "MOBILE"
    )

    // the current word for the game
    private var currentWord = ""

    // Shows parts of current word that were found
    var displayWord by mutableStateOf("")
        private set

    // holds all the characters that the user guessed
    var guessedLetters by mutableStateOf(setOf<Char>())
        private set

    // keeps track of lives remaining before game is over
    var livesLeft by mutableStateOf(6)
        private set

    // keeps track of whether the game has ended
    var gameOver by mutableStateOf(false)
        private set

    // initializes the game
    init {
        startNewGame()//method to start the new game
    }


    // used by the initializer to start a new gaem
    // sets current word chosen from words
    // makes the set of guessed letter empty
    // updates remaining lives to 6
    // makes gameOver false so game is running
    // calls updateDisplayedWord() which uses currentWord
    fun startNewGame() {
        currentWord = words.random().uppercase()
        guessedLetters = emptySet()
        livesLeft = 6
        gameOver = false
        updateDisplayedWord()
    }

    fun guessLetter(letter: Char) {
        if (gameOver || guessedLetters.contains(letter)) return

        guessedLetters = guessedLetters + letter

        if (currentWord.contains(letter)) {
            updateDisplayedWord()
            if (!displayWord.contains('_')) gameOver = true
        } else {
            livesLeft--
            if (livesLeft <= 0) gameOver = true
        }
    }

    private fun updateDisplayedWord() {
        displayWord = currentWord.map {
            if (guessedLetters.contains(it)) it else '_'
        }.joinToString(" ")
    }

    fun getCurrentWord(): String = currentWord

}
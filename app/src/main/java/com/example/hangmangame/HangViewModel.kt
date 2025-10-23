package com.example.hangmangame

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class HangViewModel : ViewModel() {

    private val categories = listOf(
        "MOVIES", "COUNTRIES", "CITIES", "BOOKS"
    )

    // list that holds words used for the game
    private val movies = listOf(
        "FORREST GUMP", "THE GODFATHER", "STAR WARS", "AVATAR", "PULP FICTION", "TITANIC"
    )
    private val countries = listOf(
        "UNITED KINGDOM", "NEW ZEALAND", "CHINA", "RUSSIA", "FRANCE", "SPAIN", "EGYPT"
    )
    private val cities = listOf(
        "NEW YORK", "LONDON", "AUCKLAND", "PARIS", "AMSTERDAM", "BERLIN", "BARCELONA", "MIAMI"
    )

    private val books = listOf(
        "THE HOBBIT", "HARRY POTTER", "THE BIBLE", "THE GREAT GATSBY", "FRANKENSTEIN"
    )

    // the current word for the game
    private var currentWord = ""

    private var gameCategory = ""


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


    // used by the initializer to start a new game
    // sets current word chosen from words
    // makes the set of guessed letter empty
    // updates remaining lives to 6
    // makes gameOver false so game is running
    // calls updateDisplayedWord() which uses currentWord
    fun startNewGame() {
        gameCategory = categories.random()

        currentWord = when (gameCategory) {
            "MOVIES" -> movies.random().uppercase()
            "COUNTRIES" -> countries.random().uppercase()
            "CITIES" -> cities.random().uppercase()
            "BOOKS" -> books.random().uppercase()
            else -> movies.random().uppercase()  // fallback
        }
        //currentWord = movies.random().uppercase()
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

    fun getHelp(){
        if (gameOver || livesLeft <= 2) return  // do nothing if not allowed

        // Find remaining letters not guessed yet
        val remainingLetters = currentWord
            .filter { it.isLetter() && !guessedLetters.contains(it) }
            .toSet()

        if (remainingLetters.isEmpty()) return  // all letters already revealed

        // Pick one at random
        val randomLetter = remainingLetters.random()

        // Reveal that letter
        guessedLetters = guessedLetters + randomLetter
        updateDisplayedWord()

        // Knock off one life
        livesLeft--

        if (livesLeft <= 0) gameOver = true
    }

    private fun updateDisplayedWord() {
        displayWord = currentWord.map {
            if (!it.isLetter() || guessedLetters.contains(it)) it else '_'
        }.joinToString(" ")
    }

    fun getCurrentWord(): String = currentWord

    fun getCategory(): String = gameCategory

}
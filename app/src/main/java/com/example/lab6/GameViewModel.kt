package com.example.lab6

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
class GameViewModel : ViewModel() {


    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState
    private lateinit var currentWord: String
    private val usedWords = mutableSetOf<String>()

    var userGuess by mutableStateOf("")
        private set

    private fun pickRandomWordAndShuffle(): String {
        val allWords = listOf(
            "android", "kotlin", "compose", "viewmodel", "studio"
        )

        currentWord = allWords.random()

        if (usedWords.contains(currentWord)) {
            return pickRandomWordAndShuffle()
        } else {
            usedWords.add(currentWord)
            return currentWord.toList().shuffled().joinToString("")
        }
    }

    init {
        resetGame()
    }

    fun resetGame() {
        usedWords.clear()
        _uiState.value = GameUiState(
            currentScrambledWord = pickRandomWordAndShuffle()
        )
    }
    fun updateUserGuess(guess: String) {
        userGuess = guess
    }
    fun checkUserGuess() {
        if (userGuess.equals(currentWord, ignoreCase = true)) {
            val updatedScore = _uiState.value.score + 10

            _uiState.value = _uiState.value.copy(
                score = updatedScore,
                currentScrambledWord = pickRandomWordAndShuffle(),
                currentWordCount = _uiState.value.currentWordCount + 1,
                isGuessedWordWrong = false
            )
        } else {
            _uiState.value = _uiState.value.copy(
                isGuessedWordWrong = true
            )
        }

        userGuess = ""
    }
    fun skipWord() {
        _uiState.value = _uiState.value.copy(
            currentScrambledWord = pickRandomWordAndShuffle(),
            currentWordCount = _uiState.value.currentWordCount + 1
        )

        userGuess = ""
    }
}
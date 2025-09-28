package com.example.tictac_2app

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

// Clase principal del juego, hereda de AppCompatActivity
class GameActivity : AppCompatActivity() {

    // Declaración de los botones del tablero
    lateinit var b1: Button
    lateinit var b2: Button
    lateinit var b3: Button
    lateinit var b4: Button
    lateinit var b5: Button
    lateinit var b6: Button
    lateinit var b7: Button
    lateinit var b8: Button
    lateinit var b9: Button

    // TextViews para mostrar nombres y puntajes
    lateinit var tvPlayer1: TextView
    lateinit var tvPlayer2: TextView
    lateinit var tvScorePlayer1: TextView
    lateinit var tvScorePlayer2: TextView

    // Variables de estado del juego
    var currentPlayer: Int = 1 // 1 = jugador X, 2 = jugador O
    var scorePlayer1: Int = 0
    var scorePlayer2: Int = 0
    var gameFinished: Boolean = false
    var turnCount = 0 // Cuenta los turnos para detectar empate

    // Método que se ejecuta al iniciar la actividad
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Ajuste visual moderno
        setContentView(R.layout.activity_game) // Carga el diseño XML
        initUT() // Inicializa los elementos visuales
        updateTurnColors() // Aplica colores según el turno actual
    }

    // Inicializa todos los botones y TextViews conectándolos con el XML
    private fun initUT() {
        b1 = findViewById(R.id.b1)
        b2 = findViewById(R.id.b2)
        b3 = findViewById(R.id.b3)
        b4 = findViewById(R.id.b4)
        b5 = findViewById(R.id.b5)
        b6 = findViewById(R.id.b6)
        b7 = findViewById(R.id.b7)
        b8 = findViewById(R.id.b8)
        b9 = findViewById(R.id.b9)

        tvPlayer1 = findViewById(R.id.tvPlayer1)
        tvPlayer2 = findViewById(R.id.tvPlayer2)
        tvScorePlayer1 = findViewById(R.id.tvScorePlayer1)
        tvScorePlayer2 = findViewById(R.id.tvScorePlayer2)

        // Obtiene los nombres enviados desde otra pantalla (por intent)
        tvPlayer1.text = intent?.extras?.getString("player1").toString()
        tvPlayer2.text = intent?.extras?.getString("player2").toString()
    }

    // Función que se ejecuta al presionar un botón del tablero
    fun play(btn: View) {
        val myBtn: Button = btn as Button

        // Solo permite jugar si el juego no ha terminado y el botón está vacío
        if (!gameFinished && myBtn.text.toString().isEmpty()) {
            if (currentPlayer == 1) {
                myBtn.text = "X"
                turnCount++
                validateWinner()
                currentPlayer = 2
            } else {
                myBtn.text = "O"
                turnCount++
                validateWinner()
                currentPlayer = 1
            }
            updateTurnColors() // Cambia colores según el nuevo turno
        }
    }

    // Verifica si hay un ganador o empate
    fun validateWinner() {
        val winningCombinations = arrayOf(
            arrayOf(b1, b2, b3),
            arrayOf(b4, b5, b6),
            arrayOf(b7, b8, b9),
            arrayOf(b1, b4, b7),
            arrayOf(b2, b5, b8),
            arrayOf(b3, b6, b9),
            arrayOf(b1, b5, b9),
            arrayOf(b3, b5, b7)
        )

        // Recorre cada combinación ganadora
        for (combination in winningCombinations) {
            val firstButton = combination[0]
            val secondButton = combination[1]
            val thirdButton = combination[2]

            // Verifica si los tres botones tienen el mismo símbolo
            if (firstButton.text.isNotEmpty() &&
                firstButton.text == secondButton.text &&
                secondButton.text == thirdButton.text) {

                // Determina quién ganó
                val winnerName = if (firstButton.text == "X") tvPlayer1.text else tvPlayer2.text

                // Actualiza el puntaje
                if (firstButton.text == "X") {
                    scorePlayer1++
                    tvScorePlayer1.text = "$scorePlayer1"
                } else {
                    scorePlayer2++
                    tvScorePlayer2.text = "$scorePlayer2"
                }

                // Muestra mensaje de victoria
                Toast.makeText(applicationContext, "$winnerName ¡Ganaste!", Toast.LENGTH_LONG).show()
                gameFinished = true
                return // Sale de la función
            }
        }

        // Si se jugaron los 9 turnos sin ganador, es empate
        if (turnCount == 9) {
            Toast.makeText(applicationContext, "¡Es un empate!", Toast.LENGTH_LONG).show()
            gameFinished = true
        }
    }

    // Reinicia el tablero para una nueva partida
    fun resetGame(view: View) {
        val buttons = arrayOf(b1, b2, b3, b4, b5, b6, b7, b8, b9)
        for (btn in buttons) {
            btn.text = "" // Limpia cada botón
        }
        currentPlayer = 1
        gameFinished = false
        turnCount = 0
        updateTurnColors() // Aplica colores iniciales
    }

    // Cambia el color de los nombres según el turno actual
    fun updateTurnColors() {
        val activeColor = getColor(R.color.black) // Color para jugador activo
        val inactiveColor = getColor(R.color.gray) // Color para jugador que espera

        if (currentPlayer == 1) {
            tvPlayer1.setTextColor(activeColor)
            tvPlayer2.setTextColor(inactiveColor)
        } else {
            tvPlayer1.setTextColor(inactiveColor)
            tvPlayer2.setTextColor(activeColor)
        }
    }
}
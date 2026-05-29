package com.example.egzamintestowy

import android.os.Bundle
import android.os.CountDownTimer
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var questions: MutableList<Question>
    private var currentQuestionIndex = 0
    private var score = 0
    private val examTimeInMillis = 60000L // 60 sekund
    private lateinit var timer: CountDownTimer

    private lateinit var tvQuestion: TextView
    private lateinit var tvTimer: TextView
    private lateinit var radioGroup: RadioGroup
    private lateinit var btnNext: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvQuestion = findViewById(R.id.tvQuestion)
        tvTimer = findViewById(R.id.tvTimer)
        radioGroup = findViewById(R.id.radioGroup)
        btnNext = findViewById(R.id.btnNext)

        loadQuestions()
        questions.shuffle()

        startTimer()
        showQuestion()

        btnNext.setOnClickListener {
            checkAnswer()
            currentQuestionIndex++

            if (currentQuestionIndex < questions.size) {
                showQuestion()
            } else {
                finishExam()
            }
        }
    }

    private fun loadQuestions() {
        questions = mutableListOf(
            Question(
                "Stolicą Polski jest:",
                listOf("Kraków", "Warszawa", "Gdańsk", "Poznań"),
                1
            ),
            Question(
                "2 + 2 = ?",
                listOf("3", "4", "5", "6"),
                1
            ),
            Question(
                "Kolor nieba to:",
                listOf("Zielony", "Czerwony", "Niebieski", "Czarny"),
                2
            ),
            Question(
                "Który język używany jest w Android Studio?",
                listOf("Swift", "Kotlin", "PHP", "Ruby"),
                1
            )
        )
    }

    private fun showQuestion() {
        radioGroup.clearCheck()
        val question = questions[currentQuestionIndex]

        tvQuestion.text = question.questionText

        for (i in 0 until radioGroup.childCount) {
            val rb = radioGroup.getChildAt(i) as RadioButton
            rb.text = question.answers[i]
        }
    }

    private fun checkAnswer() {
        val selectedId = radioGroup.checkedRadioButtonId
        if (selectedId != -1) {
            val selectedIndex = radioGroup.indexOfChild(findViewById(selectedId))
            if (selectedIndex == questions[currentQuestionIndex].correctAnswerIndex) {
                score++
            }
        }
    }

    private fun startTimer() {
        timer = object : CountDownTimer(examTimeInMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val seconds = millisUntilFinished / 1000
                tvTimer.text = "Czas: $seconds s"
            }

            override fun onFinish() {
                finishExam()
            }
        }.start()
    }

    private fun finishExam() {
        timer.cancel()
        btnNext.isEnabled = false
        radioGroup.isEnabled = false

        Toast.makeText(
            this,
            "Egzamin zakończony! Wynik: $score / ${questions.size}",
            Toast.LENGTH_LONG
        ).show()
    }
}
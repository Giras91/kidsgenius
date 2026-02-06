package com.epplekids.kidsgenius.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.epplekids.kidsgenius.data.Lesson

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctAnswer: Int
)

@Composable
fun QuizScreen(lesson: Lesson, onBack: () -> Unit, onQuizCompleted: (Int, Int) -> Unit = { _, _ -> }) {
    val questions = when (lesson.subjectId) {
        "math" -> listOf(
            QuizQuestion("What is 1 + 1?", listOf("1", "2", "3", "4"), 1),
            QuizQuestion("What is 2 + 2?", listOf("3", "4", "5", "6"), 1)
        )
        "bahasa_melayu" -> listOf(
            QuizQuestion("Apakah huruf pertama?", listOf("A", "B", "C", "D"), 0),
            QuizQuestion("Apakah warna langit?", listOf("Merah", "Biru", "Hijau", "Kuning"), 1)
        )
        else -> listOf(
            QuizQuestion("Sample question?", listOf("A", "B", "C", "D"), 0)
        )
    }

    var currentQuestionIndex by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var selectedAnswer by remember { mutableStateOf<Int?>(null) }
    var quizCompleted by remember { mutableStateOf(false) }

    if (quizCompleted) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Quiz Completed!", style = MaterialTheme.typography.headlineMedium)
            Text("Score: $score / ${questions.size}", style = MaterialTheme.typography.titleLarge)
            Button(onClick = {
                onQuizCompleted(score, questions.size)
                onBack()
            }) {
                Text("Back to Lesson")
            }
        }
    } else {
        val question = questions[currentQuestionIndex]

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = question.question,
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            question.options.forEachIndexed { index, option ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable {
                            selectedAnswer = index
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = if (selectedAnswer == index) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
                    )
                ) {
                    Text(
                        text = option,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
            Button(
                onClick = {
                    if (selectedAnswer == question.correctAnswer) {
                        score++
                    }
                    if (currentQuestionIndex < questions.size - 1) {
                        currentQuestionIndex++
                        selectedAnswer = null
                    } else {
                        quizCompleted = true
                    }
                },
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(top = 16.dp),
                enabled = selectedAnswer != null
            ) {
                Text(if (currentQuestionIndex < questions.size - 1) "Next" else "Finish")
            }
        }
    }
}
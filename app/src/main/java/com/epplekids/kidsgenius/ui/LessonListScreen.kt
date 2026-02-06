package com.epplekids.kidsgenius.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.epplekids.kidsgenius.data.Subject
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.epplekids.kidsgenius.LocalAppRepository
import com.epplekids.kidsgenius.viewmodels.LessonViewModel
import com.epplekids.kidsgenius.viewmodels.LessonViewModelFactory

@Composable
fun LessonListScreen(subject: Subject, onBack: () -> Unit) {
    val repository = LocalAppRepository.current
    val viewModel: LessonViewModel = viewModel(factory = LessonViewModelFactory(repository, subject))
    val lessons by viewModel.lessons.collectAsState()

    var selectedLesson by remember { mutableStateOf<Lesson?>(null) }

    if (selectedLesson != null) {
        LessonDetailScreen(lesson = selectedLesson!!, onBack = { selectedLesson = null })
    } else {
        Column(modifier = Modifier.fillMaxSize()) {
            Button(
                onClick = onBack,
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Back to Subjects")
            }
            Text(
                text = subject.name,
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(lessons) { lesson ->
                    LessonCard(lesson = lesson, onClick = { selectedLesson = lesson })
                }
            }
        }
    }
}

@Composable
fun LessonCard(lesson: Lesson, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = lesson.title,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Level ${lesson.level}",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
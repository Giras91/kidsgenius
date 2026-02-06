package com.epplekids.kidsgenius.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.epplekids.kidsgenius.LocalAppRepository
import com.epplekids.kidsgenius.data.Subject
import com.epplekids.kidsgenius.viewmodels.SubjectViewModel
import com.epplekids.kidsgenius.viewmodels.SubjectViewModelFactory

@Composable
fun SubjectSelectionScreen() {
    val repository = LocalAppRepository.current
    val viewModel: SubjectViewModel = viewModel(factory = SubjectViewModelFactory(repository))
    val subjects by viewModel.subjects.collectAsState()

    var selectedSubject by remember { mutableStateOf<Subject?>(null) }
    var showSettings by remember { mutableStateOf(false) }

    if (showSettings) {
        ParentalSettingsScreen(onBack = { showSettings = false })
    } else if (selectedSubject != null) {
        LessonListScreen(subject = selectedSubject!!, onBack = { selectedSubject = null })
    } else {
        Column(modifier = Modifier.fillMaxSize()) {
            Button(
                onClick = { showSettings = true },
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Parental Settings")
            }
            LazyVerticalGrid(
                columns = GridCells.Fixed(3), // 3 columns for tablet
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(subjects) { subject ->
                    SubjectCard(subject = subject, onClick = { selectedSubject = subject })
                }
            }
        }
    }
}

@Composable
fun SubjectCard(subject: Subject, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .size(200.dp)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.padding(16.dp)
            ) {
                // Placeholder for icon
                Text(
                    text = "📚", // emoji as placeholder
                    style = MaterialTheme.typography.displayMedium
                )
                Text(
                    text = subject.name,
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
package com.epplekids.kidsgenius.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.epplekids.kidsgenius.LocalAppRepository
import com.epplekids.kidsgenius.data.Lesson
import com.epplekids.kidsgenius.data.SyncManager
import com.epplekids.kidsgenius.viewmodels.ProgressViewModel
import com.epplekids.kidsgenius.viewmodels.ProgressViewModelFactory

@Composable
fun LessonDetailScreen(lesson: Lesson, onBack: () -> Unit) {
    val repository = LocalAppRepository.current
    val progressViewModel: ProgressViewModel = viewModel(factory = ProgressViewModelFactory(repository, SyncManager()))
    var showQuiz by remember { mutableStateOf(false) }

    if (showQuiz) {
        QuizScreen(lesson = lesson, onBack = { showQuiz = false }, onQuizCompleted = { score, total ->
            progressViewModel.saveProgress(lesson.id, score, score == total)
        })
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = lesson.title,
                style = MaterialTheme.typography.headlineMedium
            )
            if (lesson.mediaUrl != null) {
                VideoPlayer(mediaUrl = lesson.mediaUrl)
            }
            Text(
                text = lesson.content,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(vertical = 16.dp)
            )
            Button(onClick = { showQuiz = true }) {
                Text("Take Quiz")
            }
            Button(onClick = onBack) {
                Text("Back")
            }
        }
    }
}

@Composable
fun VideoPlayer(mediaUrl: String) {
    val context = LocalContext.current
    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            setMediaItem(MediaItem.fromUri(mediaUrl))
            prepare()
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            exoPlayer.release()
        }
    }

    AndroidView(
        factory = { ctx ->
            PlayerView(ctx).apply {
                player = exoPlayer
            }
        },
        modifier = Modifier
            .fillMaxSize()
            .height(200.dp)
    )
}
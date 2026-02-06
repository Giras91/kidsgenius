package com.epplekids.kidsgenius

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.epplekids.kidsgenius.ui.SubjectSelectionScreen
import com.epplekids.kidsgenius.ui.TimeLimitScreen
import kotlinx.coroutines.delay
import androidx.compose.runtime.LaunchedEffect

@Composable
fun AppContent() {
    val parentalControlManager = LocalParentalControlManager.current
    var showTimeLimit by remember { mutableStateOf(parentalControlManager.isTimeLimitExceeded()) }
    var startTime by remember { mutableStateOf(System.currentTimeMillis()) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(60000) // every minute
            val currentTime = System.currentTimeMillis()
            parentalControlManager.addUsageTime(currentTime - startTime)
            startTime = currentTime
            if (parentalControlManager.isTimeLimitExceeded()) {
                showTimeLimit = true
            }
        }
    }

    if (showTimeLimit) {
        TimeLimitScreen(onRetry = { showTimeLimit = parentalControlManager.isTimeLimitExceeded() })
    } else {
        SubjectSelectionScreen()
    }
}
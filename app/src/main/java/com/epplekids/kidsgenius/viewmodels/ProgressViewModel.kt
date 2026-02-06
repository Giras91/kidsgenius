package com.epplekids.kidsgenius.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.epplekids.kidsgenius.data.AppRepository
import com.epplekids.kidsgenius.data.SyncManager
import com.epplekids.kidsgenius.data.UserProgress
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProgressViewModel(
    private val repository: AppRepository,
    private val syncManager: SyncManager
) : ViewModel() {

    private val _progress = MutableStateFlow<List<UserProgress>>(emptyList())
    val progress: StateFlow<List<UserProgress>> = _progress

    private val userId = "default_user" // For simplicity

    init {
        loadProgress()
    }

    private fun loadProgress() {
        viewModelScope.launch {
            repository.getUserProgress(userId).collect { progressList ->
                _progress.value = progressList
            }
        }
    }

    fun saveProgress(lessonId: String, score: Int, completed: Boolean) {
        viewModelScope.launch {
            val progress = UserProgress(
                id = "$userId-$lessonId",
                userId = userId,
                lessonId = lessonId,
                score = score,
                completed = completed,
                timestamp = System.currentTimeMillis()
            )
            repository.insertProgress(progress)
            syncManager.syncProgress(listOf(progress))
        }
    }
}
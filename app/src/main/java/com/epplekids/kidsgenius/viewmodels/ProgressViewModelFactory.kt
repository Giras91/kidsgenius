package com.epplekids.kidsgenius.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.epplekids.kidsgenius.data.AppRepository
import com.epplekids.kidsgenius.data.SyncManager

class ProgressViewModelFactory(private val repository: AppRepository, private val syncManager: SyncManager) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProgressViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProgressViewModel(repository, syncManager) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
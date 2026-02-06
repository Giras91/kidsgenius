package com.epplekids.kidsgenius.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.epplekids.kidsgenius.data.AppRepository
import com.epplekids.kidsgenius.data.Subject

class LessonViewModelFactory(private val repository: AppRepository, private val subject: Subject) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LessonViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LessonViewModel(repository, subject) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
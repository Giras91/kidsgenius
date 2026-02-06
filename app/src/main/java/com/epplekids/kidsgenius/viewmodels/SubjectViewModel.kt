package com.epplekids.kidsgenius.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.epplekids.kidsgenius.data.AppRepository
import com.epplekids.kidsgenius.data.Subject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SubjectViewModel(private val repository: AppRepository) : ViewModel() {

    private val _subjects = MutableStateFlow<List<Subject>>(emptyList())
    val subjects: StateFlow<List<Subject>> = _subjects

    init {
        loadSubjects()
    }

    private fun loadSubjects() {
        viewModelScope.launch {
            repository.getAllSubjects().collect { subjectList ->
                if (subjectList.isEmpty()) {
                    // Insert sample data
                    val sampleSubjects = listOf(
                        Subject("bahasa_melayu", "Bahasa Melayu", "Pelajari bahasa kebangsaan", "ic_bahasa"),
                        Subject("english", "English", "Learn the international language", "ic_english"),
                        Subject("math", "Mathematics", "Fun with numbers", "ic_math"),
                        Subject("science", "Science", "Explore the world", "ic_science"),
                        Subject("history", "History", "Our past stories", "ic_history"),
                        Subject("moral", "Moral Education", "Good values", "ic_moral"),
                        Subject("chinese", "Chinese", "Learn Chinese characters", "ic_chinese")
                    )
                    repository.insertSubjects(sampleSubjects)
                } else {
                    _subjects.value = subjectList
                }
            }
        }
    }
}
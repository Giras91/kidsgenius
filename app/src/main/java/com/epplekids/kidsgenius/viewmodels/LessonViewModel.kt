package com.epplekids.kidsgenius.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.epplekids.kidsgenius.data.AppRepository
import com.epplekids.kidsgenius.data.Lesson
import com.epplekids.kidsgenius.data.Subject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LessonViewModel(private val repository: AppRepository, private val subject: Subject) : ViewModel() {

    private val _lessons = MutableStateFlow<List<Lesson>>(emptyList())
    val lessons: StateFlow<List<Lesson>> = _lessons

    init {
        loadLessons()
    }

    private fun loadLessons() {
        viewModelScope.launch {
            repository.getLessonsBySubjectAndLevel(subject.id, 1).collect { lessonList ->
                if (lessonList.isEmpty()) {
                    // Insert sample lessons for level 1
                    val sampleLessons = when (subject.id) {
                        "math" -> listOf(
                            Lesson("math1", "math", "Counting Numbers 1-10", "Learn to count from 1 to 10 with fun examples.", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4", 1),
                            Lesson("math2", "math", "Addition Basics", "Adding small numbers like 1+1=2.", null, 1)
                        )
                        "bahasa_melayu" -> listOf(
                            Lesson("bm1", "bahasa_melayu", "Huruf A hingga Z", "Pelajari huruf-huruf dalam Bahasa Melayu.", null, 1),
                            Lesson("bm2", "bahasa_melayu", "Kata Nama", "Pelajari kata nama seperti meja, kerusi.", null, 1)
                        )
                        "english" -> listOf(
                            Lesson("eng1", "english", "Alphabet A-Z", "Learn the English alphabet.", null, 1),
                            Lesson("eng2", "english", "Simple Words", "Words like cat, dog, house.", null, 1)
                        )
                        "science" -> listOf(
                            Lesson("sci1", "science", "Plants and Animals", "Learn about plants and animals around us.", null, 1)
                        )
                        "history" -> listOf(
                            Lesson("his1", "history", "Malaysian Heroes", "Stories of Malaysian heroes.", null, 1)
                        )
                        "moral" -> listOf(
                            Lesson("mor1", "moral", "Being Kind", "Learn to be kind to others.", null, 1)
                        )
                        "chinese" -> listOf(
                            Lesson("chi1", "chinese", "Basic Characters", "Learn simple Chinese characters.", null, 1)
                        )
                        else -> listOf(
                            Lesson("gen1", subject.id, "Sample Lesson", "This is a sample lesson.", null, 1)
                        )
                    }
                    repository.insertLessons(sampleLessons)
                } else {
                    _lessons.value = lessonList
                }
            }
        }
    }
}
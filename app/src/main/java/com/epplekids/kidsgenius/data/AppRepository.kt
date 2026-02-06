package com.epplekids.kidsgenius.data

import kotlinx.coroutines.flow.Flow

class AppRepository(private val database: AppDatabase) {

    // Subjects
    fun getAllSubjects(): Flow<List<Subject>> = database.subjectDao().getAllSubjects()

    suspend fun insertSubjects(subjects: List<Subject>) = database.subjectDao().insertSubjects(subjects)

    // Lessons
    fun getLessonsBySubjectAndLevel(subjectId: String, level: Int): Flow<List<Lesson>> =
        database.lessonDao().getLessonsBySubjectAndLevel(subjectId, level)

    suspend fun insertLessons(lessons: List<Lesson>) = database.lessonDao().insertLessons(lessons)

    // Progress
    fun getUserProgress(userId: String): Flow<List<UserProgress>> = database.progressDao().getUserProgress(userId)

    suspend fun insertProgress(progress: UserProgress) = database.progressDao().insertProgress(progress)

    suspend fun updateProgress(progress: UserProgress) = database.progressDao().updateProgress(progress)
}
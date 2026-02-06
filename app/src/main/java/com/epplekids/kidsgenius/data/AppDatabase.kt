package com.epplekids.kidsgenius.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Subject::class, Lesson::class, UserProgress::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun subjectDao(): SubjectDao
    abstract fun lessonDao(): LessonDao
    abstract fun progressDao(): ProgressDao
}
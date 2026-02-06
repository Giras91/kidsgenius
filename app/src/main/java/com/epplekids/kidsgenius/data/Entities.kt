package com.epplekids.kidsgenius.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "subjects")
data class Subject(
    @PrimaryKey val id: String,
    val name: String, // e.g., "Bahasa Melayu", "English"
    val description: String,
    val iconRes: String? // resource name for icon
)

@Entity(tableName = "lessons")
data class Lesson(
    @PrimaryKey val id: String,
    val subjectId: String,
    val title: String,
    val content: String, // text or json for content
    val mediaUrl: String?, // for videos/images
    val level: Int // 1-3 for primary 1-3
)

@Entity(tableName = "user_progress")
data class UserProgress(
    @PrimaryKey val id: String,
    val userId: String, // for future multi-user
    val lessonId: String,
    val score: Int,
    val completed: Boolean,
    val timestamp: Long
)
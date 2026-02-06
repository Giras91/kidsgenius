package com.epplekids.kidsgenius.data

import com.epplekids.kidsgenius.data.UserProgress

class SyncManager {
    // Placeholder for Firebase sync
    // TODO: Implement Firebase Firestore sync for progress backup to Google Drive

    suspend fun syncProgress(progress: List<UserProgress>) {
        // Implement sync logic here
        // For now, do nothing
    }

    suspend fun loadSyncedProgress(userId: String): List<UserProgress> {
        // Return empty list for now
        return emptyList()
    }
}
package com.epplekids.kidsgenius.data

import android.content.Context
import android.content.SharedPreferences

class ParentalControlManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("parental_prefs", Context.MODE_PRIVATE)

    fun getDailyUsageTime(): Long {
        val today = System.currentTimeMillis() / (1000 * 60 * 60 * 24) // days since epoch
        val lastDay = prefs.getLong("last_day", 0)
        if (today != lastDay) {
            prefs.edit().putLong("usage_time", 0).putLong("last_day", today).apply()
        }
        return prefs.getLong("usage_time", 0)
    }

    fun addUsageTime(time: Long) {
        val current = getDailyUsageTime()
        prefs.edit().putLong("usage_time", current + time).apply()
    }

    fun isTimeLimitExceeded(limitMinutes: Int = 30): Boolean {
        return getDailyUsageTime() >= limitMinutes * 60 * 1000
    }
}
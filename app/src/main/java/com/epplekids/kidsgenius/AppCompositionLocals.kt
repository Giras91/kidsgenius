package com.epplekids.kidsgenius

import androidx.compose.runtime.compositionLocalOf
import com.epplekids.kidsgenius.data.AppRepository
import com.epplekids.kidsgenius.data.ParentalControlManager

val LocalAppRepository = compositionLocalOf<AppRepository> { error("No repository provided") }
val LocalParentalControlManager = compositionLocalOf<ParentalControlManager> { error("No parental control manager provided") }
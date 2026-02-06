package com.epplekids.kidsgenius.viewmodels

import com.epplekids.kidsgenius.data.AppRepository
import com.epplekids.kidsgenius.data.SyncManager
import com.epplekids.kidsgenius.data.UserProgress
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

class ProgressViewModelTest {

    @Mock
    private lateinit var repository: AppRepository

    @Mock
    private lateinit var syncManager: SyncManager

    private lateinit var viewModel: ProgressViewModel

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        `when`(repository.getUserProgress("default_user")).thenReturn(flowOf(emptyList()))
        viewModel = ProgressViewModel(repository, syncManager)
    }

    @Test
    fun `initial progress is empty`() = runTest(testDispatcher) {
        assertEquals(emptyList<UserProgress>(), viewModel.progress.value)
    }
}
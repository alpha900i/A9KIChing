package com.alpha900i.a9ikiching.ui

import com.alpha900i.a9ikiching.data.FakeRepository
import com.alpha900i.a9ikiching.data.model.Trigram
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class AppViewModelTest: ViewModelTest() {
    @Test
    fun `loading indicator is shown while data loads`() = runTest {
        val fakeRepo = FakeRepository()
        val viewModel = AppViewModel(fakeRepo)

        // Wait for the coroutine to reach the suspension point
        fakeRepo.loadStarted.await()
        assertEquals(true, viewModel.uiState.value.isLoading)

        // Let loading finish
        fakeRepo.loadCompleted.complete(Unit)
        runCurrent() // Process the completion
        assertEquals(false, viewModel.uiState.value.isLoading)
        assertEquals(1, fakeRepo.ensureLoadedCallCount)
    }

    @Test
    fun `loading fails - should set error state (if implemented)`() = runTest {
        val fakeRepo = FakeRepository().apply {
            shouldLoadSucceed = false
        }
        val viewModel = AppViewModel(fakeRepo)

        //After loading, isLoading becomes false and error flag true
        assertEquals(false, viewModel.uiState.value.isLoading)
    }

    @Test
    fun `getTrigram returns correct value for index`() {
        val fakeRepo = FakeRepository().apply {
            trigramMap[5] = Trigram("101", "Mountain")
        }
        val viewModel = AppViewModel(fakeRepo)
        assertEquals("Mountain", viewModel.getTrigram(5)?.title)
    }
}
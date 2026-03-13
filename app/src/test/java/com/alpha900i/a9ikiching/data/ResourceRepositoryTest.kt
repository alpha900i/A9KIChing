package com.alpha900i.a9ikiching.data

import com.alpha900i.a9ikiching.data.model.Hexagram
import com.alpha900i.a9ikiching.data.model.Trigram
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import java.io.IOException

@OptIn(ExperimentalCoroutinesApi::class)
class ResourceRepositoryTest : RepositoryTest() {
    private fun createRepository(dataSource: FakeDataSource) = ResourceRepository(dataSource)

    @Test
    fun `ensureLoaded calls loadData once when not loaded`() = runTest(scheduler) {
        val dataSource = FakeDataSource()
        val repository = createRepository(dataSource)

        assertFalse(repository.isLoaded())
        repository.ensureLoaded()
        assertEquals(1, dataSource.loadDataCallCount)
        assertTrue(repository.isLoaded())
    }

    @Test
    fun `ensureLoaded does not call loadData again if already loaded`() = runTest(scheduler) {
        val dataSource = FakeDataSource()
        val repository = createRepository(dataSource)

        repository.ensureLoaded()
        assertEquals(1, dataSource.loadDataCallCount)

        repository.ensureLoaded()
        assertEquals(1, dataSource.loadDataCallCount) // still 1
    }

    @Test
    fun `concurrent calls to ensureLoaded only load once`() = runTest(scheduler) {
        val dataSource = FakeDataSource().apply { loadDelayMs = 100 }
        val repository = createRepository(dataSource)

        // Launch multiple coroutines concurrently
        val jobs = List(5) {
            launch {
                repository.ensureLoaded()
            }
        }
        // Advance time to let the first one suspend on delay
        scheduler.advanceTimeBy(50) // not enough to complete
        // At this point, one coroutine is inside loadData (suspended on delay), others are waiting on mutex
        assertEquals(1, dataSource.loadDataCallCount) // only one started loading

        // Complete the loading
        scheduler.advanceTimeBy(100)
        jobs.forEach { it.join() }

        assertEquals(1, dataSource.loadDataCallCount)
        assertTrue(repository.isLoaded())
    }

    @Test
    fun `ensureLoaded propagates exception when dataSource throws`() = runTest(scheduler) {
        val dataSource = FakeDataSource().apply { shouldThrow = true }
        val repository = createRepository(dataSource)

        assertFalse(repository.isLoaded())
        try {
            repository.ensureLoaded()
            fail("Expected exception")
        } catch (e: IOException) {
            // expected
        }
        assertFalse(repository.isLoaded()) // loading failed, so not loaded
        assertEquals(1, dataSource.loadDataCallCount)
    }

    @Test
    fun `getTrigram returns null for out-of-range index`() = runTest(scheduler) {
        val dataSource = FakeDataSource()
        val repository = createRepository(dataSource)

        // No data loaded yet
        assertNull(repository.getTrigram(0))

        // Load data
        dataSource.trigramMap[0] = Trigram("1", "Heaven")
        dataSource.trigramMap[1] = Trigram("2", "Earth")
        repository.ensureLoaded()

        assertNotNull(repository.getTrigram(0))
        assertNotNull(repository.getTrigram(1))
        assertNull(repository.getTrigram(2)) // out of range
    }

    @Test
    fun `getTrigram returns correct data after loading`() = runTest(scheduler) {
        val dataSource = FakeDataSource()
        val repository = createRepository(dataSource)

        val trigram = Trigram("101", "Mountain")
        dataSource.trigramMap[5] = trigram
        repository.ensureLoaded()

        assertEquals(trigram, repository.getTrigram(5))
    }

    @Test
    fun `getHexagram returns correct data after loading`() = runTest(scheduler) {
        val dataSource = FakeDataSource()
        val repository = createRepository(dataSource)

        val hexagram = Hexagram(1, 1, "Qian", "Creating", "Description")
        dataSource.hexagramMap[63] = hexagram
        repository.ensureLoaded()

        assertEquals(hexagram, repository.getHexagram(63))
    }

    @Test
    fun `isLoaded returns false before loading, true after success`() = runTest(scheduler) {
        val dataSource = FakeDataSource()
        val repository = createRepository(dataSource)

        assertFalse(repository.isLoaded())
        repository.ensureLoaded()
        assertTrue(repository.isLoaded())
    }
}
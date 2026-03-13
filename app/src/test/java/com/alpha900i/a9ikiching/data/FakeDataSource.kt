package com.alpha900i.a9ikiching.data

import com.alpha900i.a9ikiching.data.model.Hexagram
import com.alpha900i.a9ikiching.data.model.Trigram
import io.mockk.mockk
import kotlinx.coroutines.delay
import java.io.IOException

class FakeDataSource : DataSource(context = mockk()) { // mock context if needed
    var loadDataCallCount = 0
    var shouldThrow = false
    var loadDelayMs = 0L

    val trigramMap = mutableMapOf<Int, Trigram>()
    val hexagramMap = mutableMapOf<Int, Hexagram>()

    override suspend fun loadData() {
        loadDataCallCount++
        if (loadDelayMs > 0) delay(loadDelayMs)
        if (shouldThrow) throw IOException("Simulated failure")

        // Build trigrams list with indices matching keys
        val maxTrigramKey = trigramMap.keys.maxOrNull() ?: -1
        trigrams = List(maxTrigramKey + 1) { index -> trigramMap[index] ?: Trigram("Mock", "Mock") }

        // Build hexagrams list similarly
        val maxHexagramKey = hexagramMap.keys.maxOrNull() ?: -1
        hexagrams = List(maxHexagramKey + 1) { index -> hexagramMap[index] ?: Hexagram(1, 1, "Mock", "Mock", "Mock") }
    }
}
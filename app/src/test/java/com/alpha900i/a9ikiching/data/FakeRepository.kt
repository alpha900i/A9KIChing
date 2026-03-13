package com.alpha900i.a9ikiching.data

import com.alpha900i.a9ikiching.data.model.Hexagram
import com.alpha900i.a9ikiching.data.model.Trigram
import kotlinx.coroutines.CompletableDeferred
import java.io.IOException

class FakeRepository : Repository {
    val loadStarted = CompletableDeferred<Unit>()
    val loadCompleted = CompletableDeferred<Unit>()
    var shouldLoadSucceed = true
    var _isLoaded = false
    override fun isLoaded() = _isLoaded

    val trigramMap = mutableMapOf<Int, Trigram>()
    val hexagramMap = mutableMapOf<Int, Hexagram>()

    var ensureLoadedCallCount = 0
        private set

    override suspend fun ensureLoaded() {
        ensureLoadedCallCount++
        loadStarted.complete(Unit)
        loadCompleted.await() // suspends until we complete it
        if (!shouldLoadSucceed) throw IOException("Simulated error")
        _isLoaded = true
    }

    override fun getTrigram(index: Int): Trigram? = trigramMap[index]
    override fun getHexagram(index: Int): Hexagram? = hexagramMap[index]
}

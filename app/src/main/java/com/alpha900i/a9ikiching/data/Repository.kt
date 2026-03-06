package com.alpha900i.a9ikiching.data

import com.alpha900i.a9ikiching.data.model.Hexagram
import com.alpha900i.a9ikiching.data.model.Trigram
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

interface Repository {
    fun getTrigram(index: Int): Trigram?
    fun getHexagram(index: Int): Hexagram?
    suspend fun ensureLoaded()
    fun isLoaded(): Boolean
}

class ResourceRepository(
    val dataSource: DataSource
) : Repository {
    private val mutex = Mutex()
    private var isLoaded = false

    override suspend fun ensureLoaded() {
        mutex.withLock {
            if (!isLoaded) {
                dataSource.loadData()
                isLoaded = true
            }
        }
    }

    override fun isLoaded(): Boolean = isLoaded
    override fun getTrigram(index: Int): Trigram? = dataSource.trigrams.getOrNull(index)
    override fun getHexagram(index: Int): Hexagram? = dataSource.hexagrams.getOrNull(index)
}

class MockRepository() : Repository {
    override suspend fun ensureLoaded() { }
    override fun isLoaded() = true

    override fun getTrigram(index: Int): Trigram {
        return Trigram("10", "Пуф (пуфик)")
    }

    override fun getHexagram(index: Int): Hexagram {
        return Hexagram(
            10,
            10,
            "Мын",
            "Демонстрация",
            "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum"
        )
    }
}

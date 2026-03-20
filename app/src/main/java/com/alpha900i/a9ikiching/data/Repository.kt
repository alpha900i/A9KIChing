package com.alpha900i.a9ikiching.data

import com.alpha900i.a9ikiching.data.model.Hexagram
import com.alpha900i.a9ikiching.data.model.Trigram
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

interface Repository {
    //returns trigram by index; returns null when index is incorrect or trigram can't be found
    fun getTrigram(index: Int): Trigram?
    //returns hexagram by index; returns null when index is incorrect or trigram can't be found
    fun getHexagram(index: Int): Hexagram?
    //loads data from file, if it wasn't done before
    suspend fun ensureLoaded()
    //is data already fully loaded?
    fun isLoaded(): Boolean
}

class ResourceRepository(
    val dataSource: DataSource
) : Repository {
    private val mutex = Mutex()
    @Volatile
    private var isLoaded = false

    //we doing loading in mutex, so it wouldn't be called multiple times simultaneously; isLoaded takes
    //care on it being called once at all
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

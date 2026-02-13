package com.alpha900i.a9ikiching.data

import com.alpha900i.a9ikiching.data.model.Hexagram
import com.alpha900i.a9ikiching.data.model.Trigram

interface Repository {
    fun loadData()

    fun getTrigram(index: Int): Trigram
    fun getHexagram(index: Int): Hexagram
}

class ResourceRepository(
    val dataSource: DataSource
) : Repository {
    override fun loadData() = dataSource.loadData()

    override fun getTrigram(index: Int): Trigram {
        try {
            return dataSource.trigrams[index]
        } catch (e: Exception) {
            return Trigram("", "")
        }
    }

    override fun getHexagram(index: Int): Hexagram {
        try {
            return dataSource.hexagrams[index]
        } catch (e: Exception) {
            return Hexagram(0, 0, "", "", "")
        }
    }
}

class MockRepository() : Repository {
    override fun loadData() { }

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

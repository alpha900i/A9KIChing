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

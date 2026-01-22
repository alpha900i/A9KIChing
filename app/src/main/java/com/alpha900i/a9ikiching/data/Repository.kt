package com.alpha900i.a9ikiching.data

import com.alpha900i.a9ikiching.data.model.Hexagram
import com.alpha900i.a9ikiching.data.model.Trigram

interface Repository {
    fun getTrigrams(): List<Trigram>
    fun getHexagrams(): List<Hexagram>
}

class AppRepository(
    val dataSource: DataSource
): Repository {
    init {
        dataSource.loadData()
    }
    override fun getTrigrams(): List<Trigram> = dataSource.trigrams
    override fun getHexagrams(): List<Hexagram> = dataSource.hexagrams
}

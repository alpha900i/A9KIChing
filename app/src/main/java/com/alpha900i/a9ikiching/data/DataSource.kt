package com.alpha900i.a9ikiching.data

import android.content.Context
import com.alpha900i.a9ikiching.R
import com.alpha900i.a9ikiching.data.model.Hexagram
import com.alpha900i.a9ikiching.data.model.Trigram
import kotlinx.serialization.json.Json

class DataSource(
    val context: Context,
    var trigrams: List<Trigram> = listOf(),
    var hexagrams: List<Hexagram> = listOf()
) {
    fun loadData() {
        loadHexagrams(context)
        loadTrigrams(context)
    }

    fun loadHexagrams(context: Context) {
        val jsonString = context.resources
            .openRawResource(R.raw.hexagram)
            .bufferedReader()
            .use { it.readText() }

        hexagrams = Json.decodeFromString<List<Hexagram>>(jsonString)
    }

    fun loadTrigrams(context: Context) {
        val jsonString = context.resources
            .openRawResource(R.raw.trigram)
            .bufferedReader()
            .use { it.readText() }

        trigrams = Json.decodeFromString<List<Trigram>>(jsonString)
    }
}
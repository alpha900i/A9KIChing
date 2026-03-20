package com.alpha900i.a9ikiching.data

import android.content.Context
import android.util.Log
import com.alpha900i.a9ikiching.R
import com.alpha900i.a9ikiching.data.model.Hexagram
import com.alpha900i.a9ikiching.data.model.Trigram
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

open class DataSource(
    val context: Context
) {
    //without Volatile, some of "updates" on both lists can be skipped by observers. This annotation
    //makes it so they would be immediately visible across the threads
    @Volatile
    var trigrams: List<Trigram> = listOf()

    @Volatile
    var hexagrams: List<Hexagram> = listOf()

    open suspend fun loadData() = withContext(Dispatchers.IO) {
        loadHexagrams(context)
        loadTrigrams(context)
    }

    fun loadHexagrams(context: Context) {
        try {
            val jsonString = context.resources
                .openRawResource(R.raw.hexagram)
                .bufferedReader()
                .use { it.readText() }

            hexagrams = Json.decodeFromString<List<Hexagram>>(jsonString)
        } catch (e: Exception) {
            Log.e("DataSource", "Exception ${e.message} during hexagram load")
            hexagrams = emptyList()
        }
    }

    fun loadTrigrams(context: Context) {
        try {
            val jsonString = context.resources
                .openRawResource(R.raw.trigram)
                .bufferedReader()
                .use { it.readText() }

            trigrams = Json.decodeFromString<List<Trigram>>(jsonString)
        } catch (e: Exception) {
            Log.e("DataSource", "Exception ${e.message} during trigram load")
            trigrams = emptyList()
        }
    }
}
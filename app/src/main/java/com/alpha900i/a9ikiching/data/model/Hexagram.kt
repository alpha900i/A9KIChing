package com.alpha900i.a9ikiching.data.model

import kotlinx.serialization.Serializable

//description of single hexagram. Originally stored in file, obtain on initial preload
@Serializable
data class Hexagram(
    val order: Int,
    val number: Int,
    val title: String,
    val translatedTitle: String,
    val description: String
) {
    fun getFullTitle(): String {
        if (title.isEmpty()) {
            return ""
        }
        return "$number. $title ($translatedTitle)";
    }
}
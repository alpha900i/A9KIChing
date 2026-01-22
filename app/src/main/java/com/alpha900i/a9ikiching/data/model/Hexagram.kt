package com.alpha900i.a9ikiching.data.model

//description of single hexagram. Originally stored in file, obtain on initial preload
data class Hexagram(
    val order: Int,
    val number: Int,
    val title: String,
    val translatedTitle: String,
    val description: String
) {
    fun getFullTitle(): String {
        return "$number. $title ($translatedTitle)";
    }
}
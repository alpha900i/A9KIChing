package com.alpha900i.a9ikiching.data.model

import kotlinx.serialization.Serializable

//description of single trigram. Originally stored in file, obtain on initial preload
//"code" field in Trigram not actually used - indices in trigrams array are enough
@Serializable
data class Trigram(
    val code: String,
    val title: String
)


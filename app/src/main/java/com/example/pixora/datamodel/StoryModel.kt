package com.example.pixora.datamodel



data class StoryModel(
    val name: String,
    val imageUrl: Int,
    var isSeen: Boolean = false,
)
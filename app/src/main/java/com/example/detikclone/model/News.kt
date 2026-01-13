package com.example.detikclone.model

import com.google.firebase.database.IgnoreExtraProperties

@IgnoreExtraProperties
data class News(
    val title: String? = null,
    val content: String? = null,
    val imageUrl: String? = null,
    val timestamp: Long? = null
)
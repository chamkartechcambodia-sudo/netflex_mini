package com.example.android.mininetflix.network

// Sprint 6 — one entry inside the videos endpoint response.
data class Video(
    val id: String,
    val key: String,           // YouTube video ID — append to https://www.youtube.com/watch?v=
    val site: String,          // "YouTube"
    val type: String,          // "Trailer", "Teaser", "Clip", ...
    val official: Boolean
)

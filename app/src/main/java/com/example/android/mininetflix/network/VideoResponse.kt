package com.example.android.mininetflix.network

// Sprint 6 — outer JSON for GET movie/{id}/videos.
data class VideoResponse(
    val id: Int,
    val results: List<Video>
)

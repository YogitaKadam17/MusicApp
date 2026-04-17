package com.example.mymusic.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ItunesResponse(
    @SerializedName("resultCount") val resultCount: Int = 0,
    @SerializedName("results") val results: List<SongDto>? = null
)

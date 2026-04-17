package com.example.mymusic.data.remote.dto

import com.google.gson.annotations.SerializedName

data class SongDto(
    @SerializedName("trackName") val trackName: String?,
    @SerializedName("artworkUrl100") val artworkUrl100: String?,
    @SerializedName("previewUrl") val previewUrl: String?
)

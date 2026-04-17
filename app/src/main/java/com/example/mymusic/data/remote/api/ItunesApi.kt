package com.example.mymusic.data.remote.api

import com.example.mymusic.data.remote.dto.ItunesResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ItunesApi {

    @GET("search")
    suspend fun search(
        @Query("term") term: String,
        @Query("entity") entity: String = "song",
        @Query("limit") limit: Int = 10
    ): ItunesResponse
}

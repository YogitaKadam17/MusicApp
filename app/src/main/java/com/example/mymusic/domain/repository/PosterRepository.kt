package com.example.mymusic.domain.repository

import com.example.mymusic.domain.model.PosterItem
import com.example.mymusic.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface PosterRepository {
    fun getPosters(): Flow<Resource<List<PosterItem>>>
}

package com.example.mymusic.domain.usecase

import com.example.mymusic.domain.model.PosterItem
import com.example.mymusic.domain.model.Resource
import com.example.mymusic.domain.repository.PosterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPostersUseCase @Inject constructor(
    private val repository: PosterRepository
) {
    operator fun invoke(): Flow<Resource<List<PosterItem>>> = repository.getPosters()
}

package com.example.mymusic.data.repository

import com.example.mymusic.data.remote.api.ItunesApi
import com.example.mymusic.domain.model.PosterItem
import com.example.mymusic.domain.model.Resource
import com.example.mymusic.domain.repository.PosterRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PosterRepositoryImpl @Inject constructor(
    private val api: ItunesApi
) : PosterRepository {

    override fun getPosters(): Flow<Resource<List<PosterItem>>> = flow {
        emit(Resource.Loading())
        try {
            val response = api.search(term = DEFAULT_SEARCH_TERM)
            val posters = response.results.orEmpty().mapNotNull { dto ->
                val title = dto.trackName ?: return@mapNotNull null
                val rawUrl = dto.artworkUrl100 ?: return@mapNotNull null
                PosterItem(
                    title = title,
                    imageUrl = rawUrl.toHighResArtworkUrl(),
                    previewUrl = dto.previewUrl?.takeIf { it.isNotBlank() }
                )
            }
            emit(Resource.Success(posters))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Something went wrong"))
        }
    }.flowOn(Dispatchers.IO)

    private fun String.toHighResArtworkUrl(): String =
        replace("100x100bb", "600x600bb", ignoreCase = false)

    companion object {
        private const val DEFAULT_SEARCH_TERM = "Dhurandar The Revenge"
    }
}

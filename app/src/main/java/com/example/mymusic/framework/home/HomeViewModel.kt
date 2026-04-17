package com.example.mymusic.framework.home

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.example.mymusic.domain.model.PosterItem
import com.example.mymusic.domain.model.Resource
import com.example.mymusic.domain.usecase.GetPostersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getPostersUseCase: GetPostersUseCase,
    @ApplicationContext appContext: Context
) : ViewModel() {

    private val _state = MutableStateFlow<Resource<List<PosterItem>>>(Resource.Loading())
    val state: StateFlow<Resource<List<PosterItem>>> = _state.asStateFlow()

    private val player: ExoPlayer = ExoPlayer.Builder(appContext).build()

    private var loadedPreviewUrl: String? = null

    private val _previewPlayback = MutableStateFlow(PreviewPlaybackUi())
    val previewPlayback: StateFlow<PreviewPlaybackUi> = _previewPlayback.asStateFlow()

    init {
        player.addListener(
            object : Player.Listener {
                override fun onIsPlayingChanged(isPlaying: Boolean) {
                    syncPreviewUi()
                }

                override fun onPlaybackStateChanged(playbackState: Int) {
                    if (playbackState == Player.STATE_ENDED) {
                        loadedPreviewUrl = null
                        _previewPlayback.value = PreviewPlaybackUi()
                    } else {
                        syncPreviewUi()
                    }
                }
            }
        )

        viewModelScope.launch {
            getPostersUseCase().collect { result ->
                _state.update { result }
            }
        }
    }

    private fun syncPreviewUi() {
        _previewPlayback.value = PreviewPlaybackUi(
            activePreviewUrl = loadedPreviewUrl,
            isPlaying = player.isPlaying
        )
    }

    /**
     * Toggles 30s iTunes preview for this poster: play / pause / resume, or switch track.
     */
    fun togglePreview(previewUrl: String?) {
        if (previewUrl.isNullOrBlank()) return

        if (loadedPreviewUrl == previewUrl) {
            if (player.isPlaying) {
                player.pause()
            } else {
                player.play()
            }
            syncPreviewUi()
            return
        }

        player.setMediaItem(MediaItem.fromUri(previewUrl))
        player.prepare()
        player.playWhenReady = true
        loadedPreviewUrl = previewUrl
        syncPreviewUi()
    }

    override fun onCleared() {
        player.release()
        super.onCleared()
    }
}

data class PreviewPlaybackUi(
    val activePreviewUrl: String? = null,
    val isPlaying: Boolean = false
)

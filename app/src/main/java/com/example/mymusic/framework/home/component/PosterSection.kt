package com.example.mymusic.framework.home.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.mymusic.domain.model.PosterItem
import com.example.mymusic.domain.model.Resource
import com.example.mymusic.framework.home.HomeViewModel
import com.example.mymusic.framework.home.PreviewPlaybackUi
import com.example.mymusic.ui.theme.MyMusicTheme

@Composable
fun PosterSection(
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val previewPlayback by viewModel.previewPlayback.collectAsStateWithLifecycle()
    PosterSectionContent(
        resource = state,
        previewPlayback = previewPlayback,
        onTogglePreview = { viewModel.togglePreview(it) }
    )
}

@Composable
fun PosterSectionContent(
    resource: Resource<List<PosterItem>>,
    modifier: Modifier = Modifier,
    previewPlayback: PreviewPlaybackUi = PreviewPlaybackUi(),
    onTogglePreview: (String?) -> Unit = {}
) {
    Column(modifier = modifier) {

        when (resource) {

            is Resource.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(2f / 3f)
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Color.White)
                }
            }

            is Resource.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(2f / 3f)
                        .padding(horizontal = 24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = resource.message,
                        color = Color.White
                    )
                }
            }

            is Resource.Success -> {

                val posters = resource.data

                if (posters.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(2f / 3f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("No data", color = Color.White)
                    }
                } else {

                    val pagerState = rememberPagerState { posters.size }

                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(2f / 3f) // 🔥 FIXED
                            .padding(horizontal = 16.dp)
                    ) { page ->
                        PosterCard(
                            poster = posters[page],
                            previewPlayback = previewPlayback,
                            onTogglePreview = onTogglePreview
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    DotsIndicator(
                        totalDots = posters.size,
                        selectedIndex = pagerState.currentPage
                    )
                }
            }
        }
    }
}

@Composable
private fun PosterCard(
    poster: PosterItem,
    previewPlayback: PreviewPlaybackUi,
    onTogglePreview: (String?) -> Unit
) {
    val context = LocalContext.current
    val hasPreview = !poster.previewUrl.isNullOrBlank()
    val isThisTrack = previewPlayback.activePreviewUrl == poster.previewUrl && poster.previewUrl != null
    val playLabel = when {
        !hasPreview -> "No preview"
        isThisTrack && previewPlayback.isPlaying -> "Pause"
        isThisTrack && !previewPlayback.isPlaying -> "Resume"
        else -> "Play"
    }

    Box(
        modifier = Modifier
            .padding(12.dp)
            .fillMaxSize()
            .clip(RoundedCornerShape(16.dp))
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.2f),
                shape = RoundedCornerShape(16.dp)
            )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
        )

        AsyncImage(
            model = ImageRequest.Builder(context)
                .data(poster.imageUrl)
                .crossfade(true)
                .build(),
            contentDescription = poster.title,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize()
        )

        // 🌑 GRADIENT
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.4f),
                            Color.Black.copy(alpha = 0.9f)
                        )
                    )
                )
        )

        // 📝 TITLE
        Text(
            text = poster.title,
            color = Color.White,
            style = MaterialTheme.typography.titleLarge,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(horizontal = 20.dp, vertical = 88.dp)
        )

        // ▶ BUTTONS
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Button(
                onClick = { onTogglePreview(poster.previewUrl) },
                enabled = hasPreview,
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red,
                    contentColor = Color.White,
                    disabledContainerColor = Color(0xFF424242),
                    disabledContentColor = Color.White.copy(alpha = 0.5f)
                ),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 8.dp)
            ) {
                Text(playLabel)
            }

            OutlinedButton(
                onClick = {},
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.5f)),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color.White
                ),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 8.dp)
            ) {
                Text("My List")
            }
        }
    }
}

@Composable
fun DotsIndicator(
    totalDots: Int,
    selectedIndex: Int
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        repeat(totalDots) { index ->
            Box(
                modifier = Modifier
                    .padding(4.dp)
                    .size(if (index == selectedIndex) 8.dp else 6.dp)
                    .clip(CircleShape)
                    .background(
                        if (index == selectedIndex)
                            Color.White
                        else
                            Color.Gray
                    )
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PosterSectionPreview() {
    MyMusicTheme {
        PosterSectionContent(
            resource = Resource.Success(
                listOf(
                    PosterItem(
                        title = "Sample track",
                        imageUrl = "https://picsum.photos/600/900",
                        previewUrl = null
                    )
                )
            )
        )
    }
}

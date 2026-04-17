package com.example.mymusic.framework.home


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mymusic.framework.home.component.HeaderSection
import com.example.mymusic.framework.home.component.PosterSection

@Composable
fun HomeScreen() {

    val listState = rememberLazyListState()
    val scrollOffset = listState.firstVisibleItemScrollOffset
    val alpha = (scrollOffset / 300f).coerceIn(0f, 1f)
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0x80DC535B), // Netflix red
                            Color.Transparent
                        )
                    )
                )
        )

        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize()
        ) {

            item {
                HeaderSection()
            }

            item {
                PosterSection()
            }

        }


            // ⚫ Black overlay (appears on scroll)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(
                        Color.Black.copy(alpha = alpha)
                    )
            )






    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable

fun HomeScreenPreview() {
    HomeScreen()

}
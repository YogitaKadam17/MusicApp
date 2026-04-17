package com.example.mymusic.framework.home.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GreetingHeader() {
    Text(
        modifier = Modifier.fillMaxWidth()
            .padding(horizontal = 7.dp ),
        text = "Hello Yogita , Welcome",
    )

}
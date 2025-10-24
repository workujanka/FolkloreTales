package com.worku.folkloretales

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

@Composable
fun StoryDetailScreen(title: String, stories: List<Story>) {
    val story = stories.find { it.title == title }
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = story?.title ?: "Story Not Found",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = story?.content ?: "No content available",
            fontSize = 16.sp
        )
    }
}

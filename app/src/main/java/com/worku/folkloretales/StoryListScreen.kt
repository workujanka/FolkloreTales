package com.worku.folkloretales

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StoryListScreen(navController: androidx.navigation.NavController, stories: List<Story>) {
    LazyColumn(modifier = Modifier.padding(16.dp)) {
        items(stories) { story ->
            Text(
                text = story.title,
                fontSize = 20.sp,
                modifier = Modifier
                    .padding(8.dp)
                    .clickable {
                        navController.navigate("detail/${story.title}")
                    }
            )
        }
    }
}

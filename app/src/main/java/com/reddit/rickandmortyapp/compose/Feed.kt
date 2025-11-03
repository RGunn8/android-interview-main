package com.reddit.rickandmortyapp.compose

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.reddit.rickandmortyapp.home.HomeListItem
import com.reddit.rickandmortyapp.network.RickAndMortyCharacter

@Composable
fun Feed(posts: List<RickAndMortyCharacter>) {
    LazyColumn {
        items(posts.size) { index ->
            HomeListItem(modifier = Modifier,name = posts[index].name, imageURL = posts[index].image)
        }
    }
}
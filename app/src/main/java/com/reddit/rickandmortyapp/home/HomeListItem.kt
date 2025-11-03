package com.reddit.rickandmortyapp.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bumptech.glide.integration.compose.GlideImage

@Composable
fun HomeListItem(modifier: Modifier, name: String,  imageURL: String) {

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        GlideImage(model = imageURL,
            contentDescription = "Character Image for $name",
            modifier = Modifier.size(50.dp))

        Text(name, fontSize = 16.sp,)

    }
}

@Composable
@Preview
fun HomeListItemPreview() {
    HomeListItem(
        modifier = Modifier,
        name = "Rick Sanchez",
        imageURL = "https://rickandmortyapi.com/api/character/avatar/1.jpeg"
    )
}
package com.reddit.rickandmortyapp.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Button
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.reddit.rickandmortyapp.compose.Feed
import com.reddit.rickandmortyapp.network.RickAndMortyCharacter

@Composable
fun HomeScreen(viewModel: HomeViewModel) {

    val state = viewModel.homeState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.fetchCharacters()
    }
    Column(modifier = Modifier.fillMaxSize()) {
        val homeStateValue = state.value
        when(homeStateValue){
            is HomeState.Error -> HomeError(message = homeStateValue.message, onErrorRetry = viewModel::    fetchCharacters)
            HomeState.Loading -> HomeLoading()
            is HomeState.Success -> HomeContent(characters = homeStateValue.characters)
        }
    }
}

@Composable
fun HomeContent(characters: List<RickAndMortyCharacter>) {
    Feed(characters)
}

@Composable
fun HomeLoading(){
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        CircularProgressIndicator()
    }
}

@Composable
fun HomeError(message: String, onErrorRetry:() -> Unit){
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = message)
        Button(onErrorRetry) {
            Text(text = "Retry")
        }
    }

}


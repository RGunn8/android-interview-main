package com.reddit.rickandmortyapp.home

import com.reddit.rickandmortyapp.network.RickAndMortyCharacter

sealed class HomeState {
    object Loading : HomeState()
    data class Error(val message: String) : HomeState()
    data class Success(val characters: List<RickAndMortyCharacter>) : HomeState()
}
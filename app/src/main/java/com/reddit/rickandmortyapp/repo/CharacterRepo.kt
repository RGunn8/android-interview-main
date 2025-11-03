package com.reddit.rickandmortyapp.repo

import com.reddit.rickandmortyapp.network.RickAndMortyCharacter

interface CharacterRepo {
    suspend fun fetchCharacters(): List<RickAndMortyCharacter>
}
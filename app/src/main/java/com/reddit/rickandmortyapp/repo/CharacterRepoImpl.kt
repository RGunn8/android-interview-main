package com.reddit.rickandmortyapp.repo

import com.reddit.rickandmortyapp.network.RickAndMortyCharacter
import com.reddit.rickandmortyapp.network.RickAndMortyService

class CharacterRepoImpl(val service: RickAndMortyService) : CharacterRepo {
    override suspend fun fetchCharacters(): List<RickAndMortyCharacter> {
       return service.api.fetchCharactersCoroutine().results
    }
}
package com.reddit.rickandmortyapp.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.reddit.rickandmortyapp.network.RickAndMortyCharacter
import com.reddit.rickandmortyapp.network.RickAndMortyService
import com.reddit.rickandmortyapp.repo.CharacterRepo
import com.reddit.rickandmortyapp.repo.CharacterRepoImpl
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HomeViewModel(): ViewModel() {
    private val characterRepo: CharacterRepoImpl = CharacterRepoImpl(RickAndMortyService())
    private val _homeState: MutableStateFlow<HomeState> = MutableStateFlow(HomeState.Loading)
    val homeState = _homeState


    fun fetchCharacters() {
        viewModelScope.launch {
            try {
                val characters = mutableListOf<RickAndMortyCharacter>()
                withContext(Dispatchers.IO){
                    characters.addAll( characterRepo.fetchCharacters())
                }
                _homeState.value = HomeState.Success(characters)



            } catch (ex: Exception) {
                ex.printStackTrace()
                _homeState.value = HomeState.Error("Problem fetching characters, please try again.}")
            }
        }
    }
}
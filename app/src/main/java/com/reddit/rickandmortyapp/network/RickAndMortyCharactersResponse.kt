package com.reddit.rickandmortyapp.network

import com.squareup.moshi.JsonClass

// link to API Documentation: https://rickandmortyapi.com/documentation#character

@JsonClass(generateAdapter = true)
data class RickAndMortyCharactersResponse(
    val info: Info,
    val results: List<RickAndMortyCharacter>
)


@JsonClass(generateAdapter = true)
data class RickAndMortyCharacter(
    val name: String,
    val id:Long,
    val status: String,
    val species: String,
    val image: String

)


@JsonClass(generateAdapter = true)
data class Info(
    val count: Int,
    val pages: Int,
    val next: String?,
    val prev: String?
)
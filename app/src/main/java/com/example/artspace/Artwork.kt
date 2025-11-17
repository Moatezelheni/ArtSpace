package com.example.artspace.model

import androidx.annotation.DrawableRes
import com.example.artspace.R

data class Artwork(
    val id: Int,
    @DrawableRes val imageRes: Int,
    val title: String,
    val artist: String,
    val year: String
)

val artworks = listOf(
    Artwork(
        id = 1,
        imageRes = R.drawable.art1,
        title = "Sailing Under the Bridge",
        artist = "Kat Kuan",
        year = "2017"
    ),
    Artwork(
        id = 2,
        imageRes = R.drawable.art2,
        title = "Still Life of Blue Rose",
        artist = "Owen Scott",
        year = "2021"
    ),
    Artwork(
        id = 3,
        imageRes = R.drawable.art3,
        title = "Dunes at Dusk",
        artist = "A. Ben Moussa",
        year = "2024"
    )
)

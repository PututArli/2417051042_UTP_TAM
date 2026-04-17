package com.example.tamanime.model

import com.example.tamanime.R

data class Anime(
    val id: String,
    val title: String,
    val imageRes: Int,
    val studio: String,
    val status: String,
    val rating: String,
    val synopsis: String
)

object AnimeData {
    val dummyList = listOf(
        Anime(
            id = "1",
            title = "Frieren: Beyond Journey",
            imageRes = R.drawable.frieren,
            studio = "Madhouse",
            status = "Ongoing",
            rating = "9.5/10",
            synopsis = "Perjalanan panjang seorang penyihir elf setelah pahlawan mengalahkan raja iblis."
        ),
        Anime(
            id = "2",
            title = "Attack on Titan",
            imageRes = R.drawable.aot,
            studio = "MAPPA",
            status = "Completed",
            rating = "9.9/10",
            synopsis = "Umat manusia yang tersisa berlindung di dalam tembok raksasa dari serangan Titan."
        ),
        Anime(
            id = "3",
            title = "Kimi no Na wa",
            imageRes = R.drawable.kiminonawa,
            studio = "CoMix Wave",
            status = "Completed",
            rating = "9.2/10",
            synopsis = "Kisah emosional dua remaja yang bertukar tubuh menembus jarak dan waktu."
        ),
        Anime(
            id = "4",
            title = "Spy x Family",
            imageRes = R.drawable.spy,
            studio = "Wit Studio",
            status = "Ongoing",
            rating = "8.8/10",
            synopsis = "Seorang mata-mata membentuk keluarga palsu untuk menjalankan misi rahasia."
        )
    )
}
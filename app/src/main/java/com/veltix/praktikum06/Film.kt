package com.veltix.praktikum06

import com.google.gson.annotations.SerializedName

data class ApiResponse<T>(
    val success: Boolean,
    val message: String?,
    val data: T?
)

data class FilmListData(
    val items: List<Film>,
    val total: Int,
    val limit: Int,
    val offset: Int
)

data class Kategori(
    val id: Int,
    val name: String
)

data class Film(
    val id: Int,
    val title: String,
    val year: Int?,
    val rating: Double,
    @SerializedName("poster_url")
    val posterUrl: String?,
    val categories: List<Kategori>,
    val tagline: String?,
    val overview: String?,
    @SerializedName("release_date")
    val releaseDate: String?,
    val runtime: Int?,
    @SerializedName("backdrop_url")
    val backdropUrl: String?
)
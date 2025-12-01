package com.vina.post77

import com.google.gson.annotations.SerializedName

data class Book(
    val title: String,

    @SerializedName("originalTitle")
    val originalTitle: String?,

    @SerializedName("releaseDate")
    val releaseDate: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("pages")
    val pages: Int,

    @SerializedName("cover")
    val cover: String
)

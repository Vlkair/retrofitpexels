package com.example.retrofitpexels.model

import com.google.gson.annotations.SerializedName

data class PexelsResponse(
    val photos: List<Photo>,
    @SerializedName("per_page") val perPage: Int,
    @SerializedName("next_page") val nextPage: String?
)
data class Photo(
    val id: Int,
    val photographer: String,
    val src: PhotoSrc,
    val alt: String
)
data class PhotoSrc(
    val medium: String,
    val large: String,
    val original: String,
    val small: String,
    val tiny: String
)
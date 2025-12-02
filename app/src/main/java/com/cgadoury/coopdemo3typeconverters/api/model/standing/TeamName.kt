package com.cgadoury.coopdemo3typeconverters.api.model.standing


import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class TeamName(
    @Json(name = "default")
    var default: String="",
    @Json(name = "fr")
    var fr: String=""
)
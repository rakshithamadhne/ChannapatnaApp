package com.channapatna.nammapride.models

data class Artisan(
    val artisanId: String = "",
    val name: String = "",
    val photoUrl: String = "",
    val workshopName: String = "",
    val location: String = "",
    val experience: String = "",
    val speciality: String = "",
    val phone: String = "",
    val story: String = "",
    val rating: Float = 4.5f
)

package com.channapatna.nammapride.models

data class Toy(
    val toyId: String = "",
    val name: String = "",
    val category: String = "",
    val description: String = "",
    val artisanId: String = "",
    val artisanName: String = "",
    val imageUrl: String = "",
    val isAuthentic: Boolean = true,
    val price: String = "",
    val material: String = "Hale Wood",
    val dyeType: String = "Natural Lac Dye"
)

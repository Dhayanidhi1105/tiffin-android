package com.dhaya.tiffin.data.model

data class Kitchen(
    val id: Int,
    val name: String,
    val cuisine: String,
    val price: Int,
    val isVegetarian: Boolean,
    val rating: Double,
    val weeklyMenu: List<String>
)
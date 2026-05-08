package com.mobile_shop.model

data class ShopItem(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val category: String,
    val image: String,
    val rating: Float = 4.5f,
    val reviews: Int = 128
)
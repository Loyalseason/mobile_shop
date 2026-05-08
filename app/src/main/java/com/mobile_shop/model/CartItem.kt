package com.mobile_shop.model

data class CartItem(
    val shopItem: ShopItem,
    val quantity: Int = 1
) {
    val totalPrice: Double get() = shopItem.price * quantity
}
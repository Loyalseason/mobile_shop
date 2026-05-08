package com.mobile_shop.ui.theme

import androidx.lifecycle.ViewModel
import com.mobile_shop.data.ShopRepository
import com.mobile_shop.model.CartItem
import com.mobile_shop.model.ShopItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ShopUiState(
    val selectedCategory: String = "All",
    val cartItems: List<CartItem> = emptyList()
) {
    val cartTotal: Double get() = cartItems.sumOf { it.totalPrice }
    val cartItemCount: Int get() = cartItems.sumOf { it.quantity }
}

class ShopViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ShopUiState())
    val uiState: StateFlow<ShopUiState> = _uiState.asStateFlow()

    val categories = ShopRepository.categories

    fun selectCategory(category: String) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun filteredProducts(): List<ShopItem> =
        ShopRepository.getByCategory(_uiState.value.selectedCategory)

    fun addToCart(item: ShopItem) {
        _uiState.update { state ->
            val existing = state.cartItems.find { it.shopItem.id == item.id }
            val newCart = if (existing != null) {
                state.cartItems.map {
                    if (it.shopItem.id == item.id) it.copy(quantity = it.quantity + 1) else it
                }
            } else {
                state.cartItems + CartItem(item)
            }
            state.copy(cartItems = newCart)
        }
    }

    fun removeFromCart(item: ShopItem) {
        _uiState.update { state ->
            val existing = state.cartItems.find { it.shopItem.id == item.id } ?: return@update state
            val newCart = if (existing.quantity <= 1) {
                state.cartItems.filter { it.shopItem.id != item.id }
            } else {
                state.cartItems.map {
                    if (it.shopItem.id == item.id) it.copy(quantity = it.quantity - 1) else it
                }
            }
            state.copy(cartItems = newCart)
        }
    }

    fun deleteFromCart(item: ShopItem) {
        _uiState.update { state ->
            state.copy(cartItems = state.cartItems.filter { it.shopItem.id != item.id })
        }
    }

    fun clearCart() {
        _uiState.update { it.copy(cartItems = emptyList()) }
    }

    fun quantityInCart(item: ShopItem): Int =
        _uiState.value.cartItems.find { it.shopItem.id == item.id }?.quantity ?: 0
}
package com.example.cart.domain.repository

import com.example.cart.domain.model.CartItem

interface CartRepository {
    suspend fun getItems(): List<CartItem>
    suspend fun addItem(item: CartItem): Boolean
    suspend fun removeItem(id: String): Boolean
}

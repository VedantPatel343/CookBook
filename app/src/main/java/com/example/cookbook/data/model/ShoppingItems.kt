package com.example.cookbook.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class ShoppingItems(
    @PrimaryKey(autoGenerate = true)
    val id: Long = -1L,
    val itemName: String,
    val quantity: Int,
    val recipesName: String,
    val isBought: Boolean,
)

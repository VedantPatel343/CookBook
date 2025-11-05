package com.example.cookbook.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class CookBooks(
    @PrimaryKey(autoGenerate = true)
    val id: Long = -1L,
    val cookBookName: String,
    val recipes: List<RecipeLocal>,
)
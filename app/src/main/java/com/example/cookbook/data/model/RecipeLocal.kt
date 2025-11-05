package com.example.cookbook.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.cookbook.data.model.recipes.ExtendedIngredient

@Entity
data class RecipeLocal(
    @PrimaryKey
    val id: Long,
    val vegetarian: Boolean,
    val vegan: Boolean,
    val glutenFree: Boolean,
    val dairyFree: Boolean,
    val sourceNane: String,
    val extendedIngredient: List<ExtendedIngredient>,
    val title: String,
    val readyInMinutes: Int,
    val image: String,
    val imageType: String,
    val instructions: String,
    val servings: Int,
    val preparationMinutes: Int,
)

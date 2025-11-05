package com.example.cookbook.data.model.helper

import com.example.cookbook.data.model.recipes.Recipe

data class Category(
    val name: String,
    val recipes: List<Recipe>
)
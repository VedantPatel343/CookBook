package com.example.cookbook.data.repository

import com.example.cookbook.data.api.SpoonacularApi
import javax.inject.Inject

class ApiRepo @Inject constructor(private val apiService: SpoonacularApi) {

    suspend fun searchRecipes(
        query: String? = null,
        type: String? = null,
        diet: String? = null,
        number: Int = 10
    ) =
        apiService.searchRecipes(query = query, type = type, diet = diet, number = number)

    suspend fun getRecipeInfo(recipeId: Int, includeNutrition: Boolean = false) =
        apiService.getRecipeInfo(recipeId, includeNutrition)


}
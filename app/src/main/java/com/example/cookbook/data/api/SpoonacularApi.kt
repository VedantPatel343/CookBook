package com.example.cookbook.data.api

import com.example.cookbook.data.model.recipes.DetailedRecipe
import com.example.cookbook.data.model.recipes.RecipeResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface SpoonacularApi {

    @GET("recipes/complexSearch")
    suspend fun searchRecipes(
        @Query("query") query: String? = null,   // e.g. "pasta"
        @Query("type") type: String? = null,     // e.g. "breakfast", "dinner"
        @Query("diet") diet: String? = null,     // vegetarian, vegan
        @Query("number") number: Int = 10
    ): RecipeResponse

    @GET("recipes/{id}/information")
    suspend fun getRecipeInfo(
        @Path("id") recipeId: Int,
        @Query("includeNutrition") includeNutrition: Boolean = false
    ): DetailedRecipe

}

package com.example.cookbook.data.model.recipes

data class ExtendedIngredient(
    val aisle: String,
    val amount: Double,
    val consistency: String,
    val id: Int,
    val image: String,
    val measures: Measures,
    val meta: List<String>,
    val name: String,
    val original: String,
    val originalName: String,
    val unit: String
)

//data class Ingredient(
//    val id: Long,
//    val aisle: String,
//    val image: String,
//    val name: String,
//    val amount: Float,
//    val unit: String,
//    val unitShort: String,
//    val unitLong: String,
//    val originalString: String,
//)
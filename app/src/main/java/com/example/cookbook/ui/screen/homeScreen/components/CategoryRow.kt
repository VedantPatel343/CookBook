package com.example.cookbook.ui.screen.homeScreen.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cookbook.data.model.helper.Category
import com.example.cookbook.ui.theme.Coral
import com.example.cookbook.ui.theme.TextBlack

@Composable
fun CategoryRow(category: Category) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = category.name,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextBlack
            )
            TextButton(
                onClick = { /* Handle See all click */ }
            ) {
                Text(text = "See all", color = Coral)
            }
        }
        LazyRow(
            contentPadding = PaddingValues(start = 16.dp)
        ) {
            items(category.recipes) { recipe ->
                RecipeCard(recipe = recipe)
            }
        }
    }
}
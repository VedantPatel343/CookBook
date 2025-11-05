package com.example.cookbook.ui.screen.homeScreen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.cookbook.data.model.helper.Category
import com.example.cookbook.ui.screen.homeScreen.components.CategoryRow
import com.example.cookbook.ui.screen.homeScreen.components.HomeScreenHeader

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    homeViewMode: HomeViewMode = hiltViewModel()
) {

    val categories by homeViewMode.categoryList.collectAsState()

    HomeScreenContent(categories)
    // PAGER (VEG, NON-VEG, VEGAN)

}

@Composable
fun HomeScreenContent(list: List<Category>) {

    Box {

        HomeScreenHeader(
            image = "https://images.pexels.com/photos/376464/pexels-photo-376464.jpeg",
            onNavBtnClick = {}
        )
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
            )
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Spacer(Modifier.height(16.dp))
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                    items(list) { category ->
                        CategoryRow(category = category)
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }


        }
    }


}


@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen()
}
package com.example.cookbook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.cookbook.ui.screen.homeScreen.HomeScreen
import com.example.cookbook.ui.theme.CookBookTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

//            val api = ApiClient.retrofit.create(SpoonacularApi::class.java)
//            LaunchedEffect(true) {
//                val response = api.searchRecipes(type = "dinner").results.map {
//                    Recipe(
//                        it.id,
//                        it.title,
//                        it.image
//                    )
//                }
//                Category(name = "Dinner", response)
//                Log.i("testingAPI", "onCreate: $category")
//            }

            CookBookTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Surface(
                        Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        NavHost()
                    }
                }
            }
        }
    }
}

@Composable
fun NavHost() {
    HomeScreen()
}
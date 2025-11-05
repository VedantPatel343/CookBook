package com.example.cookbook.ui.screen.homeScreen

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cookbook.data.model.helper.Category
import com.example.cookbook.data.repository.ApiRepo
import com.example.cookbook.ui.screen.homeScreen.components.CategoryRow
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewMode @Inject constructor(
    private val apiRepo: ApiRepo
) : ViewModel() {


    private val _categoryList: MutableStateFlow<List<Category>> = MutableStateFlow(emptyList())
    val categoryList =
        _categoryList.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            val categories = listOf(
                "dinner",
                "breakfast"
            )

            categories.forEach {
                val list = apiRepo.searchRecipes(type = it)
                _categoryList.update { categoryList ->
                    val oldList = categoryList.toMutableList()
                    oldList.add(Category(it, list.results))
                    Log.i("HomeScreenTest", "HomeScreen: ${list.results}")
                    oldList
                }
            }


        }
    }

}
package edu.bluejack24_1.zonelone.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CategoryViewModel : ViewModel() {

    private val _selectedCategory = MutableLiveData<String?>()
    val selectedCategory: LiveData<String?> = _selectedCategory

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }
    fun clearCategory() {
        _selectedCategory.value = null
    }
}

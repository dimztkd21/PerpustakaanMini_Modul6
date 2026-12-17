package com.dims.perpustakaanmini.viewmodel

import com.dims.perpustakaanmini.model.OnlineBook
data class OnlineCatalogUiState(
    val query: String = "android programming",
    val books: List<OnlineBook> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val hasSearched: Boolean = false
)
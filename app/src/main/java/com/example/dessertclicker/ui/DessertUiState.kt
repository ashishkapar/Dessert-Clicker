package com.example.dessertclicker.ui

import androidx.annotation.DrawableRes

data class DessertUiState(
    @DrawableRes val dessertImage: Int,
    val dessertSold: Int = 0,
    val totalRevenue: Int = 0
)

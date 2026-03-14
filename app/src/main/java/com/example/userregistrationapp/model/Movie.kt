package com.example.userregistrationapp.model

/**
 * Data class that describes a single movie item.
 *
 * In a real application this data would usually come from a web API,
 * but here we keep everything locally as dummy data.
 */
data class Movie(
    val id: String,
    val title: String,
    val description: String,
    val year: Int,
    val rating: Double,
    val posterResId: Int
)


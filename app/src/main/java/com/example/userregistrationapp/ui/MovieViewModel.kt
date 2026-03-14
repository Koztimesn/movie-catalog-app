package com.example.userregistrationapp.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.userregistrationapp.data.MovieRepository
import com.example.userregistrationapp.model.Movie

/**
 * Shared ViewModel scoped to MainActivity.
 *
 * It exposes movie list and favorites so that all fragments can
 * observe the same data and stay in sync.
 */
class MovieViewModel : ViewModel() {

    /** Public read‑only list of all movies. */
    val movies: List<Movie> = MovieRepository.movies

    /** LiveData with the set of favorite movie ids. */
    val favoriteIds: LiveData<Set<String>> = MovieRepository.favoriteIds

    /** Toggle favorite state for given movie id. */
    fun toggleFavorite(movieId: String) = MovieRepository.toggleFavorite(movieId)

    /** Return a single movie by its id, or null if it does not exist. */
    fun getMovieById(id: String): Movie? = movies.find { it.id == id }
}


package com.example.userregistrationapp.data

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.userregistrationapp.R
import com.example.userregistrationapp.model.Movie

/**
 * Simple in-memory repository that exposes:
 * - a fixed list of all movies (dummy data)
 * - a mutable set of favorite movie ids
 *
 * This allows all fragments to share the same data and receive
 * real‑time updates when the favorites list changes.
 */
object MovieRepository {

    // Fixed list of 12 demo movies.
    val movies: List<Movie> = listOf(
        Movie(
            id = "tt0111161",
            title = "Человек-паук: Паутина вселенных (2023)",
            description = "После воссоединения с Гвен Стейси дружелюбный сосед Человек-Паук попадает из Бруклина в Мультивселенную, где встречает команду Паучков, защищающих само её существование.",
            year = 2023,
            rating = 8.3,
            posterResId = R.drawable.pauk
        ),
        Movie(
            id = "tt0068646",
            title = "Гадкий я 4",
            description = "Грю, Люси и их девочки — Марго, Эдит и Агнес — приветствуют нового члена семьи, Грю-младшего, который намерен мучить своего отца.",
            year = 2024,
            rating = 9.2,
            posterResId = R.drawable.gadkuy
        ),
        Movie(
            id = "tt0468569",
            title = "Как приручить дракона 3 (2019)",
            description = "Когда-то викинги жили в гармонии с драконами. В те времена они делили радость, горе… и последние штаны. ",
            year = 2019,
            rating = 9.0,
            posterResId = R.drawable.dragon
        ),
        Movie(
            id = "tt0109830",
            title = "Шоу Трумана (1998)",
            description = "Представьте себе, что вы вдруг начинаете понимать, что все вокруг вас — декорации, а люди — актеры, притворяющиеся теми, кем они вам кажутся. ",
            year = 1998,
            rating = 8.8,
            posterResId = R.drawable.truman
        ),
        Movie(
            id = "tt0133093",
            title = "Дневник памяти",
            description = "Это история отношений юноши и девушки из разных социальных слоев, живших в Южной Каролине.",
            year = 2004,
            rating = 8.7,
            posterResId = R.drawable.dnevnik
        ),
        Movie(
            id = "tt0120737",
            title = "The Lord of the Rings",
            description = "A meek Hobbit sets out on a quest to destroy a powerful ring.",
            year = 2001,
            rating = 8.8,
            posterResId = R.drawable.ic_movie_placeholder
        ),
        Movie(
            id = "tt1375666",
            title = "Inception",
            description = "A thief who steals corporate secrets through dream-sharing.",
            year = 2010,
            rating = 8.8,
            posterResId = R.drawable.poster_inception
        ),
        Movie(
            id = "tt0167260",
            title = "The Lord of the Rings: The Return of the King",
            description = "Gandalf and Aragorn lead the World of Men against Sauron's army.",
            year = 2003,
            rating = 8.9,
            posterResId = R.drawable.poster_return_king
        ),
        Movie(
            id = "tt0137523",
            title = "Fight Club",
            description = "An insomniac office worker forms an underground fight club.",
            year = 1999,
            rating = 8.8,
            posterResId = R.drawable.poster_fight_club
        ),
        Movie(
            id = "tt0120815",
            title = "Saving Private Ryan",
            description = "Following the Normandy Landings, a group of U.S. soldiers go behind enemy lines.",
            year = 1998,
            rating = 8.6,
            posterResId = R.drawable.poster_private_ryan
        ),
        Movie(
            id = "tt0080684",
            title = "The Empire Strikes Back",
            description = "The Rebels are pursued by the Empire as Luke trains with Yoda.",
            year = 1980,
            rating = 8.7,
            posterResId = R.drawable.poster_empire
        ),
        Movie(
            id = "tt1853728",
            title = "Django Unchained",
            description = "With the help of a German bounty-hunter, a freed slave sets out to rescue his wife.",
            year = 2012,
            rating = 8.4,
            posterResId = R.drawable.poster_django
        )
    )

    // Backing field for favorites set; observers get updates through LiveData.
    private val _favoriteIds = MutableLiveData<Set<String>>(emptySet())
    val favoriteIds: LiveData<Set<String>> = _favoriteIds

    /** Toggle movie favorite state and notify observers. */
    fun toggleFavorite(movieId: String) {
        val current = _favoriteIds.value ?: emptySet()
        _favoriteIds.value = if (current.contains(movieId)) {
            current - movieId
        } else {
            current + movieId
        }
    }

    /** Helper to check whether a movie is currently in favorites. */
    fun isFavorite(movieId: String): Boolean =
        _favoriteIds.value?.contains(movieId) == true
}

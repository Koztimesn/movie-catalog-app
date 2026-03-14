package com.example.userregistrationapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.userregistrationapp.R
import com.example.userregistrationapp.databinding.ItemMovieBinding
import com.example.userregistrationapp.model.Movie

/**
 * RecyclerView adapter that displays a list of movies using Material cards.
 *
 * The adapter is used both on the Home screen (all movies) and
 * on the Favorites screen (only favorite movies). It communicates
 * user actions back via simple callback lambdas.
 */
class MovieAdapter(
    private var items: List<Movie>,
    private val isFavorite: (Movie) -> Boolean,
    private val onMovieClick: (Movie) -> Unit,
    private val onFavoriteClick: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    /**
     * ViewHolder holds reference to the inflated layout via ViewBinding.
     */
    class MovieViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val binding: ItemMovieBinding = ItemMovieBinding.bind(view)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_movie, parent, false)
        return MovieViewHolder(view)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        val movie = items[position]
        val context = holder.itemView.context
        val b = holder.binding

        // Bind simple movie info
        b.imagePoster.setImageResource(movie.posterResId)
        b.textTitle.text = movie.title
        b.textYear.text = context.getString(R.string.movie_year_format, movie.year)
        b.ratingStars.rating = (movie.rating / 2.0).toFloat()
        b.textRatingValue.text = context.getString(R.string.movie_rating_value_format, movie.rating)

        // Set correct icon state depending on whether movie is favorite
        val favoriteIcon = if (isFavorite(movie)) {
            R.drawable.ic_favorite_filled
        } else {
            R.drawable.ic_favorite_border
        }
        b.buttonFavorite.setImageResource(favoriteIcon)

        // Clicking the whole card opens movie details
        b.root.setOnClickListener { onMovieClick(movie) }

        // Clicking on the favorite icon toggles favorite state
        b.buttonFavorite.setOnClickListener { onFavoriteClick(movie) }
    }

    override fun getItemCount(): Int = items.size

    /**
     * Update adapter data and redraw the list.
     */
    fun submitList(newItems: List<Movie>) {
        items = newItems
        notifyDataSetChanged()
    }
}

package com.example.userregistrationapp.ui.details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.userregistrationapp.R
import com.example.userregistrationapp.databinding.FragmentMovieDetailsBinding
import com.example.userregistrationapp.ui.MovieViewModel

/**
 * Screen that shows detailed information about a single movie.
 *
 * It receives the movie id via navigation arguments and then pulls
 * the full object from the shared ViewModel.
 */
class MovieDetailsFragment : Fragment() {

    private var _binding: FragmentMovieDetailsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MovieViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMovieDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val movieId = requireArguments().getString("movieId") ?: return
        val movie = viewModel.getMovieById(movieId) ?: return

        // Bind basic info
        binding.imagePoster.setImageResource(movie.posterResId)
        binding.textTitle.text = movie.title
        binding.textDescription.text = movie.description
        binding.chipYear.text = getString(R.string.movie_year_format, movie.year)
        binding.chipRating.text = getString(R.string.movie_rating_label_value, movie.rating)
        binding.ratingStars.rating = (movie.rating / 2.0).toFloat()
        binding.textRatingValue.text = getString(R.string.movie_rating_value_format, movie.rating)

        // Initial favorite icon state
        updateFavoriteIcon()

        // React in real time to favorites changes
        viewModel.favoriteIds.observe(viewLifecycleOwner) {
            updateFavoriteIcon()
        }

        binding.buttonFavorite.setOnClickListener {
            viewModel.toggleFavorite(movie.id)
        }
    }

    private fun updateFavoriteIcon() {
        val movieId = requireArguments().getString("movieId") ?: return
        val isFavorite = viewModel.favoriteIds.value?.contains(movieId) == true
        val icon = if (isFavorite) {
            R.drawable.ic_favorite_filled
        } else {
            R.drawable.ic_favorite_border
        }
        // MaterialButton uses setIconResource instead of setImageResource
        binding.buttonFavorite.setIconResource(icon)
        binding.buttonFavorite.text = if (isFavorite) {
            getString(R.string.remove_from_favorites)
        } else {
            getString(R.string.add_to_favorites)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

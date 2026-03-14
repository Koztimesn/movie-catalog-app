package com.example.userregistrationapp.ui.favorites

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.core.os.bundleOf
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.userregistrationapp.adapter.MovieAdapter
import com.example.userregistrationapp.databinding.FragmentFavoritesBinding
import com.example.userregistrationapp.model.Movie
import com.example.userregistrationapp.ui.MovieViewModel

/**
 * Screen that shows only favorite movies.
 *
 * The list updates automatically when the user adds or removes
 * favorites on any other screen.
 */
class FavoritesFragment : Fragment() {

    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MovieViewModel by activityViewModels()

    private lateinit var adapter: MovieAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecycler()

        // Update list whenever favorites set changes.
        viewModel.favoriteIds.observe(viewLifecycleOwner) {
            updateList()
        }

        updateList()
    }

    private fun setupRecycler() {
        adapter = MovieAdapter(
            items = emptyList(),
            isFavorite = { movie: Movie -> viewModel.favoriteIds.value?.contains(movie.id) == true },
            onMovieClick = { movie ->
                // Navigate to details screen with the same argument key as HomeFragment.
                findNavController().navigate(
                    com.example.userregistrationapp.R.id.movieDetailsFragment,
                    bundleOf("movieId" to movie.id)
                )
            },
            onFavoriteClick = { movie -> viewModel.toggleFavorite(movie.id) }
        )

        binding.recyclerFavorites.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerFavorites.adapter = adapter
    }

    /** Rebuild the list containing only movies that are marked as favorites. */
    private fun updateList() {
        val favorites = viewModel.favoriteIds.value ?: emptySet()
        val favoriteMovies = viewModel.movies.filter { favorites.contains(it.id) }
        adapter.submitList(favoriteMovies)

        // Show either the list or the "no favorites" message.
        binding.textEmpty.visibility = if (favoriteMovies.isEmpty()) {
            View.VISIBLE
        } else {
            View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


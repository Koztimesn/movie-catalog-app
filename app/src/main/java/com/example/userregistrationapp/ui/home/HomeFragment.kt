package com.example.userregistrationapp.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.userregistrationapp.adapter.MovieAdapter
import com.example.userregistrationapp.databinding.FragmentHomeBinding
import com.example.userregistrationapp.model.Movie
import com.example.userregistrationapp.ui.MovieViewModel

/**
 * Home screen that shows the full list of movies.
 *
 * Tapping a movie opens the details screen.
 * Tapping the heart icon adds/removes the movie from favorites.
 */
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    // Shared ViewModel from hosting activity, so favorites are shared between screens.
    private val viewModel: MovieViewModel by activityViewModels()

    private lateinit var adapter: MovieAdapter
    private var currentQuery: String = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupSearch()
        updateMovieList()

        // Observe favorites list so that the UI is updated in real time.
        viewModel.favoriteIds.observe(viewLifecycleOwner) {
            adapter.notifyDataSetChanged()
        }
    }

    private fun setupRecyclerView() {
        adapter = MovieAdapter(
            items = emptyList(),
            isFavorite = { movie: Movie -> viewModel.favoriteIds.value?.contains(movie.id) == true },
            onMovieClick = { movie -> openDetails(movie) },
            onFavoriteClick = { movie -> viewModel.toggleFavorite(movie.id) }
        )

        binding.recyclerMovies.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerMovies.adapter = adapter
    }

    private fun setupSearch() {
        binding.editSearch.doAfterTextChanged { editable ->
            currentQuery = editable?.toString().orEmpty()
            updateMovieList()
        }
    }

    private fun updateMovieList() {
        val query = currentQuery.trim().lowercase()
        val filteredMovies = if (query.isEmpty()) {
            viewModel.movies
        } else {
            viewModel.movies.filter { movie ->
                movie.title.lowercase().contains(query) ||
                    movie.description.lowercase().contains(query) ||
                    movie.year.toString().contains(query)
            }
        }
        adapter.submitList(filteredMovies)
    }

    private fun openDetails(movie: Movie) {
        // Navigate to MovieDetailsFragment and pass selected movie id via arguments Bundle.
        findNavController().navigate(
            com.example.userregistrationapp.R.id.movieDetailsFragment,
            bundleOf("movieId" to movie.id)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

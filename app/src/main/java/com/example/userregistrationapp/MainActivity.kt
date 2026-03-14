package com.example.userregistrationapp

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.navOptions
import com.example.userregistrationapp.databinding.ActivityMainBinding

/**
 * MainActivity hosts the Navigation component and the BottomNavigationView.
 *
 * The activity itself is very thin: it only sets up navigation between
 * fragments. All UI and logic live inside fragments and view models.
 */
class MainActivity : AppCompatActivity() {

    // ViewBinding gives us type-safe access to views from activity_main.xml
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate the layout using ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Find the NavHostFragment created in activity_main.xml
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        setupBottomNavigation(navController)
    }

    private fun setupBottomNavigation(navController: NavController) {
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.homeFragment -> {
                    if (navController.currentDestination?.id == R.id.movieDetailsFragment) {
                        navController.popBackStack(R.id.homeFragment, false)
                    } else {
                        navigateToTopLevel(navController, R.id.homeFragment)
                    }
                    true
                }

                R.id.favoritesFragment -> {
                    navigateToTopLevel(navController, R.id.favoritesFragment)
                    true
                }

                R.id.profileFragment -> {
                    navigateToTopLevel(navController, R.id.profileFragment)
                    true
                }

                else -> false
            }
        }

        binding.bottomNav.setOnItemReselectedListener { item ->
            if (item.itemId == R.id.homeFragment) {
                navController.popBackStack(R.id.homeFragment, false)
            }
        }

        navController.addOnDestinationChangedListener { _, destination, _ ->
            binding.bottomNav.visibility = if (destination.id == R.id.welcomeFragment) {
                View.GONE
            } else {
                View.VISIBLE
            }

            val selectedItemId = when (destination.id) {
                R.id.homeFragment, R.id.movieDetailsFragment -> R.id.homeFragment
                R.id.favoritesFragment -> R.id.favoritesFragment
                R.id.profileFragment -> R.id.profileFragment
                else -> return@addOnDestinationChangedListener
            }
            binding.bottomNav.menu.findItem(selectedItemId).isChecked = true
        }
    }

    private fun navigateToTopLevel(navController: NavController, destinationId: Int) {
        if (navController.currentDestination?.id == destinationId) return

        navController.navigate(
            destinationId,
            null,
            navOptions {
                launchSingleTop = true
                restoreState = true
                popUpTo(navController.graph.startDestinationId) {
                    saveState = true
                }
            }
        )
    }
}

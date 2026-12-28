package gr.pchasapis.moviedb.ui.activity.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import androidx.paging.compose.collectAsLazyPagingItems
import gr.pchasapis.moviedb.mvvm.viewModel.details.compose.DetailsComposeViewModel
import gr.pchasapis.moviedb.ui.fragment.details.DetailsRoute
import gr.pchasapis.moviedb.ui.fragment.favourite.screen.FavouriteRoute
import gr.pchasapis.moviedb.ui.fragment.home.HomeViewModel
import gr.pchasapis.moviedb.ui.fragment.home.compose.HomeScreen
import gr.pchasapis.moviedb.ui.fragment.theater.TheaterViewModel
import gr.pchasapis.moviedb.ui.fragment.theater.TheatreScreen

@Composable
fun AppNavHost(
    navigator: Navigator,
    navigationState: NavigationState
) {
    val entryProvider = remember(navigator) {
        entryProvider<NavKey> {
            entry<Navigation.Home> {
                val homeViewModel: HomeViewModel = hiltViewModel()
                val movies by homeViewModel.uiState.collectAsStateWithLifecycle()

                HomeScreen(
                    state = movies,
                    onItemClicked = { movie ->
                        navigator.navigate(Navigation.Details(movie))
                    },
                    textChanged = {
                        homeViewModel.setQueryText(it)
                    }
                )
            }

            entry<Navigation.Details> { key ->
                val detailsViewModel: DetailsComposeViewModel = hiltViewModel(
                    key = "${key.model.id}_${key.model.mediaType}"
                )
                DetailsRoute(
                    passData = key.model,
                    detailsViewModel = detailsViewModel,
                    onSimilarClicked = { similarItem ->
                        navigator.navigate(Navigation.Details(similarItem))
                    }
                ) {
                    navigator.goBack()
                }
            }

            entry<Navigation.Favourites> {
                FavouriteRoute { movie ->
                    navigator.navigate(Navigation.Details(movie))
                }
            }

            entry<Navigation.Theater> {
                val viewModel: TheaterViewModel = hiltViewModel()
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                val lazyPagingItems = uiState.list?.collectAsLazyPagingItems()

                TheatreScreen(
                    lazyPagingItems,
                    nextScreen = { movie ->
                        navigator.navigate(Navigation.Details(movie))
                    }
                ) {
                    viewModel.deleteDatabase()
                }
            }
        }
    }

    NavDisplay(
        entries = navigationState.toEntries(entryProvider),
        onBack = { navigator.goBack() }
    )
}

package gr.pchasapis.moviedb.ui.activity.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.VideoLabel
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey

@Composable
fun NewHome(
    modifier: Modifier = Modifier
) {
    val navigationState = rememberNavigationState(
        startRoute = Navigation.Home,
        topLevelRoutes = setOf(Navigation.Home, Navigation.Favourites, Navigation.Theater)
    )
    val navigator = remember(navigationState) { Navigator(navigationState) }

    NavigationSuiteScaffold(
        modifier = modifier,
        navigationSuiteItems = {
            TOP_LEVEL_ROUTES.forEach { topLevelRoute ->
                val selected = topLevelRoute.route == navigationState.topLevelRoute

                item(
                    selected = selected,
                    label = {
                        Text(text = topLevelRoute.label)
                    },
                    icon = {
                        Icon(
                            imageVector = topLevelRoute.icon,
                            contentDescription = topLevelRoute.label
                        )
                    },
                    onClick = {
                        navigator.navigate(topLevelRoute.route)
                    }
                )
            }
        }
    ) {
        AppNavHost(
            navigator = navigator,
            navigationState = navigationState
        )
    }
}

data class TopLevelRoute<T : NavKey>(val route: T, val icon: ImageVector, val label: String)

val TOP_LEVEL_ROUTES = listOf(
    TopLevelRoute(route = Navigation.Home, icon = Icons.Default.Home, label = "Home"),
    TopLevelRoute(route = Navigation.Favourites, icon = Icons.Default.Favorite, label = "Favourite"),
    TopLevelRoute(route = Navigation.Theater, icon = Icons.Default.VideoLabel, label = "Theater")
)

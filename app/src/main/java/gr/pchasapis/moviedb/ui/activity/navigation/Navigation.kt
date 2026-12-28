package gr.pchasapis.moviedb.ui.activity.navigation

import androidx.navigation3.runtime.NavKey
import gr.pchasapis.moviedb.model.data.HomeDataModel
import kotlinx.serialization.Serializable

sealed class Navigation {

    @Serializable
    object Home : NavKey

    @Serializable
    data class Details(
        val model: HomeDataModel
    ) : NavKey

    @Serializable
    object Favourites : NavKey

    @Serializable
    object Theater : NavKey
}

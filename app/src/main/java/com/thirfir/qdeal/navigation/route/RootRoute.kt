package com.thirfir.qdeal.navigation.route

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface RootRoute : NavKey {

    @Serializable
    data object Deal : RootRoute
}
package com.example.mintly.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class RoutePages {

    @Serializable
    data object HomePage:RoutePages()
    @Serializable
    data object AddPage:RoutePages()
    @Serializable
    data object OnBoarding:RoutePages()
}


@Serializable
sealed class Graph{

    @Serializable
    data object OnBoardingGraph:Graph()

    @Serializable
    data object HomeGraph:Graph()
}
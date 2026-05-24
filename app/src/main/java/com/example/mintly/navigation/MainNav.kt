package com.example.mintly.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.Navigation
import androidx.navigation.compose.NavHost


@Composable
fun MainNav(
    modifier: Modifier,
    navController: NavHostController
){
    NavHost(
        navController=navController,
        startDestination = Graph.OnBoardingGraph
    )
    {
        onBoardingGraph(navController)
        homeGraph(navController)

    }
}
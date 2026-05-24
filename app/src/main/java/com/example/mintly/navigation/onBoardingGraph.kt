package com.example.mintly.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.mintly.presentation.onBoarding.OnBoarding

fun NavGraphBuilder.onBoardingGraph(navController: NavController){


    navigation<Graph.OnBoardingGraph>(RoutePages.OnBoarding) {


        composable<RoutePages.OnBoarding>{
           OnBoarding(navController)
        }
    }
}
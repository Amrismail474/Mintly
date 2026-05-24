package com.example.mintly.navigation

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.mintly.presentation.AddScreen.AddPageViewModel
import com.example.mintly.presentation.AddScreen.AddTransactionScreen
import com.example.mintly.presentation.homeScreen.HomeScreen
import com.example.mintly.presentation.homeScreen.HomeViewModel



fun NavGraphBuilder.homeGraph(navController: NavController){


    navigation<Graph.HomeGraph>(RoutePages.HomePage) {


        composable<RoutePages.HomePage>{
            val viewmodel: HomeViewModel = hiltViewModel()
            val state by viewmodel.homeUiState.collectAsState()

            HomeScreen(state,viewmodel::onEvent,navController)
        }

        composable<RoutePages.AddPage>{
            val viewModel:AddPageViewModel = hiltViewModel()
            val state by viewModel.state.collectAsState()

            AddTransactionScreen(state,viewModel::onEvent,navController)
        }

    }
}
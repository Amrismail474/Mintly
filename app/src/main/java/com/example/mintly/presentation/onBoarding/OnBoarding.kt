package com.example.mintly.presentation.onBoarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.mintly.R
import com.example.mintly.navigation.RoutePages
import kotlinx.coroutines.delay


@Composable
fun OnBoarding(navController: NavController){

    LaunchedEffect(Unit) {
        delay(5000)
        navController.navigate(RoutePages.HomePage){
            launchSingleTop=true
         popUpTo(RoutePages.OnBoarding){
             inclusive=true
         }
        }
    }


    Scaffold { paddingValues ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            OnBoardingContent(navController)
        }

    }

}



@Composable
fun OnBoardingContent(navController: NavController){
    Box(Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(R.drawable.mintly_logo),
            contentDescription = null,
            modifier = Modifier.align(Alignment.Center)
        )



        Button(
            onClick = {
                navController.navigate(RoutePages.HomePage){
                launchSingleTop=true
                popUpTo(RoutePages.OnBoarding){
                    inclusive=true
                }
            }
                      },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(24.dp)
        ) {
            Text("Get Started")
        }

        Text(
            text = "Skip",
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp).clickable {
                    navController.navigate(RoutePages.HomePage){
                    launchSingleTop=true
                    popUpTo(RoutePages.OnBoarding){
                        inclusive=true
                    }
                }
                }
        )
    }
}
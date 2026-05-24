package com.example.mintly.presentation.homePackage

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.repeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Card
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.mintly.R
import com.example.mintly.navigation.RoutePages
import com.example.mintly.room.Transaction
import com.example.mintly.ui.theme.SfDisplay
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    state: HomeUiState,
    event: (HomeUiEvent) -> Unit,
    navController: NavController
){





    Scaffold(
            floatingActionButton = {
                FloatingActionButton(onClick = {navController.navigate(RoutePages.AddPage)}){
                    Icon(Icons.Default.Add, contentDescription = "Add")
                }
            },
            floatingActionButtonPosition = FabPosition.End
    ) {padding->
        Column(Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(6.dp),
            ) {
            AppTitle()

            SummaryCard(state.totalIncome,state.totalExpenses,state.balance)

            HorizontalDivider()

            Spacer(Modifier.height(6.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(state.transactions){transaction->
                    TransactionCard( transaction) {
                        event(
                            HomeUiEvent.OnDeleteTransaction(
                                transaction
                            )
                        )
                    }
                }
            }


        }


    }
}




@Composable
fun AppTitle(){

    Row(
        Modifier
            .padding(6.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.mintly),
            fontSize = 20.sp,
            fontFamily = SfDisplay,
            fontWeight = FontWeight.SemiBold,
            color = Color.White,
            lineHeight = 20.sp
        )
    }
}

@Composable
fun SummaryCard(
    totalIncome: Double,
    totalExpenses: Double,
    balance: Double
){


    Row(
        Modifier
            .padding(6.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.listOfExpenses),
            fontSize = 20.sp,
            fontFamily = SfDisplay,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            lineHeight = 20.sp
        )
    }

    Spacer(Modifier.height(6.dp))



    Row(
        Modifier.fillMaxWidth().padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = stringResource(R.string.income),
                fontSize = 16.sp,
                fontFamily = SfDisplay,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                lineHeight = 20.sp
            )

            Text(
                text = "₦${totalIncome}",
                color = Color(0xFF4CAF50),
                fontWeight = FontWeight.Bold
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = stringResource(R.string.exp),
                fontSize = 16.sp,
                fontFamily = SfDisplay,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                lineHeight = 20.sp
            )

            Text(
                text = "₦${totalExpenses}",
                color = Color(0xFFE53935),
                fontWeight = FontWeight.Bold
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = stringResource(R.string.total),
                fontSize = 16.sp,
                fontFamily = SfDisplay,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                lineHeight = 20.sp
            )
            Text(
                text = "₦${balance}",
                fontWeight = FontWeight.Bold
            )
        }
    }


}

@Composable
fun TransactionCard(
    transaction: Transaction,
    onDelete:()->Unit
){

    Card {
        Row(Modifier.fillMaxWidth()) {
            Column(
                Modifier.
                    weight(1f),
               horizontalAlignment = Alignment.Start,
            ){
                Row(
                    Modifier
                        .padding(10.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ){


                    Text(
                        text = "Category: ",
                        fontFamily = SfDisplay,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 16.sp,
                        color = Color.White
                    )

                    Text(
                        text = transaction.category.name,
                        fontFamily = SfDisplay,
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        color = Color.White
                    )

                }
                HorizontalDivider(
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.primary
                )

                Row(
                    Modifier
                    .padding(10.dp)
                    .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Date: ",
                        fontSize = 16.sp,
                        fontFamily = SfDisplay,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                        lineHeight = 20.sp
                    )

                    Text(
                        text = transaction.date,
                        fontSize = 14.sp,
                        fontFamily = SfDisplay,
                        fontWeight = FontWeight.Medium,
                        color = Color.White,
                        lineHeight = 20.sp
                    )
                }

                HorizontalDivider(
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.primary
                )
                Row(
                    Modifier
                       .padding(10.dp)
                      .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start,
                     verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Amount: ",
                        fontSize = 16.sp,
                        fontFamily = SfDisplay,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                        lineHeight = 20.sp
                    )
                    Text(
                        text = transaction.amount.toString(),
                        fontSize = 14.sp,
                        fontFamily = SfDisplay,
                        fontWeight = FontWeight.Medium,
                        color = Color.White,
                        lineHeight = 20.sp

                    )
                }

            }

            IconButton(
                onClick = {onDelete.invoke()}
            ) {
                Image(
                    painter = painterResource(R.drawable.baseline_delete_24),
                    contentDescription = "delete",
                    alignment=Alignment.BottomCenter
                )
            }

    }
    }
}


@Composable
fun VoiceFab(
    isListening: Boolean,
    onClick: () -> Unit
) {
    val scale by animateFloatAsState(
        targetValue = if (isListening) 1.2f else 1f,
        animationSpec = repeatable(
            iterations = if (isListening) Int.MAX_VALUE else 1,
            animation = tween(500),
            repeatMode = RepeatMode.Reverse
        ),
        label = "micScale"
    )

    FloatingActionButton(
        onClick = onClick,
        containerColor = if (isListening)
            Color(0xFFE53935) else MaterialTheme.colorScheme.primary,
        modifier = Modifier.scale(scale)
    ) {
        Icon(
            imageVector = if (isListening)
                Icons.Default.Close else Icons.Default.Call,
            contentDescription = if (isListening) "Stop" else "Voice input",
            tint = Color.White
        )
    }
}
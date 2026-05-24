package com.example.mintly.presentation.AddPage

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.TextField
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.mintly.R
import com.example.mintly.presentation.homePackage.HomeUiEvent
import com.example.mintly.room.TransactionAccount
import com.example.mintly.room.TransactionCategory
import com.example.mintly.ui.theme.SfDisplay
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun AddTransactionScreen(
    state: AddPageUiState,
    event: (AddPageUiEvent) -> Unit,
    navController: NavController,
) {
    var showNumPad by remember { mutableStateOf(false) }
    var showCategorySheet by remember { mutableStateOf(false) }
    var showAccountSheet by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }

    val pagerState = rememberPagerState(pageCount = { 2 })
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(pagerState.currentPage) {
        event(AddPageUiEvent.OnIsIncomeChanged((pagerState.currentPage == 0)))
    }

    Scaffold(
        topBar = {

            TopAppBar(
                title = {
                    Text(
                        "Add Transaction",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 18.sp,
                        textAlign = TextAlign.Start,
                        fontFamily = SfDisplay,
                        fontWeight = FontWeight.Medium
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
//            .padding(horizontal = 10.dp)
//            .background(colorResource(R.color.white)),
                    .background(MaterialTheme.colorScheme.background)
                    .padding(horizontal = 6.dp),
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.navigateUp()
//                    navController.popBackStack()
                        },
                        modifier = Modifier.size(26.dp)
                    ) {
                        Icon(
                            Icons.AutoMirrored.Outlined.ArrowBack,
                            "backIcon",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )


        }
    ) { padding ->

        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            TabRow(
                selectedTabIndex = pagerState.currentPage,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        Modifier.tabIndicatorOffset(
                            tabPositions[pagerState.currentPage]
                        ),
                        color = if (pagerState.currentPage == 0)
                            Color(0xFF4CAF50) else Color(0xFFE53935)
                    )
                }
            ) {
                Tab(
                    selected = pagerState.currentPage == 0,
                    onClick = {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(0)
                        }
                    },
                    text = {
                        Text(
                            text = "Income",
                            fontFamily = SfDisplay,
                            fontWeight = FontWeight.SemiBold,
                            color = if (pagerState.currentPage == 0)
                                Color(0xFF4CAF50)
                            else
                                MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                )
                Tab(
                    selected = pagerState.currentPage == 1,
                    onClick = {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(1)
                        }
                    },
                    text = {
                        Text(
                            text = "Expense",
                            fontFamily = SfDisplay,
                            fontWeight = FontWeight.SemiBold,
                            color = if (pagerState.currentPage == 1)
                                Color(0xFFE53935)
                            else
                                MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                )
            }

            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f)
            ) {
                TransactionFields(
                    state = state,
                    event = event,
                    onAmountClick = { showNumPad = true },
                    onCategoryClick = { showCategorySheet = true },
                    onAccountClick = { showAccountSheet = true },
                    onDateClick = { showDatePicker = true },
                    onSave = {
                        event(AddPageUiEvent.OnSaveTransaction)
                        navController.popBackStack()
                    }
                )
            }
        }
    }

    if (showNumPad) {
        ModalBottomSheet(onDismissRequest = { showNumPad = false }) {
            NumPad(
                currentValue = state.amount,
                onValueChange = { event(AddPageUiEvent.OnAmountChanged(it)) },
                onDone = { showNumPad = false }
            )
        }
    }

    if (showCategorySheet) {
        ModalBottomSheet(onDismissRequest = { showCategorySheet = false }) {
            PickerSheet(
                title = "Select Category",
                items = TransactionCategory.entries.map { it.name },
                selected = state.category.name,
                onSelected = {
                    event(AddPageUiEvent.OnCategoryChanged(TransactionCategory.valueOf(it)))
                    showCategorySheet = false
                }
            )
        }
    }

    if (showAccountSheet) {
        ModalBottomSheet(onDismissRequest = { showAccountSheet = false }) {
            PickerSheet(
                title = "Select Account",
                items = TransactionAccount.entries
                    .filter { it != TransactionAccount.Add }
                    .map { it.name },
                selected = state.account.name,
                onSelected = {
                    event(AddPageUiEvent.OnAccountChanged(TransactionAccount.valueOf(it)))
                    showAccountSheet = false
                }
            )
        }
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = System.currentTimeMillis()
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        val formatted = Instant
                            .ofEpochMilli(millis)
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate()
                            .toString()
                        event(AddPageUiEvent.OnDateChanged(formatted))
                    }
                    showDatePicker = false
                }) {
                    Text("OK", fontFamily = SfDisplay)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel", fontFamily = SfDisplay)
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

@Composable
fun TransactionFields(
    state: AddPageUiState,
    event: (AddPageUiEvent) -> Unit,
    onAmountClick: () -> Unit,
    onCategoryClick: () -> Unit,
    onAccountClick: () -> Unit,
    onDateClick: () -> Unit,
    onSave: () -> Unit
) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {

        Spacer(Modifier.height(16.dp))

        AmountDisplay(
            amount = state.amount,
            isIncome = state.isIncome,
            onClick = onAmountClick
        )

        Spacer(Modifier.height(8.dp))

        FieldRow(
            label = stringResource(R.string.date),
            value = state.date,
            onClick = onDateClick
        )

        FieldRow(
            label = stringResource(R.string.category),
            value = state.category.name,
            onClick = onCategoryClick
        )

        FieldRow(
            label = stringResource(R.string.account),
            value = state.account.name,
            onClick = onAccountClick
        )

        Row(
            Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.note),
                fontSize = 16.sp,
                fontFamily = SfDisplay,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.weight(1f))
            TextField(
                value = state.note,
                onValueChange = {event(AddPageUiEvent.OnNoteChanged(it)) },
                placeholder = {
                    Text(
                        text = "Optional",
                        Modifier.fillMaxWidth(),
                        fontFamily = SfDisplay,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.End,
                    )
                },
                textStyle = TextStyle(
                    fontSize = 14.sp,
                    fontFamily = SfDisplay,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.End,
                    color= Color.White
                ),
                colors = TextFieldDefaults.textFieldColors(
                    cursorColor = Color.White,

//                    unfocusedContainerColor = Color.Transparent,
//                    focusedContainerColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent
                ),
                maxLines = 1
            )
        }
        HorizontalDivider()

        Spacer(Modifier.weight(1f))

        Button(
            onClick = onSave,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            enabled = state.amount.isNotEmpty(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "Save Transaction",
                fontFamily = SfDisplay,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )
        }

        Spacer(Modifier.height(16.dp))
    }
}


@Composable
fun FieldRow(
    label: String,
    value: String,
    onClick: () -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontFamily = SfDisplay,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.primary
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = value,
                fontFamily = SfDisplay,
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Icon(
                Icons.Default.KeyboardArrowRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
    HorizontalDivider()
}

@Composable
fun PickerSheet(
    title: String,
    items: List<String>,
    selected: String,
    onSelected: (String) -> Unit
) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = title,
            fontFamily = SfDisplay,
            fontWeight = FontWeight.SemiBold,
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(items) { item ->
                Box(
                    Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(
                            if (item == selected)
                                MaterialTheme.colorScheme.primary
                            else
                                MaterialTheme.colorScheme.surfaceVariant
                        )
                        .clickable { onSelected(item) }
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = item,
                        fontFamily = SfDisplay,
                        fontWeight = FontWeight.Medium,
                        fontSize = 13.sp,
                        color = if (item == selected) Color.White
                        else MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
        Spacer(Modifier.height(32.dp))
    }
}

@Composable
fun NumPad(
    currentValue: String,
    onValueChange: (String) -> Unit,
    onDone: () -> Unit
) {
    val buttons = listOf(
        "1", "2", "3",
        "4", "5", "6",
        "7", "8", "9",
        ".", "0", "⌫"
    )

    Column(
        Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "₦ ${if (currentValue.isEmpty()) "0.00" else currentValue}",
            fontFamily = SfDisplay,
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(Modifier.height(16.dp))

        buttons.chunked(3).forEach { row ->
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                row.forEach { label ->
                    Box(
                        Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .clickable {
                                when (label) {
                                    "⌫" -> {
                                        if (currentValue.isNotEmpty())
                                            onValueChange(currentValue.dropLast(1))
                                    }

                                    "." -> {
                                        if (!currentValue.contains("."))
                                            onValueChange("$currentValue.")
                                    }

                                    else -> {
                                        // prevent multiple leading zeros
                                        if (currentValue == "0") {
                                            onValueChange(label)
                                        } else {
                                            onValueChange("$currentValue$label")
                                        }
                                    }
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = label,
                            fontFamily = SfDisplay,
                            fontWeight = FontWeight.Medium,
                            fontSize = 24.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
            Spacer(Modifier.height(4.dp))
        }

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = onDone,
            Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "Done",
                fontFamily = SfDisplay,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )
        }

        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun AmountDisplay(
    amount: String,
    isIncome: Boolean,
    onClick: () -> Unit
) {
    Box(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.onPrimary)
            .clickable { onClick() }
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "₦ ${if (amount.isEmpty()) "0.00" else amount}",
            fontFamily = SfDisplay,
            fontWeight = FontWeight.Bold,
            fontSize = 36.sp,
            color = if (isIncome) Color(0xFF4CAF50) else Color(0xFFE53935)
        )
    }
}
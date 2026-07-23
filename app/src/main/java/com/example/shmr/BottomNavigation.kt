package com.example.shmr

import android.annotation.SuppressLint
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.shmr.domain.models.MockData
import com.example.shmr.ui.theme.LocalNavColors
import androidx.compose.material3.*
import androidx.compose.ui.unit.Dp
import androidx.navigation.compose.*
import com.example.shmr.presentation.accounts.AccountScreen
import com.example.shmr.presentation.analytics.AnalyticsScreen
import com.example.shmr.presentation.expenses.ExpenseScreen
import com.example.shmr.presentation.incomes.IncomeScreen


sealed class BottomNavigation(val title: String, val icon: Int, val route: String,  ) {
    object Expenses: BottomNavigation("Расходы", R.drawable.ic_vector, "expenses_route")
    object Income: BottomNavigation("Доходы", R.drawable.ic_income, "income_route")
    object Account: BottomNavigation("Счета", R.drawable.ic_person, "account_route")
    object Analytic:BottomNavigation("Аналитика",R.drawable.ic_analytics, "analytic")
    //object AddScreen:bottomNavigation("Добавить", Icons.Default.Add, "Добавить")
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun AppNavigation(){
    val listItems = listOf(
        BottomNavigation.Expenses,
        BottomNavigation.Income,
        BottomNavigation.Account
    )
    val navController: NavHostController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val navColors = LocalNavColors.current
    val shouldShowBottomBar = currentRoute in listItems.map { it.route }
    Scaffold(
        bottomBar = {
            if (shouldShowBottomBar) {
                Surface(
                    tonalElevation = 0.dp,
                    border = BorderStroke(
                        width = 1.dp,
                        color = Color(0xFFC4C7C5)
                    )
                ) {
                    NavigationBar(
                        containerColor = Color(0xFFF3EDF7),
                    ) {
                        listItems.forEach { item ->
                            NavigationBarItem(
                                selected = currentRoute == item.route,
                                colors =  NavigationBarItemDefaults.colors(
                                    indicatorColor = Color(0xFFE8DEF8),
                                    selectedIconColor = navColors.selectedColor,
                                    unselectedIconColor = navColors.unselectedColor,
                                    selectedTextColor= navColors.selectedColor,
                                    unselectedTextColor= navColors.unselectedColor,
                                ),
                                onClick = {
                                    navController.navigate(item.route) {
                                        popUpTo(navController.graph.startDestinationId) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {Icon(
                                    painter = painterResource(id = item.icon),
                                    contentDescription = item.title
                                )
                                },
                                label = { Text(item.title, ) },
                            )

                        }
                    }
                }
            }
        },
        floatingActionButton = {
            val fabDescription = when (currentRoute) {
                BottomNavigation.Expenses.route -> "Добавить расход"
                BottomNavigation.Income.route -> "Добавить доход"
                BottomNavigation.Account.route -> "Добавить счет"
                else -> null
            }

            if (fabDescription != null) {
                FloatingActionButton(
                    modifier = Modifier.size(56.dp),
                    containerColor = Color(0xFFEADDFF),
                    onClick = {},
                    shape = RoundedCornerShape(16.dp),
                    elevation = FloatingActionButtonDefaults.elevation(
                        defaultElevation = 4.dp,
                        pressedElevation = 8.dp
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = fabDescription,
                        modifier = Modifier.size(24.dp),
                        tint = Color(0xFF21005D)
                    )
                }
            }
        }


    )
    {innerPadding ->
        NavHost(navController = navController,
            startDestination =BottomNavigation.Expenses.route,
        ){
            composable(BottomNavigation.Expenses.route) {
                ExpenseScreen(
                    onAnalyticsClick = {
                        navController.navigate(BottomNavigation.Analytic.route)
                    }
                )
            }
            composable(BottomNavigation.Income.route){
                IncomeScreen(
                    onAnalyticsClick = {
                        navController.navigate(BottomNavigation.Analytic.route)
                    }
                )
            }
            composable(BottomNavigation.Account.route){
                AccountScreen(
                    onAnalyticsClick = {
                        navController.navigate(BottomNavigation.Analytic.route)
                    }
                )
            }
            composable(BottomNavigation.Analytic.route) {
                AnalyticsScreen(
                    onBackClick = {
                        navController.popBackStack()                    }
                )
            }

        }
    }

}






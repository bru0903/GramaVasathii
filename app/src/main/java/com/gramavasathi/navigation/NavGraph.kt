package com.gramavasathi.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.gramavasathi.ui.screens.*
import com.gramavasathi.viewmodel.FarmViewModel

sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object Host    : Screen("host",    "Host Training", Icons.Outlined.Home)
    object Farms   : Screen("farms",   "Farm Stays",    Icons.Outlined.Park)
    object Booking : Screen("booking", "Booking",       Icons.Outlined.CalendarMonth)
    object Culture : Screen("culture", "Culture Guide", Icons.Outlined.Explore)
}

val bottomNavScreens = listOf(Screen.Host, Screen.Farms, Screen.Booking, Screen.Culture)

@Composable
fun GramaVasathiNavGraph() {
    val navController = rememberNavController()
    val viewModel: FarmViewModel = viewModel()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = com.gramavasathi.ui.theme.GramaColors.Earth
            ) {
                bottomNavScreens.forEach { screen ->
                    NavigationBarItem(
                        selected = currentRoute == screen.route,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(screen.icon, contentDescription = screen.label) },
                        label = { Text(screen.label, style = MaterialTheme.typography.labelSmall) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor   = com.gramavasathi.ui.theme.GramaColors.ClayLight,
                            selectedTextColor   = com.gramavasathi.ui.theme.GramaColors.ClayLight,
                            unselectedIconColor = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.5f),
                            unselectedTextColor = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.5f),
                            indicatorColor      = com.gramavasathi.ui.theme.GramaColors.EarthLight
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController    = navController,
            startDestination = Screen.Host.route,
            modifier         = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Host.route)    { HostTrainingScreen(viewModel) }
            composable(Screen.Farms.route)   {
                FarmStaysScreen(viewModel) { farm ->
                    viewModel.selectFarm(farm)
                    navController.navigate(Screen.Booking.route)
                }
            }
            composable(Screen.Booking.route) { BookingScreen(viewModel) }
            composable(Screen.Culture.route) { CultureGuideScreen() }
        }
    }
}

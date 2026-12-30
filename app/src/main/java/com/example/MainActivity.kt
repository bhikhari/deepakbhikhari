package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.ServiceId
import com.example.ui.BhikhariJiViewModel
import com.example.ui.components.QuickMenuSheet
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.DonateScreen
import com.example.ui.screens.GalleryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ImpactAboutScreen
import com.example.ui.screens.ServiceDetailScreen
import com.example.ui.screens.VolunteerScreen
import com.example.ui.theme.BhikhariJiTheme
import com.example.ui.theme.CardWhite
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.ForestGreenDark
import com.example.ui.theme.OffWhiteBg
import com.example.ui.theme.SoftSageSurface
import com.example.ui.theme.TextSecondary

object Routes {
    const val HOME = "home"
    const val DONATE = "donate"
    const val CONTACT = "contact"
    const val GALLERY = "gallery"
    const val IMPACT = "impact"
    const val VOLUNTEER = "volunteer"
    const val SERVICE = "service/{serviceId}"

    fun serviceRoute(id: ServiceId) = "service/${id.key}"
}

private data class BottomNavTab(
    val route: String,
    val labelHi: String,
    val labelEn: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
)

private val bottomTabs = listOf(
    BottomNavTab(
        route = Routes.HOME,
        labelHi = "Home",
        labelEn = "Home",
        selectedIcon = Icons.Rounded.Home,
        unselectedIcon = Icons.Outlined.Home,
        testTag = "nav_home",
    ),
    BottomNavTab(
        route = Routes.DONATE,
        labelHi = "Donate",
        labelEn = "Donate",
        selectedIcon = Icons.Rounded.Favorite,
        unselectedIcon = Icons.Outlined.FavoriteBorder,
        testTag = "nav_donate",
    ),
    BottomNavTab(
        route = Routes.CONTACT,
        labelHi = "Contact",
        labelEn = "Contact",
        selectedIcon = Icons.Rounded.Call,
        unselectedIcon = Icons.Outlined.Call,
        testTag = "nav_contact",
    ),
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BhikhariJiTheme {
                BhikhariJiApp()
            }
        }
    }
}

@Composable
private fun BhikhariJiApp(
    viewModel: BhikhariJiViewModel = viewModel(),
) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val currentRoute = currentDestination?.route
    var showMenuSheet by remember { mutableStateOf(false) }

    val isTopLevelTab = currentRoute == Routes.HOME || currentRoute == Routes.DONATE || currentRoute == Routes.CONTACT

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(OffWhiteBg)
    ) {
        val useRail = maxWidth >= 840.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = OffWhiteBg,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                if (!useRail && isTopLevelTab) {
                    NavigationBar(
                        containerColor = CardWhite,
                        tonalElevation = 6.dp,
                        windowInsets = WindowInsets.navigationBars,
                    ) {
                        bottomTabs.forEach { tab ->
                            val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navController.navigateSingleTop(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = if (uiState.isHindi) tab.labelHi else tab.labelEn,
                                    )
                                },
                                label = {
                                    Text(
                                        text = if (uiState.isHindi) tab.labelHi else tab.labelEn,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = ForestGreenDark,
                                    selectedTextColor = ForestGreenDark,
                                    indicatorColor = SoftSageSurface,
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary,
                                ),
                                modifier = Modifier.testTag(tab.testTag),
                            )
                        }
                    }
                }
            },
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                if (useRail && isTopLevelTab) {
                    NavigationRail(
                        containerColor = CardWhite,
                        contentColor = ForestGreenDark,
                    ) {
                        bottomTabs.forEach { tab ->
                            val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navController.navigateSingleTop(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = if (uiState.isHindi) tab.labelHi else tab.labelEn,
                                    )
                                },
                                label = {
                                    Text(
                                        text = if (uiState.isHindi) tab.labelHi else tab.labelEn,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = ForestGreenDark,
                                    selectedTextColor = ForestGreenDark,
                                    indicatorColor = SoftSageSurface,
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary,
                                ),
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter,
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = Routes.HOME,
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 720.dp),
                    ) {
                        composable(Routes.HOME) {
                            HomeScreen(
                                isHindi = uiState.isHindi,
                                onToggleLanguage = viewModel::toggleLanguage,
                                onOpenMenu = { showMenuSheet = true },
                                onNavigateService = { id ->
                                    navController.navigate(Routes.serviceRoute(id))
                                },
                                onNavigateGallery = {
                                    viewModel.setGalleryFilter("all")
                                    navController.navigate(Routes.GALLERY)
                                },
                                onNavigateImpact = { navController.navigate(Routes.IMPACT) },
                                onNavigateDonate = { causeKey ->
                                    causeKey?.let { viewModel.setDonationCause(it) }
                                    navController.navigateSingleTop(Routes.DONATE)
                                },
                                onNavigateVolunteer = { navController.navigate(Routes.VOLUNTEER) },
                                onNavigateContact = { navController.navigateSingleTop(Routes.CONTACT) },
                            )
                        }

                        composable(Routes.DONATE) {
                            DonateScreen(
                                isHindi = uiState.isHindi,
                                showBackButton = false,
                                selectedCauseKey = uiState.selectedCauseKey,
                                selectedAmount = uiState.selectedDonationAmount,
                                selectedPaymentMethod = uiState.selectedPaymentMethod,
                                donationRecords = uiState.donationRecords,
                                onToggleLanguage = viewModel::toggleLanguage,
                                onOpenMenu = { showMenuSheet = true },
                                onBack = { navController.navigateSingleTop(Routes.HOME) },
                                onSelectCause = viewModel::setDonationCause,
                                onSelectAmount = viewModel::setDonationAmount,
                                onSelectPaymentMethod = viewModel::setPaymentMethod,
                                onRecordDonation = viewModel::recordDonation,
                            )
                        }

                        composable(Routes.CONTACT) {
                            ContactScreen(
                                isHindi = uiState.isHindi,
                                showBackButton = false,
                                contactMessages = uiState.contactMessages,
                                onToggleLanguage = viewModel::toggleLanguage,
                                onOpenMenu = { showMenuSheet = true },
                                onBack = { navController.navigateSingleTop(Routes.HOME) },
                                onSubmitMessage = viewModel::submitContactMessage,
                            )
                        }

                        composable(
                            route = Routes.SERVICE,
                            arguments = listOf(navArgument("serviceId") { type = NavType.StringType }),
                        ) { entry ->
                            val key = entry.arguments?.getString("serviceId")
                            val serviceId = ServiceId.entries.firstOrNull { it.key == key } ?: ServiceId.DIVYANG
                            ServiceDetailScreen(
                                serviceId = serviceId,
                                isHindi = uiState.isHindi,
                                onToggleLanguage = viewModel::toggleLanguage,
                                onBack = { navController.popBackStack() },
                                onDonateForCause = { causeKey ->
                                    viewModel.setDonationCause(causeKey)
                                    navController.navigateSingleTop(Routes.DONATE)
                                },
                                onBecomeVolunteer = { navController.navigate(Routes.VOLUNTEER) },
                                onOpenGallery = { filterKey ->
                                    viewModel.setGalleryFilter(filterKey)
                                    navController.navigate(Routes.GALLERY)
                                },
                            )
                        }

                        composable(Routes.GALLERY) {
                            GalleryScreen(
                                selectedFilter = uiState.selectedGalleryFilter,
                                isHindi = uiState.isHindi,
                                onSelectFilter = viewModel::setGalleryFilter,
                                onToggleLanguage = viewModel::toggleLanguage,
                                onBack = { navController.popBackStack() },
                            )
                        }

                        composable(Routes.IMPACT) {
                            ImpactAboutScreen(
                                isHindi = uiState.isHindi,
                                onToggleLanguage = viewModel::toggleLanguage,
                                onBack = { navController.popBackStack() },
                                onNavigateDonate = { navController.navigateSingleTop(Routes.DONATE) },
                                onNavigateVolunteer = { navController.navigate(Routes.VOLUNTEER) },
                            )
                        }

                        composable(Routes.VOLUNTEER) {
                            VolunteerScreen(
                                isHindi = uiState.isHindi,
                                volunteerRecords = uiState.volunteerRecords,
                                onToggleLanguage = viewModel::toggleLanguage,
                                onBack = { navController.popBackStack() },
                                onRegisterVolunteer = viewModel::registerVolunteer,
                            )
                        }
                    }
                }
            }
        }
    }

    if (showMenuSheet) {
        QuickMenuSheet(
            isHindi = uiState.isHindi,
            onDismiss = { showMenuSheet = false },
            onNavigateHome = { navController.navigateSingleTop(Routes.HOME) },
            onNavigateAbout = { navController.navigate(Routes.IMPACT) },
            onNavigateService = { id -> navController.navigate(Routes.serviceRoute(id)) },
            onNavigateGallery = {
                viewModel.setGalleryFilter("all")
                navController.navigate(Routes.GALLERY)
            },
            onNavigateDonate = { navController.navigateSingleTop(Routes.DONATE) },
            onNavigateVolunteer = { navController.navigate(Routes.VOLUNTEER) },
            onNavigateContact = { navController.navigateSingleTop(Routes.CONTACT) },
        )
    }
}

private fun NavHostController.navigateSingleTop(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

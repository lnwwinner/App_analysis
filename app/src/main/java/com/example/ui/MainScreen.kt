package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.R
import com.example.ui.dashboard.DashboardScreen
import com.example.ui.theme.*
import kotlinx.coroutines.launch

sealed class Screen(val route: String, val titleResId: Int, val icon: String, val subItems: List<String>) {
    object Dashboard : Screen("dashboard", R.string.nav_item_dashboard, "📊", listOf("Project Overview", "Build Status", "AI Suggestions", "Risk Score", "Project Health"))
    object ProjectExplorer : Screen("project_explorer", R.string.nav_item_explorer, "📁", listOf("Source Code", "Assets", "Resources", "Libraries", "Manifest", "Gradle"))
    object Architecture : Screen("architecture", R.string.nav_item_architecture, "🏗️", listOf("Layer Analysis", "Module Diagram", "Dependency Graph", "Call Graph", "Data Flow"))
    object AIInspector : Screen("ai_inspector", R.string.nav_item_ai_inspector, "🤖", listOf("Code Review", "Architecture Review", "Security Review", "Performance Review", "UX Review", "Refactoring Suggestions"))
    object SecurityCenter : Screen("security_center", R.string.nav_item_security, "🛡️", listOf("Permissions", "API Keys", "Secrets Scan", "Encryption Check", "SSL Check", "OWASP Report"))
    object Performance : Screen("performance", R.string.nav_item_performance, "⚡", listOf("Startup Time", "Memory Usage", "CPU Usage", "Battery Usage", "APK Size", "Resource Optimization"))
    object CodeQuality : Screen("code_quality", R.string.nav_item_code_quality, "✨", listOf("Dead Code", "Duplicate Code", "Complexity", "SOLID", "Clean Architecture", "Technical Debt"))
    object Repository : Screen("repository", R.string.nav_item_repository, "📦", listOf("Git Status", "Commit Review", "Branch Manager", "Release Notes", "Changelog Generator"))
    object AIChat : Screen("ai_chat", R.string.nav_item_ai_chat, "💬", listOf("Ask about Project", "Explain Code", "Improve Function", "Debug", "Generate Documentation"))
    object Reports : Screen("reports", R.string.nav_item_reports, "📄", listOf("PDF", "Markdown", "HTML", "JSON", "Export"))
}

val items = listOf(
    Screen.Dashboard,
    Screen.ProjectExplorer,
    Screen.Architecture,
    Screen.AIInspector,
    Screen.SecurityCenter,
    Screen.Performance,
    Screen.CodeQuality,
    Screen.Repository,
    Screen.AIChat,
    Screen.Reports
)

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        modifier = modifier,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Color.White,
                drawerContentColor = Slate900,
            ) {
                Spacer(Modifier.height(12.dp))
                Text(
                    "AI Studio",
                    modifier = Modifier.padding(16.dp),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppPrimary
                )
                HorizontalDivider(color = Slate200)
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                LazyColumn {
                    items(items) { item ->
                        NavigationDrawerItem(
                            icon = { Text(item.icon, fontSize = 20.sp) },
                            label = { Text(stringResource(item.titleResId), fontWeight = FontWeight.Medium) },
                            selected = currentRoute == item.route,
                            onClick = {
                                navController.navigate(item.route) {
                                    navController.graph.startDestinationRoute?.let { route ->
                                        popUpTo(route) {
                                            saveState = true
                                        }
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                                scope.launch { drawerState.close() }
                            },
                            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
                            colors = NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = AppPrimaryContainer,
                                unselectedContainerColor = Color.Transparent,
                                selectedTextColor = AppOnPrimaryContainer,
                                unselectedTextColor = Slate900
                            )
                        )
                    }
                }
            }
        }
    ) {
        NavHost(navController, startDestination = Screen.Dashboard.route) {
            composable(Screen.Dashboard.route) { 
                DashboardScreen(
                    onOpenDrawer = { scope.launch { drawerState.open() } }
                ) 
            }
            composable(Screen.ProjectExplorer.route) { GenericModuleScreen(Screen.ProjectExplorer, onOpenDrawer = { scope.launch { drawerState.open() } }) }
            composable(Screen.Architecture.route) { GenericModuleScreen(Screen.Architecture, onOpenDrawer = { scope.launch { drawerState.open() } }) }
            composable(Screen.AIInspector.route) { GenericModuleScreen(Screen.AIInspector, onOpenDrawer = { scope.launch { drawerState.open() } }) }
            composable(Screen.SecurityCenter.route) { GenericModuleScreen(Screen.SecurityCenter, onOpenDrawer = { scope.launch { drawerState.open() } }) }
            composable(Screen.Performance.route) { GenericModuleScreen(Screen.Performance, onOpenDrawer = { scope.launch { drawerState.open() } }) }
            composable(Screen.CodeQuality.route) { GenericModuleScreen(Screen.CodeQuality, onOpenDrawer = { scope.launch { drawerState.open() } }) }
            composable(Screen.Repository.route) { GenericModuleScreen(Screen.Repository, onOpenDrawer = { scope.launch { drawerState.open() } }) }
            composable(Screen.AIChat.route) { GenericModuleScreen(Screen.AIChat, onOpenDrawer = { scope.launch { drawerState.open() } }) }
            composable(Screen.Reports.route) { GenericModuleScreen(Screen.Reports, onOpenDrawer = { scope.launch { drawerState.open() } }) }
        }
    }
}

@Composable
fun GenericModuleScreen(screen: Screen, onOpenDrawer: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
    ) {
        TopBarGeneric(title = stringResource(screen.titleResId), onOpenDrawer = onOpenDrawer)
        
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(screen.subItems) { subItem ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(AppPrimaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("📄", fontSize = 16.sp)
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = subItem,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Slate900
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TopBarGeneric(title: String, onOpenDrawer: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(Color.White)
            .shadow(elevation = 1.dp)
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onOpenDrawer) {
            Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Slate900)
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Slate900
        )
    }
}

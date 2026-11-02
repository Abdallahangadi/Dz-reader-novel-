package com.example.dzreadernovel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import com.example.dzreadernovel.ui.screens.*
import com.example.dzreadernovel.ui.theme.DZReaderNovelTheme
import com.example.dzreadernovel.viewmodel.NovelViewModel

enum class MainTab(
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    LIBRARY("Library", Icons.Filled.AutoStories, Icons.Outlined.AutoStories),
    EXPLORE("Explore", Icons.Filled.Explore, Icons.Outlined.Explore),
    HISTORY("History", Icons.Filled.History, Icons.Outlined.History),
    SETTINGS("Settings", Icons.Filled.Settings, Icons.Outlined.Settings)
}

sealed class Screen {
    data object Tabs : Screen()
    data class NovelDetail(val novelId: String) : Screen()
    data class Reader(val novelId: String, val chapterId: String) : Screen()
}

class MainActivity : ComponentActivity() {

    private val viewModel: NovelViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            DZReaderNovelTheme {
                var currentTab by remember { mutableStateOf(MainTab.LIBRARY) }
                var currentScreen by remember { mutableStateOf<Screen>(Screen.Tabs) }

                // System Back button handling
                BackHandler(enabled = currentScreen !is Screen.Tabs) {
                    when (val screen = currentScreen) {
                        is Screen.Reader -> {
                            currentScreen = Screen.NovelDetail(screen.novelId)
                        }
                        is Screen.NovelDetail -> {
                            currentScreen = Screen.Tabs
                        }
                        Screen.Tabs -> {
                            // exit app
                        }
                    }
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    when (val screen = currentScreen) {
                        is Screen.Tabs -> {
                            Scaffold(
                                bottomBar = {
                                    NavigationBar(
                                        containerColor = MaterialTheme.colorScheme.surface,
                                        modifier = Modifier.testTag("main_navigation_bar")
                                    ) {
                                        MainTab.values().forEach { tab ->
                                            val isSelected = currentTab == tab
                                            NavigationBarItem(
                                                selected = isSelected,
                                                onClick = { currentTab = tab },
                                                icon = {
                                                    Icon(
                                                        imageVector = if (isSelected) tab.selectedIcon else tab.unselectedIcon,
                                                        contentDescription = tab.title
                                                    )
                                                },
                                                label = { Text(tab.title) },
                                                modifier = Modifier.testTag("nav_item_${tab.name.lowercase()}")
                                            )
                                        }
                                    }
                                }
                            ) { innerPadding ->
                                when (currentTab) {
                                    MainTab.LIBRARY -> LibraryScreen(
                                        viewModel = viewModel,
                                        onNovelClick = { novelId ->
                                            currentScreen = Screen.NovelDetail(novelId)
                                        },
                                        modifier = Modifier.padding(innerPadding)
                                    )
                                    MainTab.EXPLORE -> ExploreScreen(
                                        viewModel = viewModel,
                                        onNovelClick = { novelId ->
                                            currentScreen = Screen.NovelDetail(novelId)
                                        },
                                        modifier = Modifier.padding(innerPadding)
                                    )
                                    MainTab.HISTORY -> HistoryScreen(
                                        viewModel = viewModel,
                                        onNovelClick = { novelId ->
                                            currentScreen = Screen.NovelDetail(novelId)
                                        },
                                        onReadChapter = { novelId, chapterId ->
                                            viewModel.openChapter(novelId, chapterId)
                                            currentScreen = Screen.Reader(novelId, chapterId)
                                        },
                                        modifier = Modifier.padding(innerPadding)
                                    )
                                    MainTab.SETTINGS -> SettingsScreen(
                                        viewModel = viewModel,
                                        modifier = Modifier.padding(innerPadding)
                                    )
                                }
                            }
                        }

                        is Screen.NovelDetail -> {
                            NovelDetailScreen(
                                novelId = screen.novelId,
                                viewModel = viewModel,
                                onBack = { currentScreen = Screen.Tabs },
                                onReadChapter = { novelId, chapterId ->
                                    viewModel.openChapter(novelId, chapterId)
                                    currentScreen = Screen.Reader(novelId, chapterId)
                                }
                            )
                        }

                        is Screen.Reader -> {
                            ReaderScreen(
                                novelId = screen.novelId,
                                chapterId = screen.chapterId,
                                viewModel = viewModel,
                                onBack = {
                                    currentScreen = Screen.NovelDetail(screen.novelId)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

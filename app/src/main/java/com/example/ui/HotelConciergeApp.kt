package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.RoomService
import androidx.compose.material.icons.filled.Slideshow
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.RoomService
import androidx.compose.material.icons.outlined.Slideshow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.data.AppDestination
import com.example.ui.components.AppearanceStudioBottomSheet
import com.example.ui.components.IosCupertinoBottomBar
import com.example.ui.components.IosCupertinoTopHeader
import com.example.ui.components.PlatformAndThemeQuickBar
import com.example.ui.components.WebsiteBrowserHeader
import com.example.ui.components.WebsiteFooterBar
import com.example.ui.screens.ConciergeChatScreen
import com.example.ui.screens.GuestDemoScreen
import com.example.ui.screens.ShowcaseScreen
import com.example.ui.theme.AureliaConciergeTheme
import com.example.ui.theme.UiPlatformMode

private data class NavItemSpec(
    val destination: AppDestination,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val navItems = listOf(
    NavItemSpec(
        destination = AppDestination.GUEST_DEMO,
        labelRes = R.string.nav_guest_demo,
        selectedIcon = Icons.Filled.Badge,
        unselectedIcon = Icons.Outlined.Badge,
        testTag = "nav_guest_demo"
    ),
    NavItemSpec(
        destination = AppDestination.CONCIERGE,
        labelRes = R.string.nav_concierge,
        selectedIcon = Icons.Filled.RoomService,
        unselectedIcon = Icons.Outlined.RoomService,
        testTag = "nav_concierge"
    ),
    NavItemSpec(
        destination = AppDestination.SHOWCASE,
        labelRes = R.string.nav_showcase,
        selectedIcon = Icons.Filled.Slideshow,
        unselectedIcon = Icons.Outlined.Slideshow,
        testTag = "nav_showcase"
    )
)

@Composable
fun HotelConciergeApp(
    viewModel: ConciergeViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    BackHandler(enabled = uiState.selectedTab != AppDestination.GUEST_DEMO) {
        viewModel.selectTab(AppDestination.GUEST_DEMO)
    }

    AureliaConciergeTheme(
        palette = uiState.activePalette,
        platformMode = uiState.platformMode
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Persistent Top Mode & Multi-Color Bar (respects status bar insets)
            PlatformAndThemeQuickBar(
                platformMode = uiState.platformMode,
                activePalette = uiState.activePalette,
                onSelectPlatformMode = viewModel::selectPlatformMode,
                onSelectPalette = viewModel::selectPalette,
                onOpenStudio = viewModel::openAppearanceSheet
            )

            when (uiState.platformMode) {
                UiPlatformMode.WEBSITE -> {
                    WebsiteModeShell(
                        uiState = uiState,
                        viewModel = viewModel,
                        modifier = Modifier.weight(1f)
                    )
                }

                UiPlatformMode.IOS -> {
                    IosModeShell(
                        uiState = uiState,
                        viewModel = viewModel,
                        modifier = Modifier.weight(1f)
                    )
                }

                UiPlatformMode.ANDROID -> {
                    AndroidModeShell(
                        uiState = uiState,
                        viewModel = viewModel,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        if (uiState.showAppearanceSheet) {
            AppearanceStudioBottomSheet(
                activePalette = uiState.activePalette,
                platformMode = uiState.platformMode,
                onSelectPalette = viewModel::selectPalette,
                onSelectPlatformMode = viewModel::selectPlatformMode,
                onDismiss = viewModel::dismissAppearanceSheet
            )
        }
    }
}

@Composable
private fun WebsiteModeShell(
    uiState: ConciergeUiState,
    viewModel: ConciergeViewModel,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        WebsiteBrowserHeader(
            selectedTab = uiState.selectedTab,
            onSelectTab = viewModel::selectTab
        )

        Box(
            contentAlignment = Alignment.TopCenter,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f))
                .padding(horizontal = 8.dp, vertical = 8.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth()
                    .widthIn(max = 820.dp)
                    .clip(MaterialTheme.shapes.large)
                    .background(MaterialTheme.colorScheme.background)
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.outlineVariant,
                        shape = MaterialTheme.shapes.large
                    )
            ) {
                ActiveTabContent(
                    uiState = uiState,
                    viewModel = viewModel,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }

        WebsiteFooterBar(paletteName = uiState.activePalette.displayName)
    }
}

@Composable
private fun IosModeShell(
    uiState: ConciergeUiState,
    viewModel: ConciergeViewModel,
    modifier: Modifier = Modifier
) {
    val iosTitle = when (uiState.selectedTab) {
        AppDestination.GUEST_DEMO -> stringResource(R.string.nav_guest_demo)
        AppDestination.CONCIERGE -> stringResource(R.string.app_name)
        AppDestination.SHOWCASE -> stringResource(R.string.nav_showcase)
    }

    val iosItems = navItems.map { item ->
        Triple(item.destination, item.labelRes, item.selectedIcon to item.unselectedIcon)
    }

    Column(modifier = modifier.fillMaxWidth()) {
        IosCupertinoTopHeader(
            title = iosTitle,
            onOpenColors = viewModel::openAppearanceSheet
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            ActiveTabContent(
                uiState = uiState,
                viewModel = viewModel,
                modifier = Modifier.fillMaxSize()
            )
        }

        IosCupertinoBottomBar(
            items = iosItems,
            selectedTab = uiState.selectedTab,
            onSelectTab = viewModel::selectTab
        )
    }
}

@Composable
private fun AndroidModeShell(
    uiState: ConciergeUiState,
    viewModel: ConciergeViewModel,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        val useNavigationRail = maxWidth >= 600.dp

        if (useNavigationRail) {
            Row(modifier = Modifier.fillMaxSize()) {
                NavigationRail(
                    containerColor = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.fillMaxHeight()
                ) {
                    navItems.forEach { item ->
                        val selected = uiState.selectedTab == item.destination
                        NavigationRailItem(
                            selected = selected,
                            onClick = { viewModel.selectTab(item.destination) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = stringResource(item.labelRes)
                                )
                            },
                            label = { Text(stringResource(item.labelRes)) },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer
                            ),
                            modifier = Modifier.testTag(item.testTag)
                        )
                    }
                }

                Box(
                    contentAlignment = Alignment.TopCenter,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                ) {
                    ActiveTabContent(
                        uiState = uiState,
                        viewModel = viewModel,
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 760.dp)
                    )
                }
            }
        } else {
            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                bottomBar = {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        windowInsets = WindowInsets.navigationBars,
                        tonalElevation = 3.dp
                    ) {
                        navItems.forEach { item ->
                            val selected = uiState.selectedTab == item.destination
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(item.destination) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = stringResource(item.labelRes)
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(item.labelRes),
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                ),
                                modifier = Modifier.testTag(item.testTag)
                            )
                        }
                    }
                }
            ) { innerPadding ->
                ActiveTabContent(
                    uiState = uiState,
                    viewModel = viewModel,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                )
            }
        }
    }
}

@Composable
private fun ActiveTabContent(
    uiState: ConciergeUiState,
    viewModel: ConciergeViewModel,
    modifier: Modifier = Modifier
) {
    when (uiState.selectedTab) {
        AppDestination.CONCIERGE -> ConciergeChatScreen(
            uiState = uiState,
            onDraftChange = viewModel::updateDraftInput,
            onSendDraft = viewModel::sendCurrentDraft,
            onQuickPromptClick = { prompt -> viewModel.sendUserMessage(prompt) },
            onResetDemo = viewModel::resetDemonstration,
            onOpenGuestProfile = { viewModel.selectTab(AppDestination.GUEST_DEMO) },
            onOpenShowcase = { viewModel.selectTab(AppDestination.SHOWCASE) },
            onNextDemoScenario = viewModel::advanceToNextDemoScenario,
            onExitPresenterMode = viewModel::exitPresenterMode,
            onRetryError = viewModel::retryLastFailedPrompt,
            onToggleAiAgentMode = viewModel::toggleAiAgentMode,
            onOpenAgentTasks = viewModel::openAgentTasksSheet,
            onDismissAgentTasks = viewModel::dismissAgentTasksSheet,
            onToggleTicketStatus = viewModel::toggleTicketStatus,
            modifier = modifier
        )

        AppDestination.GUEST_DEMO -> GuestDemoScreen(
            uiState = uiState,
            onSelectPersona = { id -> viewModel.selectPersona(id, navigateToChat = false) },
            onSelectTone = viewModel::selectTone,
            onStartChatAsGuest = { viewModel.selectTab(AppDestination.CONCIERGE) },
            onAskSampleQuestion = { question -> viewModel.askFromDirectory(question) },
            onOpenCustomizeDialog = viewModel::openCustomizeGuestDialog,
            onDismissCustomizeDialog = viewModel::dismissCustomizeGuestDialog,
            onSaveCustomGuest = viewModel::customizeActivePersona,
            modifier = modifier
        )

        AppDestination.SHOWCASE -> ShowcaseScreen(
            uiState = uiState,
            onStartGuidedDemo = viewModel::startGuidedClientDemo,
            onLaunchScenario = viewModel::runShowcaseScenario,
            onAskFromKnowledgeBase = viewModel::askFromDirectory,
            modifier = modifier
        )
    }
}

package com.fusheng.community

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.fusheng.community.data.model.UserProfile
import com.fusheng.community.data.repository.ApiAuthRepository
import com.fusheng.community.data.repository.ApiAssistantRepository
import com.fusheng.community.data.repository.ApiCommunityRepository
import com.fusheng.community.data.repository.ApiUserRepository
import com.fusheng.community.data.repository.FakeGuideRepository
import com.fusheng.community.data.repository.FakeVisitorRepository
import com.fusheng.community.navigation.AppDestination
import com.fusheng.community.ui.components.BottomNavigationBar
import com.fusheng.community.ui.screens.AppRepositories
import com.fusheng.community.ui.screens.ScreenContent

@Composable
fun FushengApp() {
    var currentUserProfile by remember { mutableStateOf<UserProfile?>(null) }
    val repositories = remember(currentUserProfile) {
        AppRepositories(
            community = ApiCommunityRepository(),
            guide = FakeGuideRepository(),
            assistant = ApiAssistantRepository(),
            user = ApiUserRepository(currentProfile = { currentUserProfile }),
            visitor = FakeVisitorRepository(),
            auth = ApiAuthRepository(),
            isLoggedIn = currentUserProfile != null
        )
    }
    var current by remember { mutableStateOf(AppDestination.Visitor) }
    var backStack by remember { mutableStateOf(emptyList<AppDestination>()) }
    var selectedContent by remember { mutableStateOf(setOf("社区讨论", "角色攻略", "阵容搭配")) }
    var selectedTools by remember { mutableStateOf(setOf("全域招募", "组合模拟", "角色图鉴")) }
    var favoritePosts by remember { mutableStateOf(setOf<String>()) }
    var readMessages by remember { mutableStateOf(setOf<String>()) }

    val goBack: () -> Unit = {
        if (backStack.isNotEmpty()) {
            current = backStack.last()
            backStack = backStack.dropLast(1)
        } else if (current.bottom && current != AppDestination.Home) {
            current = AppDestination.Home
        } else if (!current.bottom && current != AppDestination.Visitor) {
            current = AppDestination.Home
        }
    }
    val navigate: (AppDestination) -> Unit = { destination ->
        if (destination != current) {
            backStack = backStack + current
            current = destination
        }
    }
    val navigateRoot: (AppDestination) -> Unit = { destination ->
        if (destination != current) {
            backStack = emptyList()
            current = destination
        }
    }
    BackHandler(enabled = current != AppDestination.Visitor) {
        goBack()
    }
    Scaffold(
        bottomBar = {
            if (shouldShowBottomBar(current)) {
                BottomNavigationBar(current = bottomSelectionFor(current), onNavigate = navigateRoot)
            }
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            ScreenContent(
                current = current,
                repositories = repositories,
                selectedContent = selectedContent,
                selectedTools = selectedTools,
                favoritePosts = favoritePosts,
                readMessages = readMessages,
                onToggleContent = { item ->
                    selectedContent = if (selectedContent.contains(item)) selectedContent - item else selectedContent + item
                },
                onToggleTool = { item ->
                    selectedTools = if (selectedTools.contains(item)) selectedTools - item else selectedTools + item
                },
                onToggleFavorite = { id ->
                    favoritePosts = if (favoritePosts.contains(id)) favoritePosts - id else favoritePosts + id
                },
                onReadMessage = { id -> readMessages = readMessages + id },
                onAuthSuccess = { profile -> currentUserProfile = profile },
                onLogout = {
                    currentUserProfile = null
                    backStack = emptyList()
                    current = AppDestination.Visitor
                },
                navigate = navigate,
                goBack = goBack
            )
        }
    }
}

private fun shouldShowBottomBar(destination: AppDestination): Boolean =
    destination !in setOf(
        AppDestination.Visitor,
        AppDestination.Login,
        AppDestination.OnboardingContent,
        AppDestination.OnboardingTools,
        AppDestination.OnboardingDone
    )

private fun bottomSelectionFor(destination: AppDestination): AppDestination = when (destination) {
    AppDestination.PostDetail,
    AppDestination.PublishPost,
    AppDestination.ReportReview,
    AppDestination.CommunityLevel -> AppDestination.Community

    AppDestination.GuideFishingTower,
    AppDestination.GuideTimeRift,
    AppDestination.GuideMainQuest,
    AppDestination.GuideLimitedEvent,
    AppDestination.GuideDailyResource,
    AppDestination.GuideTeamBuild,
    AppDestination.GuideDetail,
    AppDestination.ShareGuide,
    AppDestination.CharacterIndex,
    AppDestination.CharacterDetail,
    AppDestination.CharacterCompare -> AppDestination.Guides

    AppDestination.CombinationList,
    AppDestination.AssistantSearch,
    AppDestination.AssistantRegister,
    AppDestination.Recruit,
    AppDestination.TeamRecommend,
    AppDestination.TeamSimulator,
    AppDestination.TeamSimulatorRun,
    AppDestination.AssistantLab,
    AppDestination.AssistantFavorites,
    AppDestination.ActivityCalendar,
    AppDestination.GiftCodes,
    AppDestination.ImageManager,
    AppDestination.AuditStatus -> AppDestination.Assistant

    AppDestination.MyPosts,
    AppDestination.MyFavorites,
    AppDestination.BrowsingHistory,
    AppDestination.MyTeams,
    AppDestination.MyTeamsAdd,
    AppDestination.Messages,
    AppDestination.Favorites,
    AppDestination.Settings,
    AppDestination.Feedback,
    AppDestination.Components,
    AppDestination.States,
    AppDestination.Structure,
    AppDestination.HandoffIndex -> AppDestination.Profile

    else -> if (destination.bottom) destination else AppDestination.Home
}

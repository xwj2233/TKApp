package com.fusheng.community.ui.screens

import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.graphics.Color as AndroidColor
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ImageView
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import com.fusheng.community.R
import com.fusheng.community.data.model.AssistantToolRole as RemoteAssistantRole
import com.fusheng.community.data.model.AssistantToolSimulation as RemoteAssistantSimulation
import com.fusheng.community.data.model.AssistantToolTeam as RemoteAssistantTeam
import com.fusheng.community.data.model.FavoriteItem
import com.fusheng.community.data.model.GameCharacter
import com.fusheng.community.data.model.Guide
import com.fusheng.community.data.model.MessageItem
import com.fusheng.community.data.model.Post
import com.fusheng.community.data.model.UserProfile
import com.fusheng.community.data.repository.AuthRepository
import com.fusheng.community.data.repository.AssistantRepository
import com.fusheng.community.data.repository.CommunityRepository
import com.fusheng.community.data.repository.GuideRepository
import com.fusheng.community.data.repository.UserRepository
import com.fusheng.community.data.repository.VisitorRepository
import com.fusheng.community.navigation.AppDestination
import com.fusheng.community.ui.components.ChipRows
import com.fusheng.community.ui.components.CircularBackButton
import com.fusheng.community.ui.components.FushengCard
import com.fusheng.community.ui.components.FushengTopBar
import com.fusheng.community.ui.components.ListRow
import com.fusheng.community.ui.components.PageTitle
import com.fusheng.community.ui.components.PrimaryButton
import com.fusheng.community.ui.components.SecondaryButton
import com.fusheng.community.ui.components.SectionHeader
import com.fusheng.community.ui.components.StepIndicator
import com.fusheng.community.ui.components.Tag
import com.fusheng.community.ui.theme.FushengBlue
import com.fusheng.community.ui.theme.FushengBlueSoft
import com.fusheng.community.ui.theme.FushengGreen
import com.fusheng.community.ui.theme.FushengGreenSoft
import com.fusheng.community.ui.theme.FushengLine
import com.fusheng.community.ui.theme.FushengMuted
import com.fusheng.community.ui.theme.FushengPurple
import com.fusheng.community.ui.theme.FushengPurpleSoft
import com.fusheng.community.ui.theme.FushengText
import kotlinx.coroutines.delay
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class AppRepositories(
    val community: CommunityRepository,
    val guide: GuideRepository,
    val assistant: AssistantRepository,
    val user: UserRepository,
    val visitor: VisitorRepository,
    val auth: AuthRepository,
    val isLoggedIn: Boolean
)

private val LocalPageBackHandler = staticCompositionLocalOf<(() -> Unit)?> { null }

private data class HomeHeroSlide(
    val tag: String,
    val title: String,
    val subtitle: String,
    val imageRes: Int,
    val destination: AppDestination
)

@Composable
fun ScreenContent(
    current: AppDestination,
    repositories: AppRepositories,
    selectedContent: Set<String>,
    selectedTools: Set<String>,
    favoritePosts: Set<String>,
    readMessages: Set<String>,
    onToggleContent: (String) -> Unit,
    onToggleTool: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onReadMessage: (String) -> Unit,
    onAuthSuccess: (UserProfile) -> Unit,
    onLogout: () -> Unit,
    navigate: (AppDestination) -> Unit,
    goBack: () -> Unit
) {
    CompositionLocalProvider(LocalPageBackHandler provides goBack) {
        when (current) {
            AppDestination.Visitor -> VisitorScreen(navigate)
            AppDestination.Login -> LoginScreen(repositories.auth, navigate, onAuthSuccess)
            AppDestination.OnboardingContent -> OnboardingContentScreen(selectedContent, onToggleContent, navigate)
            AppDestination.OnboardingTools -> OnboardingToolsScreen(selectedTools, onToggleTool, navigate)
            AppDestination.OnboardingDone -> OnboardingDoneScreen(selectedContent, selectedTools, navigate)
            AppDestination.Home -> HomeScreen(repositories, navigate)
            AppDestination.Community -> CommunityScreen(repositories, favoritePosts, onToggleFavorite, navigate)
            AppDestination.Guides -> GuideScreenV2(repositories, navigate)
            AppDestination.GuideFishingTower -> GuideCategoryScreenV2("摸鱼塔", repositories, navigate)
            AppDestination.GuideTimeRift -> GuideCategoryScreenV2("时之裂缝", repositories, navigate)
            AppDestination.GuideMainQuest -> GuideCategoryScreenV2("主线关卡", repositories, navigate)
            AppDestination.GuideLimitedEvent -> GuideCategoryScreenV2("限时活动", repositories, navigate)
            AppDestination.GuideDailyResource -> GuideCategoryScreenV2("日常资源", repositories, navigate)
            AppDestination.GuideTeamBuild -> GuideCategoryScreenV2("阵容配队", repositories, navigate)
            AppDestination.Assistant -> AssistantScreen(repositories, navigate)
            AppDestination.Profile -> ProfileScreen(repositories, navigate, onLogout)
            AppDestination.PostDetail -> PostDetailScreen(repositories.community.posts().first(), favoritePosts, onToggleFavorite, navigate)
            AppDestination.PublishPost -> PublishPostScreen(repositories, navigate)
            AppDestination.ReportReview -> ReportReviewScreen(repositories, navigate)
            AppDestination.CommunityLevel -> CommunityLevelScreen(navigate)
            AppDestination.GuideDetail -> GuideStageDetailScreenV2(repositories.visitor.loginPage().guideArticles.first(), navigate)
            AppDestination.ShareGuide -> ShareGuideScreen(navigate)
            AppDestination.CharacterIndex -> CharacterIndexScreen(repositories, navigate)
            AppDestination.CharacterDetail -> CharacterDetailScreen(repositories.guide.characters().first(), navigate)
            AppDestination.CharacterCompare -> CharacterCompareScreen(repositories, navigate)
            AppDestination.CombinationList -> CombinationListScreen(repositories, navigate)
            AppDestination.AssistantSearch -> AssistantSearchScreen(repositories, navigate)
            AppDestination.AssistantRegister -> AssistantRegisterScreen(repositories, navigate)
            AppDestination.Recruit -> RecruitScreen(repositories, navigate)
            AppDestination.TeamRecommend -> TeamRecommendScreen(repositories, navigate)
            AppDestination.TeamSimulator -> TeamSimulatorScreen(repositories, navigate)
            AppDestination.TeamSimulatorRun -> TeamSimulatorRunScreen(repositories, navigate)
            AppDestination.AssistantLab -> AssistantLabScreen(repositories, navigate)
            AppDestination.AssistantFavorites -> AssistantFavoritesScreen(repositories, navigate)
            AppDestination.InviteCodes -> InviteCodesScreen(repositories, navigate)
            AppDestination.ActivityCalendar -> ActivityCalendarScreen(navigate)
            AppDestination.GiftCodes -> GiftCodesScreen(navigate)
            AppDestination.ImageManager -> ImageManagerScreen(navigate)
            AppDestination.AuditStatus -> AuditStatusScreen(repositories, navigate)
            AppDestination.MyPosts -> MyPostsScreen(repositories, navigate)
            AppDestination.MyFavorites -> MyFavoritesScreen(repositories, navigate)
            AppDestination.BrowsingHistory -> BrowsingHistoryScreen(repositories, navigate)
            AppDestination.MyTeams -> MyTeamsScreen(repositories, navigate)
            AppDestination.MyTeamsAdd -> MyTeamsAddScreen(repositories, navigate)
            AppDestination.Messages -> MessagesScreen(repositories, readMessages, onReadMessage, navigate)
            AppDestination.Favorites -> FavoritesScreen(repositories, navigate)
            AppDestination.Settings -> SettingsScreen(navigate)
            AppDestination.Feedback -> FeedbackScreen(repositories, navigate)
            AppDestination.Components -> ComponentsSpecScreen(navigate)
            AppDestination.States -> StatesScreen(navigate)
            AppDestination.Structure -> StructureScreen(navigate)
            AppDestination.HandoffIndex -> HandoffIndexScreen(navigate)
        }
    }
}

@Composable
private fun Page(onBack: (() -> Unit)? = null, title: String? = null, content: @Composable ColumnScope.() -> Unit) {
    val backHandler = LocalPageBackHandler.current
    val resolvedBack = if (onBack != null) backHandler ?: onBack else null
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color.White, Color(0xFFF8FBFF))))
    ) {
        if (title != null) {
            FushengTopBar(title, resolvedBack)
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            content = content
        )
    }
}

@Composable
private fun VisitorScreen(navigate: (AppDestination) -> Unit) {
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.fs_visitor_cover),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color.Black.copy(alpha = 0.08f),
                            Color.Black.copy(alpha = 0.18f),
                            Color.Black.copy(alpha = 0.58f)
                        )
                    )
                )
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 32.dp),
            verticalArrangement = Arrangement.Bottom
        ) {
            Text(
                "访客登录",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.headlineLarge
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "进入浮生社区，登录后可发布帖子、收藏攻略和同步个人偏好。",
                color = Color.White.copy(alpha = 0.88f),
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(Modifier.height(28.dp))
            GlassButton("进入社区首页") { navigate(AppDestination.Home) }
            Spacer(Modifier.height(12.dp))
            GlassButton("登录 / 注册") { navigate(AppDestination.Login) }
        }
    }
}

@Composable
private fun GlassButton(text: String, onClick: () -> Unit) {
    val shape = RoundedCornerShape(18.dp)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp)
            .clip(shape)
            .background(Color.White.copy(alpha = 0.18f))
            .border(1.dp, Color.White.copy(alpha = 0.62f), shape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text,
            color = Color.White,
            fontWeight = FontWeight.SemiBold,
            style = MaterialTheme.typography.titleMedium
        )
    }
}

@Composable
private fun GradientGlassButton(text: String, onClick: () -> Unit) {
    val shape = RoundedCornerShape(18.dp)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp)
            .clip(shape)
            .background(
                Brush.horizontalGradient(
                    listOf(
                        Color(0xFFE2B5FF).copy(alpha = 0.96f),
                        Color(0xFF7DBEFF).copy(alpha = 0.96f)
                    )
                )
            )
            .border(1.dp, Color.White.copy(alpha = 0.38f), shape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleMedium
        )
    }
}

@Composable
private fun LoginScreen(authRepository: AuthRepository, navigate: (AppDestination) -> Unit, onAuthSuccess: (UserProfile) -> Unit) {
    val backHandler = LocalPageBackHandler.current
    val registering = remember { mutableStateOf(false) }
    val account = remember { mutableStateOf("") }
    val nickname = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }
    val loading = remember { mutableStateOf(false) }
    val warningMessage = remember { mutableStateOf<String?>(null) }
    val warningVersion = remember { mutableStateOf(0) }

    fun showWarning(message: String) {
        val currentVersion = warningVersion.value + 1
        warningVersion.value = currentVersion
        warningMessage.value = message
        Handler(Looper.getMainLooper()).postDelayed({
            if (warningVersion.value == currentVersion) {
                warningMessage.value = null
            }
        }, 3000)
    }

    fun clearWarning() {
        warningVersion.value += 1
        warningMessage.value = null
    }

    fun submitAuth() {
        if (loading.value) return
        val cleanAccount = account.value.trim()
        val cleanNickname = nickname.value.trim()
        val passwordValue = password.value
        when {
            cleanAccount.isBlank() -> {
                showWarning("请输入账号")
                return
            }
            registering.value && !Regex("^\\d{11}$").matches(cleanAccount) -> {
                showWarning("注册账号必须为 11 位数字")
                return
            }
            !registering.value && !Regex("^[A-Za-z0-9]{1,24}$").matches(cleanAccount) -> {
                showWarning("账号只能由英文和数字组成")
                return
            }
            passwordValue.isBlank() -> {
                showWarning("请输入密码")
                return
            }
            !Regex("^[A-Za-z0-9]{6,24}$").matches(passwordValue) -> {
                showWarning("密码只能由英文和数字组成，长度 6-24 位")
                return
            }
            registering.value && cleanNickname.isBlank() -> {
                showWarning("请输入昵称")
                return
            }
            registering.value && !Regex("^[\\u4e00-\\u9fa5A-Za-z0-9]{1,16}$").matches(cleanNickname) -> {
                showWarning("昵称只能由中文、英文和数字组成，最多 16 位")
                return
            }
        }
        loading.value = true
        clearWarning()
        Thread {
            val result = if (registering.value) {
                authRepository.register(cleanAccount, cleanNickname, passwordValue)
            } else {
                authRepository.login(cleanAccount, passwordValue)
            }
            Handler(Looper.getMainLooper()).post {
                loading.value = false
                if (result.success) {
                    result.profile?.let(onAuthSuccess)
                    navigate(AppDestination.OnboardingContent)
                } else {
                    showWarning(result.message)
                }
            }
        }.start()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.fs_visitor_cover),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color.Black.copy(alpha = 0.12f),
                            Color.Black.copy(alpha = 0.34f),
                            Color.Black.copy(alpha = 0.68f)
                        )
                    )
                )
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 32.dp),
            verticalArrangement = Arrangement.Center
        ) {
            GlassLoginPanel {
                Text(
                    "浮生社区",
                    color = Color.White.copy(alpha = 0.82f),
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.labelLarge
                )
                Text(
                    if (registering.value) "注册" else "登录",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(Modifier.height(12.dp))
                GlassAuthTabs(registering.value) {
                    registering.value = it
                    clearWarning()
                }
                GlassTextField(
                    label = "账号",
                    value = account.value,
                    onValueChange = {
                        account.value = if (registering.value) {
                            it.filter(Char::isDigit).take(11)
                        } else {
                            it.filter { char -> char in 'A'..'Z' || char in 'a'..'z' || char.isDigit() }.take(24)
                        }
                        clearWarning()
                    },
                    placeholder = if (registering.value) "请输入 11 位数字账号" else "请输入英文或数字账号",
                    keyboardType = if (registering.value) KeyboardType.Number else KeyboardType.Ascii
                )
                if (registering.value) {
                    GlassTextField(
                        label = "昵称",
                        value = nickname.value,
                        onValueChange = {
                            nickname.value = it.filter { char ->
                                char in '\u4e00'..'\u9fa5' || char in 'A'..'Z' || char in 'a'..'z' || char.isDigit()
                            }.take(16)
                            clearWarning()
                        },
                        placeholder = "请输入昵称"
                    )
                }
                GlassTextField(
                    label = "密码",
                    value = password.value,
                    onValueChange = {
                        password.value = it.filter { char -> char in 'A'..'Z' || char in 'a'..'z' || char.isDigit() }.take(24)
                        clearWarning()
                    },
                    placeholder = "请输入密码",
                    keyboardType = KeyboardType.Password,
                    visualTransformation = PasswordVisualTransformation()
                )
                GradientGlassButton(
                    if (loading.value) "正在验证..." else if (registering.value) "注册" else "登录"
                ) { submitAuth() }
                GlassButton(if (registering.value) "已有账号，返回登录" else "没有账号，立即注册") {
                    registering.value = !registering.value
                    clearWarning()
                }
                GlassButton("访客登录入口") { navigate(AppDestination.Visitor) }
            }
        }
        warningMessage.value?.let { message ->
            WarningPopup(message = message, modifier = Modifier.align(Alignment.TopCenter))
        }
    }
}

@Composable
private fun WarningPopup(message: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .padding(horizontal = 24.dp, vertical = 28.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFFFE7E7).copy(alpha = 0.96f))
            .border(1.dp, Color(0xFFFFB4B4), RoundedCornerShape(16.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(message, color = Color(0xFFB42318), fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun GlassLoginPanel(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .background(Color.White.copy(alpha = 0.12f))
            .border(1.dp, Color.White.copy(alpha = 0.22f), RoundedCornerShape(26.dp))
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp),
        content = content
    )
}

@Composable
private fun GlassAuthTabs(registering: Boolean, onChange: (Boolean) -> Unit) {
    val shape = RoundedCornerShape(18.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Color.White.copy(alpha = 0.15f))
            .border(1.dp, Color.White.copy(alpha = 0.45f), shape)
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        GlassAuthTab("登录", !registering, Modifier.weight(1f)) { onChange(false) }
        GlassAuthTab("注册", registering, Modifier.weight(1f)) { onChange(true) }
    }
}

@Composable
private fun GlassAuthTab(text: String, selected: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier = modifier
            .height(42.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(if (selected) Color.White.copy(alpha = 0.25f) else Color.Transparent)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(text, color = Color.White, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun GlassTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    keyboardType: KeyboardType = KeyboardType.Text,
    visualTransformation: VisualTransformation = VisualTransformation.None
) {
    val focusRequester = remember { FocusRequester() }
    val shape = RoundedCornerShape(18.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Color.White.copy(alpha = 0.16f))
            .border(1.dp, Color.White.copy(alpha = 0.55f), shape)
            .clickable { focusRequester.requestFocus() }
            .padding(horizontal = 18.dp, vertical = 16.dp)
    ) {
        Text(label, color = Color.White.copy(alpha = 0.78f), fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(10.dp))
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth().focusRequester(focusRequester),
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyLarge.copy(color = Color.White),
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            visualTransformation = visualTransformation,
            decorationBox = { innerTextField ->
                Box(modifier = Modifier.fillMaxWidth()) {
                    if (value.isEmpty()) {
                        Text(placeholder, color = Color.White.copy(alpha = 0.72f), style = MaterialTheme.typography.bodyLarge)
                    }
                    innerTextField()
                }
            }
        )
    }
}

@Composable
private fun OnboardingContentScreen(selected: Set<String>, onToggle: (String) -> Unit, navigate: (AppDestination) -> Unit) =
    Page(onBack = { navigate(AppDestination.Login) }, title = "选择你的浮生偏好") {
        StepIndicator(1)
        FushengCard {
            SectionHeader("关注内容")
            Spacer(Modifier.height(10.dp))
            ChipRows(listOf("社区讨论", "角色攻略", "活动情报", "招募记录", "阵容搭配", "交易互助"), selected, onToggle)
        }
        Text("稍后可在我的-偏好设置中修改", color = FushengMuted)
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            SecondaryButton("跳过", Modifier.weight(1f)) { navigate(AppDestination.Home) }
            PrimaryButton("下一步", Modifier.weight(1f)) { navigate(AppDestination.OnboardingTools) }
        }
    }

@Composable
private fun OnboardingToolsScreen(selected: Set<String>, onToggle: (String) -> Unit, navigate: (AppDestination) -> Unit) =
    Page(onBack = { navigate(AppDestination.OnboardingContent) }, title = "常用工具偏好") {
        StepIndicator(2)
        ToolChoice("全域招募", "记录招募结果并查看审核进度", selected, onToggle)
        ToolChoice("组合模拟", "保存阵容并生成分享卡", selected, onToggle)
        ToolChoice("角色图鉴", "快速查询角色技能与定位", selected, onToggle)
        ToolChoice("角色对比", "深度分析角色属性差异", selected, onToggle)
        ToolChoice("邀请码查看", "查看自己的专属邀请码", selected, onToggle)
        ToolChoice("图片管理", "方便管理攻略素材与截图", selected, onToggle)
        Text("系统会根据偏好调整首页推荐内容", color = FushengMuted)
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            SecondaryButton("上一步", Modifier.weight(1f)) { navigate(AppDestination.OnboardingContent) }
            PrimaryButton("完成推荐", Modifier.weight(1f)) { navigate(AppDestination.OnboardingDone) }
        }
    }

@Composable
private fun ToolChoice(title: String, desc: String, selected: Set<String>, onToggle: (String) -> Unit) {
    val active = selected.contains(title)
    FushengCard(modifier = Modifier.clickable { onToggle(title) }) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold)
                Text(desc, color = FushengMuted)
            }
            Checkbox(checked = active, onCheckedChange = { onToggle(title) })
        }
    }
}

@Composable
private fun OnboardingDoneScreen(content: Set<String>, tools: Set<String>, navigate: (AppDestination) -> Unit) =
    Page(onBack = { navigate(AppDestination.OnboardingTools) }, title = "新手引导-完成推荐") {
        StepIndicator(3)
        PageTitle("推荐已准备好", "你的首页会优先展示匹配内容")
        FushengCard {
            Text("已关注内容：${content.joinToString("、")}", color = FushengText)
            Text("常用工具：${tools.joinToString("、")}", color = FushengText)
            Text("首页将优先推荐：热门攻略、招募动态、阵容分享", color = FushengText)
        }
        FushengCard(tonal = true) {
            SectionHeader("你的首页推荐")
            listOf("今日热门攻略", "适合你的阵容", "正在招募的小队").forEach { ListRow(it, "根据你的偏好生成的推荐内容") }
        }
        Text("可在我的-偏好设置中随时调整", color = FushengMuted)
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            SecondaryButton("返回修改", Modifier.weight(1f)) { navigate(AppDestination.OnboardingTools) }
            PrimaryButton("进入首页", Modifier.weight(1f)) { navigate(AppDestination.Home) }
        }
    }

@Composable
private fun HomeScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page {
    val guides = repositories.guide.guides()
    val posts = repositories.community.posts()
    val menuOpen = remember { mutableStateOf(false) }
    val searchOpen = remember { mutableStateOf(false) }
    val searchInput = remember { mutableStateOf("") }
    val submittedSearch = remember { mutableStateOf("") }
    val profile = repositories.user.profile()
    HomeBrandBar(
        menuOpen = menuOpen.value,
        searchOpen = searchOpen.value,
        onMenuClick = {
            menuOpen.value = !menuOpen.value
            if (menuOpen.value) searchOpen.value = false
        },
        onSearchClick = {
            searchOpen.value = !searchOpen.value
            if (searchOpen.value) menuOpen.value = false
        }
    )
    if (menuOpen.value) {
        HomeMenuPopup(profile, repositories.isLoggedIn, navigate) { menuOpen.value = false }
    }
    if (searchOpen.value) {
        HomeSearchPopup(
            query = searchInput.value,
            submittedQuery = submittedSearch.value,
            posts = posts,
            onQueryChange = { searchInput.value = it },
            onSubmit = { submittedSearch.value = searchInput.value.trim() },
            onClear = {
                searchInput.value = ""
                submittedSearch.value = ""
            },
            onClose = { searchOpen.value = false },
            navigate = navigate
        )
    }
    HomeHero(guides.firstOrNull(), navigate)
    HomeActionGrid(
        listOf(
            Triple("邀请码", "查询状态", AppDestination.InviteCodes),
            Triple("组合列表", "伤害排行", AppDestination.CombinationList),
            Triple("全境征才", "标签筛选", AppDestination.Recruit),
            Triple("模拟器", "伤害测试", AppDestination.TeamSimulator),
            Triple("角色百科", "角色资料", AppDestination.CharacterIndex),
            Triple("活动日历", "活动排期", AppDestination.ActivityCalendar),
            Triple("虚宝码", "兑换记录", AppDestination.GiftCodes)
        ),
        navigate
    )
    HomeSectionHeader("热门帖子", "查看全部") { navigate(AppDestination.Community) }
    posts.take(2).forEachIndexed { index, post ->
        HomeHotPostCard(
            post = post,
            thumbnailRes = guides.getOrNull(index)?.let { guideCoverRes(it) },
            navigate = navigate
        )
    }
    HomeSectionHeader("攻略推荐", "更多") { navigate(AppDestination.Guides) }
    guides.take(2).forEachIndexed { index, guide ->
        HomeRecommendationCard(guide, index == 0, navigate)
    }
}

@Composable
private fun HomeBrandBar(menuOpen: Boolean, searchOpen: Boolean, onMenuClick: () -> Unit, onSearchClick: () -> Unit) {
    val barColor = FushengBlueSoft.copy(alpha = 0.96f)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .shadow(12.dp, RoundedCornerShape(18.dp), clip = false)
            .clip(RoundedCornerShape(18.dp))
            .background(barColor)
            .border(1.dp, FushengLine, RoundedCornerShape(18.dp))
            .padding(horizontal = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(if (menuOpen) FushengBlue else barColor)
                .border(1.dp, FushengLine.copy(alpha = 0.55f), CircleShape)
                .clickable { onMenuClick() },
            contentAlignment = Alignment.Center
        ) {
            Text("☰", color = if (menuOpen) Color.White else FushengBlue, fontWeight = FontWeight.Bold)
        }
        Text(
            "浮生社区",
            modifier = Modifier.weight(1f),
            color = FushengBlue,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleMedium
        )
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(if (searchOpen) FushengBlue else barColor)
                .border(1.dp, FushengLine.copy(alpha = 0.55f), CircleShape)
                .clickable { onSearchClick() },
            contentAlignment = Alignment.Center
        ) {
            Text("⌕", color = if (searchOpen) Color.White else FushengBlue, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
        }
    }
}

private data class HomeDrawerAction(
    val icon: String,
    val title: String,
    val subtitle: String,
    val destination: AppDestination,
    val showUnread: Boolean = false
)

@Composable
private fun HomeMenuPopup(profile: UserProfile, isLoggedIn: Boolean, navigate: (AppDestination) -> Unit, onClose: () -> Unit) {
    Popup(
        alignment = Alignment.TopStart,
        onDismissRequest = onClose,
        properties = PopupProperties(focusable = true)
    ) {
        BoxWithConstraints(Modifier.fillMaxSize()) {
            val drawerWidth = if (maxWidth < 440.dp) maxWidth * 0.82f else 360.dp
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.28f))
                    .clickable { onClose() }
            )
            HomeMenuPanel(
                profile = profile,
                isLoggedIn = isLoggedIn,
                navigate = navigate,
                onClose = onClose,
                modifier = Modifier
                    .width(drawerWidth)
                    .fillMaxHeight()
                    .shadow(24.dp, RoundedCornerShape(topEnd = 28.dp, bottomEnd = 28.dp), clip = false)
            )
        }
    }
}

@Composable
private fun HomeMenuPanel(
    profile: UserProfile,
    isLoggedIn: Boolean,
    navigate: (AppDestination) -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val communityItems = listOf(
        HomeDrawerAction("消", "我的消息", "评论、审核和系统通知", AppDestination.Messages, showUnread = true),
        HomeDrawerAction("帖", "我的帖子", "查看发布与互动记录", AppDestination.MyPosts),
        HomeDrawerAction("收", "我的收藏", "攻略、帖子和角色记录", AppDestination.MyFavorites),
        HomeDrawerAction("历", "浏览历史", "最近查看的攻略与帖子", AppDestination.BrowsingHistory)
    )
    val toolItems = listOf(
        HomeDrawerAction("邀", "邀请码", "查询邀请码与完成状态", AppDestination.InviteCodes),
        HomeDrawerAction("组", "组合列表", "读取本地榜单和伤害排行", AppDestination.CombinationList),
        HomeDrawerAction("才", "全境征才", "用角色标签计算候选结果", AppDestination.Recruit),
        HomeDrawerAction("模", "模拟器", "进入本地伤害测试", AppDestination.TeamSimulator),
        HomeDrawerAction("角", "角色百科", "查看角色资料与标签", AppDestination.CharacterIndex),
        HomeDrawerAction("活", "活动日历", "查看活动排期", AppDestination.ActivityCalendar),
        HomeDrawerAction("码", "虚宝码", "查看兑换记录", AppDestination.GiftCodes)
    )
    val systemItems = listOf(
        HomeDrawerAction("发", "发布帖子", "分享攻略、阵容和招募信息", AppDestination.PublishPost),
        HomeDrawerAction("审", "审核状态", "查看图片和内容审核进度", AppDestination.AuditStatus),
        HomeDrawerAction("设", "设置与隐私", "管理通知、推荐和可见范围", AppDestination.Settings),
        HomeDrawerAction("馈", "问题反馈", "提交建议与异常反馈", AppDestination.Feedback)
    )

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(topEnd = 28.dp, bottomEnd = 28.dp))
            .background(Color.White.copy(alpha = 0.98f))
            .verticalScroll(rememberScrollState())
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(FushengBlueSoft.copy(alpha = 0.55f))
                .border(1.dp, FushengLine, RoundedCornerShape(topEnd = 28.dp))
                .padding(18.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .clickable {
                        onClose()
                        navigate(AppDestination.Profile)
                    }
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(Brush.linearGradient(listOf(FushengPurpleSoft, FushengBlueSoft)))
                        .border(2.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(if (isLoggedIn) profile.nickname.take(1) else "访", color = FushengPurple, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                }
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(if (isLoggedIn) profile.nickname else "访客模式", color = FushengText, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.titleMedium)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            if (isLoggedIn) "Lv.${profile.level}" else "未登录",
                            color = FushengBlue,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .clip(RoundedCornerShape(999.dp))
                                .background(Color.White.copy(alpha = 0.84f))
                                .padding(horizontal = 8.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelMedium
                        )
                        Text(if (isLoggedIn) "${profile.experience} / ${profile.nextLevelExperience} EXP" else "登录后同步个人数据", color = FushengMuted, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.labelMedium)
                    }
                }
                Text("›", color = FushengMuted, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
            }
            Spacer(Modifier.height(12.dp))
            Text(if (isLoggedIn) profile.bio else "当前只能浏览公开内容，登录后可发帖、收藏和查看自己的邀请码。", color = FushengMuted, maxLines = 2, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodySmall)
        }

        Spacer(Modifier.height(14.dp))
        HomeDrawerSection("社区", communityItems, navigate, onClose)
        HomeDrawerDivider()
        HomeDrawerSection("工具", toolItems, navigate, onClose)
        HomeDrawerDivider()
        HomeDrawerSection("系统", systemItems, navigate, onClose)
        Spacer(Modifier.height(18.dp))
    }
}

@Composable
private fun HomeDrawerSection(
    title: String,
    items: List<HomeDrawerAction>,
    navigate: (AppDestination) -> Unit,
    onClose: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            title,
            color = FushengMuted,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelLarge
        )
        items.forEach { item ->
            HomeDrawerRow(item) {
                onClose()
                navigate(item.destination)
            }
        }
    }
}

@Composable
private fun HomeDrawerRow(item: HomeDrawerAction, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White.copy(alpha = 0.74f))
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(
                    Brush.linearGradient(
                        listOf(FushengBlueSoft.copy(alpha = 0.95f), FushengPurpleSoft.copy(alpha = 0.78f))
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(item.icon, color = FushengBlue, fontWeight = FontWeight.Bold)
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 12.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(item.title, color = FushengText, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.titleSmall)
                if (item.showUnread) {
                    Spacer(Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .size(7.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFE53935))
                    )
                }
            }
            Text(item.subtitle, color = FushengMuted, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodySmall)
        }
        Text("›", color = FushengMuted, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
    }
}

@Composable
private fun HomeDrawerDivider() {
    HorizontalDivider(
        color = FushengLine.copy(alpha = 0.72f),
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
    )
}

@Composable
private fun HomeSearchPopup(
    query: String,
    submittedQuery: String,
    posts: List<Post>,
    onQueryChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onClear: () -> Unit,
    onClose: () -> Unit,
    navigate: (AppDestination) -> Unit
) {
    Popup(
        alignment = Alignment.TopStart,
        onDismissRequest = onClose,
        properties = PopupProperties(focusable = true)
    ) {
        Box(Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.28f))
                    .clickable { onClose() }
            )
            HomeSearchPanel(
                query = query,
                submittedQuery = submittedQuery,
                posts = posts,
                onQueryChange = onQueryChange,
                onSubmit = onSubmit,
                onClear = onClear,
                onClose = onClose,
                navigate = navigate,
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(18.dp, RoundedCornerShape(bottomStart = 26.dp, bottomEnd = 26.dp), clip = false)
            )
        }
    }
}

@Composable
private fun HomeSearchPanel(
    query: String,
    submittedQuery: String,
    posts: List<Post>,
    onQueryChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onClear: () -> Unit,
    onClose: () -> Unit,
    navigate: (AppDestination) -> Unit,
    modifier: Modifier = Modifier
) {
    val key = submittedQuery.trim()
    val postResults = if (key.isBlank()) emptyList() else posts.filter {
        it.title.contains(key, ignoreCase = true) || it.content.contains(key, ignoreCase = true) || it.topic.contains(key, ignoreCase = true)
    }.take(6)
    val recentWords = listOf("阵容", "招募", "活动", "开荒")

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(bottomStart = 26.dp, bottomEnd = 26.dp))
            .background(Color.White)
            .border(1.dp, FushengLine, RoundedCornerShape(bottomStart = 26.dp, bottomEnd = 26.dp))
            .padding(horizontal = 18.dp, vertical = 14.dp)
            .heightIn(max = 620.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
            HomeSearchInput(
                query = query,
                onQueryChange = onQueryChange,
                onSubmit = onSubmit,
                modifier = Modifier.weight(1f)
            )
            Text(
                "取消",
                color = FushengBlue,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .clickable { onClose() }
                    .padding(horizontal = 8.dp, vertical = 8.dp)
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            PrimaryButton("开始搜索", Modifier.weight(1f)) { onSubmit() }
            SecondaryButton("清空", Modifier.weight(1f)) { onClear() }
        }

        HomeSearchWordSection(
            title = "最近搜索",
            words = recentWords,
            action = "清除",
            onAction = onClear,
            onWordClick = onQueryChange
        )

        when {
            key.isBlank() -> Unit
            postResults.isEmpty() -> HomeSearchEmptyCard("暂无匹配帖子，可换个关键词试试。")
            else -> {
                Text("帖子结果", color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                postResults.forEach { post ->
                    HomeSearchResultRow(post.title, post.topic, "帖子", post.content) {
                        onClose()
                        navigate(AppDestination.PostDetail)
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeSearchInput(
    query: String,
    onQueryChange: (String) -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .height(48.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFF3F6FB))
            .border(1.dp, FushengLine, RoundedCornerShape(16.dp))
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("⌕", color = FushengMuted, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
        BasicTextField(
            value = query,
            onValueChange = onQueryChange,
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyLarge.copy(color = FushengText),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { onSubmit() }),
            modifier = Modifier
                .weight(1f)
                .padding(start = 10.dp),
            decorationBox = { innerTextField ->
                if (query.isBlank()) {
                    Text("搜索已发布帖子", color = FushengMuted, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
                innerTextField()
            }
        )
    }
}

@Composable
private fun HomeSearchWordSection(
    title: String,
    words: List<String>,
    action: String,
    onAction: () -> Unit,
    onWordClick: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(title, color = FushengText, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
            Text(
                action,
                color = FushengMuted,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .clickable { onAction() }
                    .padding(horizontal = 10.dp, vertical = 5.dp),
                style = MaterialTheme.typography.labelMedium
            )
        }
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            words.forEach { word ->
                Text(
                    word,
                    color = FushengMuted,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .clip(RoundedCornerShape(999.dp))
                        .background(Color(0xFFF5F7FA))
                        .clickable { onWordClick(word) }
                        .padding(horizontal = 14.dp, vertical = 7.dp),
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}

@Composable
private fun HomeSearchEmptyCard(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(FushengBlueSoft.copy(alpha = 0.48f))
            .border(1.dp, FushengLine, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Text(text, color = FushengMuted)
    }
}

@Composable
private fun HomeSearchResultRow(title: String, tag: String, type: String, desc: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White)
            .border(1.dp, FushengLine, RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(FushengPurpleSoft),
            contentAlignment = Alignment.Center
        ) {
            Text(type.take(1), color = FushengPurple, fontWeight = FontWeight.Bold)
        }
        Column(Modifier.weight(1f).padding(start = 10.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(title, color = FushengText, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Tag(tag)
            }
            Text(desc, color = FushengMuted, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodySmall)
        }
        Text("进入", color = FushengBlue, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun HomeHero(featuredGuide: Guide?, navigate: (AppDestination) -> Unit) {
    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val compact = maxWidth < 380.dp
        val shape = RoundedCornerShape(18.dp)
        val slides = remember(featuredGuide) {
            listOf(
                HomeHeroSlide(
                    tag = "社区活动",
                    title = "夏日盛典进行中",
                    subtitle = "参与活动，获取限定奖励与攻略推荐",
                    imageRes = R.drawable.fusheng_community_hero_v2,
                    destination = AppDestination.ActivityCalendar
                ),
                HomeHeroSlide(
                    tag = "攻略精选",
                    title = featuredGuide?.title ?: "布魔开荒路线总览",
                    subtitle = "查看今日推荐攻略，快速确认推进路线",
                    imageRes = featuredGuide?.let { guideCoverRes(it) } ?: R.drawable.fs_visitor_cover,
                    destination = AppDestination.Guides
                ),
                HomeHeroSlide(
                    tag = "浮生助手",
                    title = "队伍与模拟器已就绪",
                    subtitle = "查询组合榜、模拟伤害并管理本地队伍",
                    imageRes = R.drawable.fs_guide_cover_rain2,
                    destination = AppDestination.Assistant
                )
            )
        }
        val pagerState = rememberPagerState(pageCount = { slides.size })
        val carouselScope = rememberCoroutineScope()

        LaunchedEffect(slides.size) {
            while (slides.size > 1) {
                delay(3500)
                val nextPage = (pagerState.currentPage + 1) % slides.size
                pagerState.animateScrollToPage(nextPage)
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(if (compact) 190.dp else 200.dp)
                .clip(shape)
                .background(Color.White)
                .border(1.dp, FushengLine, shape)
        ) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) { page ->
                val slide = slides[page]
                Box(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Image(
                        painter = painterResource(slide.imageRes),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        Color.Transparent,
                                        Color.Black.copy(alpha = 0.12f),
                                        Color.Black.copy(alpha = 0.58f)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Tag(slide.tag, selected = true)
                        Text(
                            slide.title,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleLarge,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            slide.subtitle,
                            color = Color.White.copy(alpha = 0.86f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
            if (slides.size > 1) {
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(start = 10.dp)
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.72f))
                        .border(1.dp, Color.White.copy(alpha = 0.85f), CircleShape)
                        .clickable {
                            val previousPage = if (pagerState.currentPage == 0) slides.lastIndex else pagerState.currentPage - 1
                            carouselScope.launch { pagerState.animateScrollToPage(previousPage) }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text("<", color = FushengBlue, fontWeight = FontWeight.Bold)
                }
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 10.dp)
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.72f))
                        .border(1.dp, Color.White.copy(alpha = 0.85f), CircleShape)
                        .clickable {
                            val nextPage = (pagerState.currentPage + 1) % slides.size
                            carouselScope.launch { pagerState.animateScrollToPage(nextPage) }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(">", color = FushengBlue, fontWeight = FontWeight.Bold)
                }
            }
            Row(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 16.dp, bottom = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                slides.forEachIndexed { index, _ ->
                    val selected = pagerState.currentPage == index
                    Box(
                        modifier = Modifier
                            .size(if (selected) 8.dp else 7.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = if (selected) 1f else 0.55f))
                            .clickable {
                                carouselScope.launch { pagerState.animateScrollToPage(index) }
                            }
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeMetric(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White.copy(alpha = 0.76f))
            .padding(vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(value, color = FushengText, fontWeight = FontWeight.Bold)
        Text(label, color = FushengMuted, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun HomeSectionHeader(title: String, action: String? = null, onAction: (() -> Unit)? = null) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(title, modifier = Modifier.weight(1f), color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
        if (action != null && onAction != null) {
            Text(
                action,
                color = FushengBlue,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .background(FushengBlueSoft)
                    .clickable { onAction() }
                    .padding(horizontal = 12.dp, vertical = 7.dp)
            )
        }
    }
}

@Composable
private fun HomeRecommendationCard(guide: Guide, featured: Boolean, navigate: (AppDestination) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .border(1.dp, if (featured) FushengBlue.copy(alpha = 0.26f) else FushengLine, RoundedCornerShape(18.dp))
            .clickable { navigate(AppDestination.GuideDetail) }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(guideCoverRes(guide)),
            contentDescription = null,
            modifier = Modifier
                .size(if (featured) 76.dp else 62.dp)
                .clip(RoundedCornerShape(14.dp)),
            contentScale = ContentScale.Crop
        )
        Column(Modifier.weight(1f).padding(start = 12.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                Tag(guide.category, selected = featured)
                if (guide.recommended) Tag("推荐", tone = "green")
            }
            Spacer(Modifier.height(4.dp))
            Text(guide.title, color = FushengText, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.titleMedium)
            Text(guide.summary, color = FushengMuted, maxLines = 2, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodySmall)
        }
        Text(guide.version, color = FushengBlue, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun HomeActionGrid(items: List<Triple<String, String, AppDestination>>, navigate: (AppDestination) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items.chunked(4).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEachIndexed { columnIndex, item ->
                    HomeActionCard(
                        title = item.first,
                        subtitle = item.second,
                        accented = columnIndex == 0,
                        modifier = Modifier.weight(1f)
                    ) { navigate(item.third) }
                }
                repeat(4 - row.size) { Spacer(Modifier.weight(1f)) }
            }
        }
    }
}

@Composable
private fun HomeActionCard(title: String, subtitle: String, accented: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Column(
        modifier = modifier
            .height(82.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color.Transparent)
            .clickable { onClick() }
            .padding(4.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(CircleShape)
                .background(if (accented) FushengBlueSoft else Color(0xFFF3F7FF)),
            contentAlignment = Alignment.Center
        ) {
            Text(title.take(1), color = if (accented) FushengBlue else FushengPurple, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
        }
        Spacer(Modifier.height(5.dp))
        Text(title, color = FushengText, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.labelMedium)
    }
}

@Composable
private fun HomeHotPostCard(post: Post, thumbnailRes: Int?, navigate: (AppDestination) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .border(1.dp, FushengLine, RoundedCornerShape(18.dp))
            .clickable { navigate(AppDestination.PostDetail) }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(post.title, color = FushengText, fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.titleMedium)
            Text(post.content, color = FushengMuted, maxLines = 2, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodySmall)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("赞 ${post.likes}", color = FushengMuted, style = MaterialTheme.typography.labelMedium)
                Text("评 ${post.comments}", color = FushengMuted, style = MaterialTheme.typography.labelMedium)
                Tag(post.topic)
            }
        }
        if (thumbnailRes != null) {
            Spacer(Modifier.width(12.dp))
            Image(
                painter = painterResource(thumbnailRes),
                contentDescription = null,
                modifier = Modifier
                    .size(86.dp)
                    .clip(RoundedCornerShape(14.dp)),
                contentScale = ContentScale.Crop
            )
        }
    }
}

@Composable
private fun CommunityScreen(repositories: AppRepositories, favorites: Set<String>, onFavorite: (String) -> Unit, navigate: (AppDestination) -> Unit) = Page {
    val posts = repositories.community.posts()
    CommunityHeroCard(posts)
    Row(
        modifier = Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Tag("全部", selected = true)
        Tag("精华")
        Tag("招募")
        Tag("阵容")
        Tag("活动")
    }
    posts.forEach { post ->
        PostCard(post, favorites.contains(post.id), { onFavorite(post.id) }, navigate)
    }
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        PrimaryButton("发布帖子", Modifier.weight(1f)) { navigate(AppDestination.PublishPost) }
        SecondaryButton("社区等级", Modifier.weight(1f)) { navigate(AppDestination.CommunityLevel) }
    }
}

@Composable
private fun CommunityHeroCard(posts: List<Post>) {
    val shape = RoundedCornerShape(24.dp)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
            .clip(shape)
            .background(Color.White)
            .border(1.dp, FushengLine, shape)
    ) {
        Image(
            painter = painterResource(R.drawable.fusheng_community_hero_v2),
            contentDescription = null,
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color.White.copy(alpha = 0.98f),
                            Color.White.copy(alpha = 0.88f),
                            Color.White.copy(alpha = 0.3f)
                        )
                    )
                )
        )
        Column(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .fillMaxWidth(0.78f)
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Tag("社区动态", selected = true)
            Text("社区", color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.headlineLarge)
            Text("讨论、招募、攻略反馈与互助", color = FushengMuted)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                CommunityStatPill("帖子", posts.size.toString(), Modifier.weight(1f))
                CommunityStatPill("点赞", posts.sumOf { it.likes }.toString(), Modifier.weight(1f))
                CommunityStatPill("评论", posts.sumOf { it.comments }.toString(), Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun CommunityStatPill(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(999.dp))
            .background(Color.White.copy(alpha = 0.78f))
            .padding(horizontal = 12.dp, vertical = 7.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(value, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
        Text(label, color = FushengMuted, style = MaterialTheme.typography.labelSmall, maxLines = 1, softWrap = false)
    }
}

@Composable
private fun PostCard(post: Post, favorite: Boolean, onFavorite: () -> Unit, navigate: (AppDestination) -> Unit) {
    FushengCard(modifier = Modifier.clickable { navigate(AppDestination.PostDetail) }) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Avatar(post.author, 40)
            Column(Modifier.weight(1f).padding(start = 10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(post.author, color = FushengText, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Tag(post.topic, tone = "purple")
                }
                Text("刚刚更新", color = FushengMuted, style = MaterialTheme.typography.labelSmall)
            }
            if (post.isPinned) Tag("置顶", tone = "green")
        }
        Spacer(Modifier.height(10.dp))
        Text(post.title, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
        Text(post.content, color = FushengMuted, maxLines = 3, overflow = TextOverflow.Ellipsis)
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Tag("${post.likes} 赞")
            Tag("${post.comments} 评论")
            Text(
                if (favorite) "已收藏" else "收藏",
                color = if (favorite) FushengPurple else FushengBlue,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .background(if (favorite) FushengPurpleSoft else FushengBlueSoft)
                    .clickable { onFavorite() }
                    .padding(horizontal = 12.dp, vertical = 7.dp)
            )
        }
    }
}

@Composable
private fun PostDetailScreen(post: Post, favorites: Set<String>, onFavorite: (String) -> Unit, navigate: (AppDestination) -> Unit) =
    Page(onBack = { navigate(AppDestination.Community) }, title = "帖子详情") {
        PageTitle(post.title, "作者：${post.author}")
        FushengCard {
            Text(post.content)
            Spacer(Modifier.height(8.dp))
            ChipRows(listOf(post.topic, "社区讨论", "已验证"))
        }
        SectionHeader("评论区")
        listOf("这个阵容我试过，容错很高。", "能不能补一个低练度版本？", "感谢整理，已收藏。").forEach {
            ListRow("玩家评论", it)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            SecondaryButton(if (favorites.contains(post.id)) "取消收藏" else "收藏", Modifier.weight(1f)) { onFavorite(post.id) }
            SecondaryButton("举报", Modifier.weight(1f)) { navigate(AppDestination.ReportReview) }
            PrimaryButton("评论", Modifier.weight(1f)) { }
        }
    }

@Composable
private fun PublishPostScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Community) }, title = "发布帖子") {
    val title = remember { mutableStateOf("") }
    val category = remember { mutableStateOf("") }
    val content = remember { mutableStateOf("") }
    val imageUris = remember { mutableStateOf<List<Uri>>(emptyList()) }
    val status = remember { mutableStateOf("") }
    val categories = rememberPostCategories(repositories.community)
    LaunchedEffect(categories) {
        if (category.value.isBlank() && categories.isNotEmpty()) {
            category.value = categories.first()
        }
    }
    val imagePicker = rememberLauncherForActivityResult(ActivityResultContracts.GetMultipleContents()) { uris ->
        if (uris.isNotEmpty()) {
            val startIndex = imageUris.value.size + 1
            val next = (imageUris.value + uris).distinct().take(9)
            imageUris.value = next
            val inserted = uris.take(9).mapIndexed { index, _ -> "[图片${startIndex + index}]" }.joinToString("\n")
            content.value = listOf(content.value.trimEnd(), inserted).filter { it.isNotBlank() }.joinToString("\n")
        }
    }
    PageTitle("发布帖子", "分享攻略、招募记录或阵容心得")
    OutlinedTextField(
        value = title.value,
        onValueChange = { title.value = it.take(40) },
        modifier = Modifier.fillMaxWidth(),
        label = { Text("标题") },
        placeholder = { Text("请填写标题") },
        singleLine = true
    )
    FushengCard {
        Text("选择分类", color = FushengText, fontWeight = FontWeight.Bold)
        Text("分类由后台管理添加或删除", color = FushengMuted, style = MaterialTheme.typography.bodySmall)
        Spacer(Modifier.height(10.dp))
        ChipRows(categories.ifEmpty { listOf("阵容搭配", "活动情报", "招募记录") }, setOf(category.value)) { selected ->
            category.value = selected
        }
    }
    FushengCard {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("正文内容", color = FushengText, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            SecondaryButton("插入图片", Modifier.width(120.dp)) { imagePicker.launch("image/*") }
        }
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = content.value,
            onValueChange = { content.value = it.take(2000) },
            modifier = Modifier.fillMaxWidth().heightIn(min = 170.dp),
            placeholder = { Text("请填写正文内容，可点击右上方插入图片") },
            minLines = 6
        )
        if (imageUris.value.isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                imageUris.value.forEachIndexed { index, uri ->
                    InsertedImagePreview(
                        uri = uri,
                        label = "图片${index + 1}",
                        onRemove = {
                            imageUris.value = imageUris.value.filterIndexed { currentIndex, _ -> currentIndex != index }
                        }
                    )
                }
            }
        }
    }
    if (status.value.isNotBlank()) {
        FushengCard(tonal = true) {
            Text(status.value, color = FushengBlue, fontWeight = FontWeight.SemiBold)
        }
    }
    PrimaryButton("发布", Modifier.fillMaxWidth()) {
        if (title.value.isBlank() || category.value.isBlank() || content.value.isBlank()) {
            status.value = "请先填写标题、分类和正文内容。"
        } else {
            status.value = "帖子内容已填写完成，发布接口接入后会同步到社区列表。"
            navigate(AppDestination.Community)
        }
    }
}

@Composable
private fun rememberPostCategories(repository: CommunityRepository): List<String> {
    val fallback = remember { listOf("阵容搭配", "活动情报", "招募记录", "攻略心得", "问题求助") }
    val state = produceState(initialValue = fallback, repository) {
        value = withContext(Dispatchers.IO) {
            repository.postCategories().ifEmpty { fallback }
        }
    }
    return state.value
}

@Composable
private fun InsertedImagePreview(uri: Uri, label: String, onRemove: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        AndroidView(
            factory = { context ->
                ImageView(context).apply {
                    scaleType = ImageView.ScaleType.CENTER_CROP
                    setImageURI(uri)
                }
            },
            update = { imageView -> imageView.setImageURI(uri) },
            modifier = Modifier
                .size(96.dp)
                .clip(RoundedCornerShape(16.dp))
                .border(1.dp, FushengLine, RoundedCornerShape(16.dp))
        )
        Text(label, color = FushengMuted, style = MaterialTheme.typography.labelSmall)
        Tag("移除", onClick = onRemove)
    }
}

@Composable
private fun ReportReviewScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Community) }, title = "举报与内容审核") {
    PageTitle("举报与内容审核", "查看举报原因、处理状态和申诉入口")
    repositories.community.reports().forEach { ListRow(it.target, it.reason, it.status) }
    FushengCard(tonal = true) {
        Text("交付说明", fontWeight = FontWeight.Bold)
        Text("举报提交后会进入审核队列，处理结果同步到消息中心。", color = FushengMuted)
    }
}

@Composable
private fun CommunityLevelScreen(navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Community) }, title = "社区等级成长") {
    PageTitle("社区等级成长", "通过发帖、评论、收藏与审核协作提升等级")
    LinearProgressIndicator(progress = { 0.72f }, modifier = Modifier.fillMaxWidth(), color = FushengBlue)
    FushengCard {
        Text("当前等级：18", fontWeight = FontWeight.Bold)
        Text("距离 19 级还需 280 经验", color = FushengMuted)
    }
    listOf("每日签到 +10", "发布精华帖 +80", "评论被点赞 +15", "参与审核协作 +30").forEach {
        ListRow(it, "成长任务")
    }
}

@Composable
private fun GuidesScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page {
    val currentCategory = remember { mutableStateOf("全部") }
    val currentTag = remember { mutableStateOf("全部") }
    val visitorPage = repositories.visitor.loginPage()
    val guides = visitorPage.guideArticles
    val categories = visitorPage.guideCategories
    val guideTags = listOf("全部") + visitorPage.guideTags
    val filteredGuides = guides.filter { guide ->
        (currentCategory.value == "全部" || guide.category == currentCategory.value) &&
            (currentTag.value == "全部" || guide.tags.contains(currentTag.value))
    }
    val activeGuide = filteredGuides.firstOrNull() ?: guides.first()

    PageTitle("布魔攻略页面", "推荐攻略、分类筛选、标签和详情内容")
    FushengCard(tonal = true, modifier = Modifier.clickable { navigate(AppDestination.GuideDetail) }) {
        Image(
            painter = painterResource(guideCoverRes(activeGuide)),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Tag(activeGuide.category, selected = true)
            activeGuide.tags.take(2).forEach { Tag("# $it", tone = "purple") }
        }
        Text(activeGuide.title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
        Text(activeGuide.summary, color = FushengMuted)
        Text("更新于 ${activeGuide.updatedAt}", color = FushengMuted, style = MaterialTheme.typography.bodySmall)
    }
    FushengCard {
        Text("访客攻略说明", fontWeight = FontWeight.Bold)
        Text(visitorPage.guideContent, color = FushengMuted)
        Spacer(Modifier.height(8.dp))
        Text("当前筛选：${currentCategory.value} / ${currentTag.value}，共 ${filteredGuides.size} 篇", color = FushengMuted)
    }
    SectionHeader("分类")
    ChipRows(categories, setOf(currentCategory.value)) { currentCategory.value = it }
    SectionHeader("标签")
    ChipRows(guideTags, setOf(currentTag.value)) { currentTag.value = it }
    SectionHeader("推荐攻略")
    filteredGuides.filter { it.recommended }.ifEmpty { guides.filter { it.recommended } }.take(3).forEach {
        ListRow(it.title, it.summary, it.category) { navigate(AppDestination.GuideDetail) }
    }
    SectionHeader("攻略列表")
    filteredGuides.forEach {
        GuideCard(it, navigate)
    }
}

@Composable
private fun GuideCard(guide: Guide, navigate: (AppDestination) -> Unit) {
    FushengCard(modifier = Modifier.clickable { navigate(AppDestination.GuideDetail) }) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(guideCoverRes(guide)),
                contentDescription = null,
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Crop
            )
            Column(Modifier.weight(1f).padding(start = 12.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Tag(guide.category, selected = guide.recommended)
                    guide.tags.take(2).forEach { Tag("# $it", tone = "purple") }
                }
                Text(guide.title, fontWeight = FontWeight.Bold)
                Text(guide.summary, color = FushengMuted)
                Text("更新时间：${guide.updatedAt}", color = FushengMuted, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun GuideScreenV2(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page {
    val currentCategory = remember { mutableStateOf("摸鱼塔") }
    val categories = guideCategoryNames()
    val guides = guideCategoryItems(currentCategory.value, repositories.visitor.loginPage().guideArticles)

    GuideTopBarV2(navigate)
    GuideOverviewHeroV2(currentCategory.value, guides.firstOrNull(), navigate)
    GuideCategoryTabsV2(categories, currentCategory.value) { category ->
        currentCategory.value = category
    }
    SectionHeader("${currentCategory.value}攻略")
    guides.forEachIndexed { index, guide ->
        GuideListCardV2(guide, index, navigate)
    }
    Spacer(Modifier.height(18.dp))
}

@Composable
private fun GuideOverviewHeroV2(category: String, guide: Guide?, navigate: (AppDestination) -> Unit) {
    val shape = RoundedCornerShape(24.dp)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(224.dp)
            .clip(shape)
            .background(Color.White)
            .border(1.dp, FushengLine, shape)
            .clickable { navigate(AppDestination.GuideDetail) }
    ) {
        Image(
            painter = painterResource(guide?.let { guideCoverRes(it) } ?: R.drawable.fusheng_community_hero_v2),
            contentDescription = null,
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color.White.copy(alpha = 0.18f),
                            Color.White.copy(alpha = 0.68f),
                            Color.White.copy(alpha = 0.96f)
                        )
                    )
                )
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Tag(category, selected = true)
                Tag("精选攻略", tone = "green")
            }
            Text(guide?.title ?: "浮生社区指南", color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.headlineSmall)
            Text(guideCategorySubtitle(category), color = FushengMuted, maxLines = 2, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun GuideTopBarV2(navigate: (AppDestination) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        CircularBackButton { navigate(AppDestination.Home) }
        Spacer(Modifier.width(12.dp))
        Text(
            "浮生社区指南",
            color = FushengText,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun GuideCategoryTabsV2(categories: List<String>, selected: String, onSelect: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        categories.forEach { category ->
            Column(
                modifier = Modifier
                    .clickable { onSelect(category) }
                    .padding(vertical = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    category,
                    color = if (category == selected) FushengText else FushengMuted,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.labelLarge
                )
                Box(
                    modifier = Modifier
                        .padding(top = 8.dp)
                        .height(3.dp)
                        .width(28.dp)
                        .clip(RoundedCornerShape(999.dp))
                        .background(if (category == selected) FushengBlue else Color.Transparent)
                )
            }
        }
    }
}

@Composable
private fun FeaturedGuideCardV2(guide: Guide, navigate: (AppDestination) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(FushengBlueSoft)
            .border(1.dp, FushengLine, RoundedCornerShape(16.dp))
            .clickable { navigate(AppDestination.GuideDetail) }
    ) {
        Image(
            painter = painterResource(guideCoverRes(guide)),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
            contentScale = ContentScale.Crop
        )
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("主推", color = FushengMuted, style = MaterialTheme.typography.labelMedium)
            Text("今日推荐指南", color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    guide.title,
                    color = FushengMuted,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    "查看详情",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(FushengBlue)
                        .padding(horizontal = 12.dp, vertical = 7.dp)
                )
            }
        }
    }
}

@Composable
private fun ActiveEventRowV2(navigate: (AppDestination) -> Unit) {
    val events = listOf(
        Triple("摸鱼塔新赛季", "热门", R.drawable.fs_guide_cover_rain1),
        Triple("时之裂缝探秘", "全新", R.drawable.fs_guide_cover_rain2),
        Triple("最佳阵容挑战", "奖励", R.drawable.fs_guide_cover_rain3)
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        events.forEach { event ->
            ActiveEventCardV2(event.first, event.second, event.third) { navigate(AppDestination.GuideDetail) }
        }
    }
}

@Composable
private fun ActiveEventCardV2(title: String, label: String, imageRes: Int, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .width(160.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White)
            .border(1.dp, FushengLine, RoundedCornerShape(14.dp))
            .clickable { onClick() }
    ) {
        Image(
            painter = painterResource(imageRes),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(92.dp),
            contentScale = ContentScale.Crop
        )
        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, color = FushengText, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Tag(label, selected = label == "全新", tone = if (label == "奖励") "green" else "blue")
                Text("剩 3 天", color = FushengMuted, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(start = 8.dp))
            }
        }
    }
}

@Composable
private fun GuideListCardV2(guide: Guide, index: Int, navigate: (AppDestination) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(if (guide.recommended) FushengBlueSoft else Color.White)
            .border(1.dp, if (guide.recommended) FushengBlue.copy(alpha = 0.28f) else FushengLine, RoundedCornerShape(18.dp))
            .clickable { navigate(AppDestination.GuideDetail) }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(guideCoverRes(guide)),
            contentDescription = null,
            modifier = Modifier
                .size(92.dp)
                .clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop
        )
        Column(Modifier.weight(1f).padding(start = 12.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text(guide.title, color = FushengText, fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                if (guide.recommended) Tag("推荐", tone = "green")
                guide.tags.take(2).forEach { Tag(it, tone = "purple") }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    guide.author,
                    color = FushengMuted,
                    style = MaterialTheme.typography.labelSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Text("${guideViews(index)} 浏览", color = FushengMuted, style = MaterialTheme.typography.labelSmall)
                Text("${guideLikes(index)} 赞", color = FushengMuted, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(start = 8.dp))
            }
        }
        Text("›", color = FushengMuted, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(start = 6.dp))
    }
}

private fun guideCategoryNames(): List<String> = listOf("摸鱼塔", "时之裂缝", "主线关卡", "限时活动", "日常资源", "阵容配队")

private fun guideCategoryDestination(category: String): AppDestination? = when (category) {
    "摸鱼塔" -> AppDestination.GuideFishingTower
    "时之裂缝" -> AppDestination.GuideTimeRift
    "主线关卡" -> AppDestination.GuideMainQuest
    "限时活动" -> AppDestination.GuideLimitedEvent
    "日常资源" -> AppDestination.GuideDailyResource
    "阵容配队" -> AppDestination.GuideTeamBuild
    else -> null
}

@Composable
private fun GuideCategoryScreenV2(category: String, repositories: AppRepositories, navigate: (AppDestination) -> Unit) =
    Page(onBack = { navigate(AppDestination.Guides) }, title = "${category}攻略") {
        val guides = guideCategoryItems(category, repositories.visitor.loginPage().guideArticles)
        GuideOverviewHeroV2(category, guides.firstOrNull(), navigate)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            HomeMetric("攻略", guides.size.toString(), Modifier.weight(1f))
            HomeMetric("推荐", guides.count { it.recommended }.toString(), Modifier.weight(1f))
            HomeMetric("版本", "V2.4", Modifier.weight(1f))
        }
        guides.forEachIndexed { index, guide ->
            GuideListCardV2(guide, index, navigate)
        }
        Spacer(Modifier.height(18.dp))
    }

private fun guideCategorySubtitle(category: String): String = when (category) {
    "摸鱼塔" -> "赛季冲层、词缀应对和奖励兑换路线"
    "时之裂缝" -> "裂缝机制、首领打法和碎片收益规划"
    "主线关卡" -> "主线推进、属性克制和三星通关要点"
    "限时活动" -> "活动商店、积分路线和体力投入建议"
    "日常资源" -> "每日资源、体力分配和养成优先级"
    "阵容配队" -> "角色定位、队伍构筑和关卡适配"
    else -> "精选攻略列表"
}

private fun guideCategoryItems(category: String, baseGuides: List<Guide>): List<Guide> {
    val baseAuthor = baseGuides.firstOrNull()?.author ?: "访客攻略"
    val version = baseGuides.firstOrNull()?.version ?: "V2.4"
    val updatedAt = baseGuides.firstOrNull()?.updatedAt ?: "2026-05-30"
    fun item(id: String, title: String, summary: String, tags: List<String>, recommended: Boolean = false) = Guide(
        id = id,
        title = title,
        summary = summary,
        category = category,
        version = version,
        author = baseAuthor,
        tags = tags,
        updatedAt = updatedAt,
        recommended = recommended,
        content = listOf(
            summary,
            "先确认当前账号资源和角色练度，再按推荐顺序处理关键节点。",
            "遇到卡点时优先检查阵容定位、属性克制、技能循环和资源投入是否匹配。"
        )
    )
    return when (category) {
        "摸鱼塔" -> listOf(
            item("tower1", "摸鱼塔新赛季冲层路线", "按塔层词缀拆解推荐阵容和每日冲层节奏。", listOf("冲层", "赛季"), true),
            item("tower2", "低练度摸鱼塔通关思路", "用稳定控制和治疗位降低练度压力。", listOf("低配", "容错")),
            item("tower3", "塔层词缀应对表", "整理常见词缀、危险回合和替补角色。", listOf("词缀", "机制")),
            item("tower4", "摸鱼塔奖励兑换顺序", "先换稀缺养成材料，再补通用资源。", listOf("奖励", "兑换"))
        )
        "时之裂缝" -> listOf(
            item("rift1", "时之裂缝探秘路线", "按区域顺序规划探索路线，减少重复消耗。", listOf("探索", "路线"), true),
            item("rift2", "裂缝首领机制速查", "拆解首领行动轴、爆发窗口和防御节点。", listOf("首领", "机制")),
            item("rift3", "时空碎片收益规划", "按兑换价值整理碎片使用优先级。", listOf("碎片", "收益")),
            item("rift4", "裂缝异常状态处理", "应对沉默、冻结、减速和持续伤害。", listOf("异常", "净化"))
        )
        "主线关卡" -> listOf(
            item("main1", "布魔开荒路线总览", "从主线推进、每日体力、角色练度整理前期路线。", listOf("开荒", "资源"), true),
            item("main2", "属性克制与关卡判断", "进关前先看敌方属性、攻击节奏和控制方式。", listOf("属性", "机制")),
            item("main3", "精英关卡三星要点", "整理三星条件、站位调整和关键回合处理。", listOf("三星", "精英")),
            item("main4", "主线 BOSS 行动轴", "记录常见 BOSS 技能轮次和规避时机。", listOf("BOSS", "行动轴"))
        )
        "限时活动" -> listOf(
            item("event1", "活动商店兑换优先级", "按稀缺度和账号阶段安排兑换顺序。", listOf("商店", "兑换"), true),
            item("event2", "限时挑战积分路线", "拆解积分档位、低配阵容和加成来源。", listOf("积分", "挑战")),
            item("event3", "活动体力投入建议", "对比活动本和常规本收益，避免资源浪费。", listOf("体力", "收益")),
            item("event4", "联动任务快速完成表", "整理每日任务、一次性任务和补漏时间。", listOf("任务", "联动"))
        )
        "日常资源" -> listOf(
            item("daily1", "每日资源规划", "按收益优先级整理每日必做内容。", listOf("日常", "体力"), true),
            item("daily2", "技能材料刷取路线", "根据主力角色技能缺口安排材料副本。", listOf("技能", "材料")),
            item("daily3", "金币与经验本收益对比", "判断当前阶段应该刷金币还是经验。", listOf("金币", "经验")),
            item("daily4", "周常资源补漏清单", "周末前检查商店、任务和活动资源。", listOf("周常", "清单"))
        )
        "阵容配队" -> listOf(
            item("team1", "队伍构筑基础", "按输出、治疗、守护、辅助和妨碍拆解配队思路。", listOf("阵容", "定位"), true),
            item("team2", "低配控制队实战指南", "用控制链和减伤窗口解决高压关卡。", listOf("控制", "低配")),
            item("team3", "速攻阵容角色替换表", "整理核心位、替补位和缺角替代方案。", listOf("速攻", "替换")),
            item("team4", "全域招募配队联动", "根据招募结果快速判断可用队伍方向。", listOf("招募", "协作"))
        )
        else -> baseGuides
    }
}

private fun guideViews(index: Int): String = listOf("1.2w", "8.5k", "2.1w", "6.3k", "4.8k").getOrElse(index) { "3.2k" }

private fun guideLikes(index: Int): String = listOf("842", "531", "1.2k", "416", "288").getOrElse(index) { "192" }

private fun guideCoverRes(guide: Guide): Int = when {
    guide.id == "g1" || guide.id.startsWith("main") -> R.drawable.fs_visitor_cover
    guide.id == "g2" || guide.id.startsWith("daily") -> R.drawable.fs_guide_cover_rain1
    guide.id == "g3" || guide.id.startsWith("team") || guide.id.startsWith("rift") -> R.drawable.fs_guide_cover_rain2
    guide.id.startsWith("tower") || guide.id.startsWith("event") -> R.drawable.fs_guide_cover_rain3
    else -> R.drawable.fs_guide_cover_rain3
}

@Composable
private fun GuideDetailScreen(guide: Guide, characters: List<GameCharacter>, navigate: (AppDestination) -> Unit) =
    Page(onBack = { navigate(AppDestination.Guides) }, title = "攻略详情") {
        PageTitle(guide.title, "作者：${guide.author}")
        Image(
            painter = painterResource(guideCoverRes(guide)),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop
        )
        ChipRows(listOf(guide.category, "适用版本：${guide.version}", "更新时间：${guide.updatedAt}", "已验证"))
        FushengCard {
            Text("攻略正文", fontWeight = FontWeight.Bold)
            guide.content.forEachIndexed { index, paragraph ->
                Text("${index + 1}. $paragraph", color = FushengText)
            }
        }
        SectionHeader("角色适配")
        characters.take(3).forEach { CharacterRow(it) { navigate(AppDestination.CharacterDetail) } }
        SectionHeader("相关攻略")
        listOf("低配控制队实战指南", "全域招募角色定位速查").forEach { ListRow(it, "点击查看相关攻略") }
        SectionHeader("评论区")
        listOf("这套路线很适合新手。", "建议补一个材料清单。").forEach { ListRow("玩家评论", it) }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SecondaryButton("收藏", Modifier.weight(1f)) { }
            SecondaryButton("评论", Modifier.weight(1f)) { }
            PrimaryButton("生成长图", Modifier.weight(1f)) { navigate(AppDestination.ShareGuide) }
        }
    }

@Composable
private fun GuideStageDetailScreenV2(guide: Guide, navigate: (AppDestination) -> Unit) =
    Page(onBack = { navigate(AppDestination.Guides) }, title = "摸鱼塔攻略") {
        Image(
            painter = painterResource(R.drawable.fs_visitor_cover),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .clip(RoundedCornerShape(18.dp)),
            contentScale = ContentScale.Crop
        )

        FushengCard {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Tag("高难度关卡", selected = true)
                Tag("通关率 12%", tone = "purple")
            }
            Spacer(Modifier.height(10.dp))
            Text("第 100 层 - 梦魇深渊", color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.headlineSmall)
            Text("建议挑战等级：Lv.80+", color = FushengMuted)
        }

        GuideStageSectionTitle("关卡机制解析", "☠")
        FushengCard {
            Text("深渊梦魇（暗属性）", color = FushengBlue, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Text(
                "首领具有极高物理防御，并在生命值低于 50% 时进入狂暴状态，大幅提升攻击速度。",
                color = FushengMuted
            )
            Spacer(Modifier.height(10.dp))
            GuideMechanicRow(
                "梦魇吞噬（核心技能）",
                "每 20 秒释放一次全屏 AOE，需要使用护盾技能抵挡，否则附带减疗效果。",
                FushengPurple
            )
            GuideMechanicRow(
                "暗影冲刺",
                "锁定距离最远的单位进行冲刺，造成高额伤害。建议安排坦克站在最远端吸引仇恨。",
                FushengGreen
            )
        }

        FushengCard(tonal = true) {
            Text("相关攻略", color = FushengText, fontWeight = FontWeight.Bold)
            Text(guide.title, color = FushengMuted)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SecondaryButton("生成长图", Modifier.weight(1f)) { navigate(AppDestination.ShareGuide) }
                PrimaryButton("返回攻略", Modifier.weight(1f)) { navigate(AppDestination.Guides) }
            }
        }
        Spacer(Modifier.height(18.dp))
    }

@Composable
private fun GuideStageSectionTitle(title: String, marker: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(0.dp, Color.Transparent)
            .padding(top = 4.dp, bottom = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(marker, color = FushengBlue, fontWeight = FontWeight.Bold, modifier = Modifier.width(28.dp))
        Text(title, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
    }
}

@Composable
private fun GuideMechanicRow(title: String, description: String, accent: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFF7F9FC))
            .padding(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(accent)
                .padding(top = 4.dp)
        )
        Column(modifier = Modifier.padding(start = 10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, color = FushengText, fontWeight = FontWeight.Bold)
            Text(description, color = FushengMuted)
        }
    }
}

@Composable
private fun GuideTeamPlanCard(title: String, label: String, roles: List<String>, description: String) {
    FushengCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(title, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
            Tag(label, selected = label.contains("首选"), tone = if (label.contains("高配")) "green" else "blue")
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            roles.forEachIndexed { index, role ->
                val color = when (index) {
                    0 -> FushengBlueSoft
                    1 -> FushengPurpleSoft
                    else -> FushengGreenSoft
                }
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(999.dp))
                        .background(color),
                    contentAlignment = Alignment.Center
                ) {
                    Text(role, color = FushengBlue, fontWeight = FontWeight.Bold)
                }
            }
        }
        Text(description, color = FushengMuted)
    }
}

@Composable
private fun GuideTimelineStep(step: String, title: String, description: String, danger: Boolean) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(if (danger) Color(0xFFE5484D) else FushengBlue),
            contentAlignment = Alignment.Center
        ) {
            Text(step, color = Color.White, fontWeight = FontWeight.Bold)
        }
        Column(modifier = Modifier.padding(start = 12.dp, bottom = 18.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(title, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Text(description, color = FushengMuted)
        }
    }
}

@Composable
private fun ShareGuideScreen(navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.GuideDetail) }, title = "生成分享长图") {
    PageTitle("生成分享长图", "保存图片或分享攻略到外部平台")
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(FushengBlueSoft)
            .border(1.dp, FushengLine, RoundedCornerShape(18.dp))
            .padding(18.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("布魔开荒路线总览", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
            Text("适用版本：V2.4", color = FushengMuted)
            ChipRows(listOf("核心角色", "青岚", "墨羽", "白芷"))
            Text("要点一：优先培养核心输出")
            Text("要点二：保留治疗位提高容错")
            Text("要点三：成型后补控制链")
            Text("作者：高玩先锋  浮生社区", color = FushengMuted)
        }
    }
    SectionHeader("样式选择")
    ChipRows(listOf("清爽白", "浅蓝卡片", "角色重点"), setOf("浅蓝卡片"))
    SectionHeader("显示内容")
    listOf("显示作者", "显示评论数", "显示收藏数", "显示社区水印").forEach { ToggleRow(it, true) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        SecondaryButton("取消", Modifier.weight(1f)) { navigate(AppDestination.GuideDetail) }
        SecondaryButton("保存图片", Modifier.weight(1f)) { }
        PrimaryButton("分享攻略", Modifier.weight(1f)) { }
    }
}

@Composable
private fun CharacterIndexScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Guides) }, title = "角色图鉴") {
    PageTitle("角色图鉴", "按定位、稀有度和元素快速筛选")
    ChipRows(listOf("全部", "输出", "辅助", "治疗", "坦克"), setOf("全部"))
    repositories.guide.characters().forEach { CharacterRow(it) { navigate(AppDestination.CharacterDetail) } }
    SecondaryButton("角色对比", Modifier.fillMaxWidth()) { navigate(AppDestination.CharacterCompare) }
}

@Composable
private fun CharacterRow(character: GameCharacter, onClick: () -> Unit) {
    FushengCard(modifier = Modifier.clickable { onClick() }) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Avatar(character.name)
            Column(Modifier.weight(1f).padding(start = 12.dp)) {
                Text(character.name, fontWeight = FontWeight.Bold)
                Text("${character.rarity} · ${character.role} · ${character.element}", color = FushengMuted)
                Text(character.description, color = FushengMuted)
            }
        }
    }
}

@Composable
private fun CharacterDetailScreen(character: GameCharacter, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.CharacterIndex) }, title = "角色详情") {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Avatar(character.name, 64)
        Column(Modifier.padding(start = 14.dp)) {
            Text(character.name, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("${character.rarity} · ${character.role} · ${character.element}", color = FushengMuted)
        }
    }
    FushengCard {
        Text("角色定位", fontWeight = FontWeight.Bold)
        Text(character.description, color = FushengMuted)
    }
    FushengCard {
        Text("技能与适配", fontWeight = FontWeight.Bold)
        Text("适合开荒、招募补位和组合模拟，推荐与墨羽、白芷搭配。", color = FushengMuted)
    }
    PrimaryButton("加入角色对比", Modifier.fillMaxWidth()) { navigate(AppDestination.CharacterCompare) }
}

@Composable
private fun CharacterCompareScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.CharacterIndex) }, title = "角色对比") {
    PageTitle("角色对比", "比较属性、定位与阵容适配")
    val characters = repositories.guide.characters().take(3)
    characters.forEach { CharacterRow(it) {} }
    FushengCard(tonal = true) {
        Text("对比结论", fontWeight = FontWeight.Bold)
        Text("青岚适合辅助推进，墨羽适合爆发输出，白芷适合开荒治疗。", color = FushengMuted)
    }
}

private data class AssistantRole(
    val id: String,
    val name: String,
    val rarity: String,
    val element: String,
    val role: String
)

private data class AssistantTeamMember(
    val role: AssistantRole,
    val bond: Int
)

private data class AssistantTeam(
    val id: String,
    val rank: Int,
    val name: String,
    val damage: String,
    val rounds: String,
    val members: List<AssistantTeamMember>
)

private data class SimulatorLaunchState(
    val roles: List<AssistantRole>,
    val bondMap: Map<String, Int>
)

private var pendingSimulatorLaunch: SimulatorLaunchState? = null

private data class ManualActionRecord(
    val turn: Int,
    val slot: Int,
    val roleName: String,
    val action: String,
    val damage: Long
)

private data class ManualSimulatorState(
    val turn: Int = 1,
    val actorIndex: Int = 0,
    val totalDamage: Long = 0L,
    val records: List<ManualActionRecord> = emptyList()
)

private fun assistantRoles(): List<AssistantRole> = listOf(
    AssistantRole("10001", "巴尔", "SSR", "火属性", "攻击者"),
    AssistantRole("10002", "撒旦", "SSR", "暗属性", "守护者"),
    AssistantRole("10003", "伊布力斯", "SSR", "光属性", "攻击者"),
    AssistantRole("10004", "赛露西亚", "SSR", "风属性", "辅助者"),
    AssistantRole("10005", "兰儿", "SSR", "水属性", "攻击者"),
    AssistantRole("10006", "露露", "SSR", "风属性", "治疗者"),
    AssistantRole("10017", "祭巴", "SSR", "暗属性", "攻击者"),
    AssistantRole("10025", "偶伊", "SSR", "水属性", "妨碍者"),
    AssistantRole("10026", "黑白", "SSR", "火属性", "辅助者"),
    AssistantRole("10008", "KS-Ⅷ", "SSR", "暗属性", "攻击者"),
    AssistantRole("10037", "蛇后", "SSR", "火属性", "妨碍者"),
    AssistantRole("10027", "复旦", "SSR", "光属性", "守护者"),
    AssistantRole("10028", "千鹤", "SSR", "风属性", "攻击者"),
    AssistantRole("10057", "煌星", "SSR", "暗属性", "辅助者"),
    AssistantRole("10029", "夏狐", "SSR", "水属性", "攻击者"),
    AssistantRole("10030", "夏露", "SSR", "水属性", "辅助者"),
    AssistantRole("10031", "夏机", "SSR", "光属性", "妨碍者"),
    AssistantRole("10032", "夏娜", "SSR", "光属性", "攻击者"),
    AssistantRole("10007", "圣米勒", "SSR", "光属性", "攻击者"),
    AssistantRole("10034", "安丝蒂", "SSR", "火属性", "攻击者"),
    AssistantRole("10035", "安丝娜", "SSR", "水属性", "攻击者"),
    AssistantRole("10033", "睡萝", "SSR", "暗属性", "妨碍者"),
    AssistantRole("10039", "血族", "SSR", "暗属性", "攻击者"),
    AssistantRole("10058", "沃沃", "SSR", "风属性", "攻击者"),
    AssistantRole("10060", "圣女", "SSR", "光属性", "治疗者"),
    AssistantRole("10056", "堕龙", "SSR", "水属性", "守护者"),
    AssistantRole("10045", "伊吹", "SSR", "火属性", "攻击者"),
    AssistantRole("10040", "火军", "SSR", "火属性", "攻击者"),
    AssistantRole("10043", "小王", "SSR", "风属性", "攻击者"),
    AssistantRole("10059", "马娘", "SSR", "风属性", "攻击者"),
    AssistantRole("10083", "店長", "SSR", "暗属性", "辅助者"),
    AssistantRole("10052", "圣艾", "SSR", "暗属性", "攻击者"),
    AssistantRole("10053", "圣矮", "SSR", "水属性", "治疗者"),
    AssistantRole("10054", "驯鹿", "SSR", "火属性", "守护者"),
    AssistantRole("10067", "春剑", "SSR", "光属性", "攻击者"),
    AssistantRole("10079", "春忍", "SSR", "火属性", "攻击者"),
    AssistantRole("10072", "花巴", "SSR", "火属性", "辅助者"),
    AssistantRole("10081", "花伊", "SSR", "光属性", "攻击者"),
    AssistantRole("10082", "花旦", "SSR", "暗属性", "攻击者"),
    AssistantRole("10084", "咪噜", "SSR", "火属性", "攻击者"),
    AssistantRole("10018", "古勇", "SSR", "风属性", "守护者"),
    AssistantRole("10019", "现勇", "SSR", "光属性", "攻击者"),
    AssistantRole("10020", "未勇", "SSR", "风属性", "妨碍者"),
    AssistantRole("10050", "凯萨", "SSR", "火属性", "妨碍者"),
    AssistantRole("10075", "梦鹤", "SSR", "风属性", "辅助者"),
    AssistantRole("10076", "梦露", "SSR", "风属性", "攻击者"),
    AssistantRole("10049", "法雅", "SSR", "火属性", "治疗者"),
    AssistantRole("10100", "兔姬", "SSR", "光属性", "妨碍者"),
    AssistantRole("10042", "夏伊", "SSR", "水属性", "攻击者"),
    AssistantRole("10090", "夏天", "SSR", "水属性", "攻击者"),
    AssistantRole("10091", "夏黑", "SSR", "光属性", "辅助者"),
    AssistantRole("10092", "夏梦", "SSR", "水属性", "攻击者"),
    AssistantRole("10074", "雪姬", "SSR", "水属性", "攻击者"),
    AssistantRole("10085", "花魁", "SSR", "暗属性", "治疗者"),
    AssistantRole("10088", "星紅", "SSR", "火属性", "攻击者"),
    AssistantRole("10089", "银蓝", "SSR", "水属性", "守护者"),
    AssistantRole("10063", "大女仆", "SSR", "光属性", "辅助者"),
    AssistantRole("10066", "千咒", "SSR", "暗属性", "攻击者"),
    AssistantRole("10093", "星娜", "SSR", "光属性", "攻击者"),
    AssistantRole("10094", "基基", "SSR", "暗属性", "攻击者"),
    AssistantRole("10068", "莲", "SSR", "火属性", "治疗者"),
    AssistantRole("10047", "狄", "SSR", "风属性", "攻击者"),
    AssistantRole("10095", "小骑", "SSR", "光属性", "守护者"),
    AssistantRole("10096", "血魔", "SSR", "暗属性", "辅助者"),
    AssistantRole("10062", "商狐", "SSR", "水属性", "治疗者"),
    AssistantRole("10024", "死灵", "SSR", "暗属性", "攻击者"),
    AssistantRole("10097", "性艾", "SSR", "风属性", "攻击者"),
    AssistantRole("10098", "圣狐", "SSR", "光属性", "攻击者"),
    AssistantRole("10021", "贤者", "SSR", "风属性", "治疗者"),
    AssistantRole("10106", "春王", "SSR", "风属性", "妨碍者"),
    AssistantRole("10107", "春矮", "SSR", "火属性", "攻击者"),
    AssistantRole("10108", "可巴", "SSR", "火属性", "治疗者"),
    AssistantRole("10109", "可伊", "SSR", "光属性", "辅助者"),
    AssistantRole("10110", "可旦", "SSR", "暗属性", "妨碍者"),
    AssistantRole("10069", "铃兰", "SSR", "火属性", "辅助者"),
    AssistantRole("10078", "猫露", "SSR", "水属性", "妨碍者"),
    AssistantRole("10114", "魔将", "SSR", "暗属性", "攻击者"),
    AssistantRole("10115", "风军", "SSR", "风属性", "治疗者"),
    AssistantRole("10048", "莫默", "SSR", "水属性", "攻击者"),
    AssistantRole("10111", "护琳", "SSR", "暗属性", "治疗者"),
    AssistantRole("10113", "护凯", "SSR", "暗属性", "攻击者"),
    AssistantRole("10116", "夏勇", "SSR", "火属性", "攻击者"),
    AssistantRole("10117", "夏巴", "SSR", "水属性", "攻击者"),
    AssistantRole("10118", "夏菲", "SSR", "光属性", "治疗者"),
    AssistantRole("10119", "夏艾", "SSR", "火属性", "治疗者"),
    AssistantRole("10120", "风矮", "SSR", "风属性", "妨碍者"),
    AssistantRole("10121", "白娜", "SSR", "风属性", "辅助者"),
    AssistantRole("10071", "丝塔夏", "SSR", "火属性", "攻击者"),
    AssistantRole("10077", "黑鹰", "SSR", "水属性", "治疗者"),
    AssistantRole("10122", "天兔", "SSR", "光属性", "辅助者"),
    AssistantRole("10123", "咪黑", "SSR", "暗属性", "攻击者"),
    AssistantRole("10124", "香草奈若", "SSR", "火属性", "攻击者"),
    AssistantRole("10125", "万勇", "SSR", "暗属性", "辅助者"),
    AssistantRole("10126", "小白", "SSR", "火属性", "辅助者"),
    AssistantRole("10131", "时御", "SSR", "暗属性", "攻击者"),
    AssistantRole("10132", "女爵", "SSR", "水属性", "妨碍者"),
    AssistantRole("10127", "圣萝", "SSR", "水属性", "辅助者"),
    AssistantRole("10128", "圣伊", "SSR", "光属性", "攻击者"),
    AssistantRole("10129", "性鹿", "SSR", "风属性", "守护者"),
    AssistantRole("10130", "莎琳娜", "SSR", "风属性", "攻击者"),
    AssistantRole("10022", "狂犬", "SSR", "火属性", "攻击者"),
    AssistantRole("10023", "副手", "SSR", "火属性", "守护者"),
    AssistantRole("10133", "奈奈美", "SSR", "暗属性", "辅助者"),
    AssistantRole("10134", "闪黑", "SSR", "风属性", "治疗者"),
    AssistantRole("10135", "风蛇", "SSR", "风属性", "攻击者"),
    AssistantRole("10136", "雪豹", "SSR", "水属性", "妨碍者"),
    AssistantRole("10137", "风铃", "SSR", "风属性", "攻击者"),
    AssistantRole("10138", "睡露", "SSR", "暗属性", "治疗者"),
    AssistantRole("10139", "睡托", "SSR", "光属性", "攻击者"),
    AssistantRole("10140", "主祭", "SSR", "暗属性", "守护者"),
    AssistantRole("10141", "皮娜", "SSR", "风属性", "攻击者"),
    AssistantRole("10142", "夏鹤", "SSR", "火属性", "攻击者"),
    AssistantRole("10143", "夏王", "SSR", "水属性", "治疗者"),
    AssistantRole("10144", "夏凯", "SSR", "水属性", "攻击者"),
    AssistantRole("10145", "夏旦", "SSR", "光属性", "辅助者"),
    AssistantRole("10146", "魔剑", "SSR", "暗属性", "攻击者"),
    AssistantRole("10147", "鬼厨", "SSR", "风属性", "妨碍者"),
    AssistantRole("10148", "酒静", "SSR", "水属性", "攻击者"),
    AssistantRole("10149", "椿", "SSR", "火属性", "妨碍者"),
    AssistantRole("10044", "占星", "SSR", "暗属性", "辅助者"),
    AssistantRole("10150", "兔勇", "SSR", "光属性", "攻击者"),
    AssistantRole("10151", "兔伊", "SSR", "风属性", "辅助者"),
    AssistantRole("10152", "苏珊", "SSR", "暗属性", "治疗者"),
    AssistantRole("10153", "小撒旦", "SSR", "暗属性", "攻击者"),
    AssistantRole("10154", "仆奈", "SSR", "水属性", "守护者"),
    AssistantRole("10155", "火机", "SSR", "火属性", "攻击者"),
    AssistantRole("10156", "诞巴", "SSR", "火属性", "攻击者"),
    AssistantRole("10157", "诞牧", "SSR", "光属性", "辅助者"),
    AssistantRole("10158", "诞军", "SSR", "光属性", "守护者"),
    AssistantRole("10175", "诞姬", "SSR", "水属性", "治疗者"),
    AssistantRole("10159", "春菲", "SSR", "水属性", "辅助者"),
    AssistantRole("10161", "赤龙", "SSR", "火属性", "妨碍者"),
    AssistantRole("10162", "信艾", "SSR", "暗属性", "攻击者"),
    AssistantRole("10163", "夜凯", "SSR", "暗属性", "攻击者"),
    AssistantRole("10164", "风魁", "SSR", "风属性", "守护者"),
    AssistantRole("10165", "米娅", "SSR", "风属性", "攻击者"),
    AssistantRole("10166", "白熊", "SSR", "光属性", "辅助者"),
    AssistantRole("10176", "肥婆", "SSR", "光属性", "妨碍者"),
    AssistantRole("10167", "拉黑", "SSR", "火属性", "辅助者"),
    AssistantRole("10168", "拉尤", "SSR", "风属性", "治疗者"),
    AssistantRole("10169", "兔妈", "SSR", "暗属性", "妨碍者"),
    AssistantRole("10170", "妻狐", "SSR", "水属性", "攻击者"),
    AssistantRole("10171", "暑伊", "SSR", "风属性", "攻击者"),
    AssistantRole("10172", "夏鹿", "SSR", "光属性", "治疗者"),
    AssistantRole("10173", "夏狂", "SSR", "水属性", "攻击者"),
    AssistantRole("10174", "鯊魚", "SSR", "暗属性", "守护者"),
    AssistantRole("10160", "觉勇", "SSR", "光属性", "攻击者"),
    AssistantRole("10177", "天美", "SSR", "光属性", "辅助者"),
    AssistantRole("10178", "机巴", "SSR", "风属性", "攻击者"),
    AssistantRole("10179", "护露", "SSR", "火属性", "治疗者"),
    AssistantRole("10180", "优璃", "SSR", "水属性", "妨碍者"),
    AssistantRole("10181", "悠勇", "SSR", "火属性", "守护者"),
    AssistantRole("10182", "勇妈", "SSR", "暗属性", "辅助者"),
    AssistantRole("10183", "水军", "SSR", "水属性", "攻击者"),
    AssistantRole("10184", "小兔妈", "SSR", "暗属性", "治疗者"),
    AssistantRole("10185", "仙子", "SSR", "光属性", "攻击者"),
    AssistantRole("10186", "仆王", "SSR", "水属性", "守护者"),
    AssistantRole("10187", "露媞", "SSR", "暗属性", "妨碍者"),
    AssistantRole("10188", "丧伊", "SSR", "光属性", "辅助者"),
    AssistantRole("10189", "丧旦", "SSR", "火属性", "攻击者"),
    AssistantRole("10190", "丧巴", "SSR", "水属性", "治疗者"),
    AssistantRole("10191", "丧娜", "SSR", "风属性", "攻击者"),
    AssistantRole("10192", "花静", "SSR", "暗属性", "攻击者"),
    AssistantRole("10193", "神兔", "SSR", "光属性", "守护者"),
    AssistantRole("10194", "花艾", "SSR", "火属性", "攻击者"),
    AssistantRole("10195", "花勇", "SSR", "光属性", "妨碍者"),
    AssistantRole("10196", "花矮", "SSR", "风属性", "辅助者"),
    AssistantRole("10197", "小泱", "SSR", "光属性", "攻击者"),
    AssistantRole("10198", "毛毛", "SSR", "暗属性", "攻击者"),
    AssistantRole("10199", "埃菲", "SSR", "水属性", "辅助者"),
    AssistantRole("10200", "埃天", "SSR", "风属性", "妨碍者"),
    AssistantRole("10201", "魔兔妈", "SSR", "火属性", "攻击者"),
    AssistantRole("10202", "娜莉", "SSR", "暗属性", "守护者"),
    AssistantRole("10203", "乙姬", "SSR", "火属性", "攻击者"),
    AssistantRole("10204", "夏军", "SSR", "火属性", "辅助者"),
    AssistantRole("10205", "夏奈", "SSR", "水属性", "攻击者"),
    AssistantRole("10206", "莉可菈", "SSR", "风属性", "守护者"),
    AssistantRole("10009", "艾可", "SR", "暗属性", "辅助者"),
    AssistantRole("10012", "凛月", "SR", "风属性", "攻击者"),
    AssistantRole("10013", "神无雪", "SR", "火属性", "攻击者"),
    AssistantRole("10036", "娜芙菈菈", "SR", "风属性", "守护者"),
    AssistantRole("10038", "托特拉", "SR", "光属性", "攻击者"),
    AssistantRole("10041", "小萤", "SR", "水属性", "治疗者"),
    AssistantRole("10055", "塔诺西雅", "SR", "光属性", "辅助者")
)

private fun sampleAssistantTeams(): List<AssistantTeam> {
    val roles = assistantRoles().associateBy { it.id }
    fun role(id: String): AssistantRole = roles.getValue(id)
    return listOf(
        AssistantTeam(
            "sample-team-1",
            1,
            "小决队",
            "299.03亿",
            "13",
            listOf(
                AssistantTeamMember(role("10001"), 5),
                AssistantTeamMember(role("10003"), 5),
                AssistantTeamMember(role("10004"), 5),
                AssistantTeamMember(role("10005"), 5),
                AssistantTeamMember(role("10006"), 5)
            )
        ),
        AssistantTeam(
            "sample-team-2",
            2,
            "鬼厨队",
            "145.50亿",
            "9",
            listOf(
                AssistantTeamMember(role("10002"), 3),
                AssistantTeamMember(role("10017"), 2),
                AssistantTeamMember(role("10025"), 1),
                AssistantTeamMember(role("10004"), 1),
                AssistantTeamMember(role("10001"), 3)
            )
        ),
        AssistantTeam(
            "sample-team-3",
            3,
            "开荒队",
            "112.17亿",
            "8",
            listOf(
                AssistantTeamMember(role("10005"), 5),
                AssistantTeamMember(role("10006"), 5),
                AssistantTeamMember(role("10035"), 1),
                AssistantTeamMember(role("10008"), 1),
                AssistantTeamMember(role("10003"), 2)
            )
        )
    )
}

private fun RemoteAssistantRole.toUiRole(): AssistantRole = AssistantRole(
    id = id,
    name = name,
    rarity = rarity,
    element = element,
    role = role
)

private fun RemoteAssistantTeam.toUiTeam(): AssistantTeam = AssistantTeam(
    id = id,
    rank = rank,
    name = name,
    damage = damage,
    rounds = rounds,
    members = members.map { member ->
        AssistantTeamMember(member.role.toUiRole(), member.bond)
    }
)

@Composable
private fun rememberAssistantRoles(repository: AssistantRepository): List<AssistantRole> {
    val fallback = remember { assistantRoles() }
    val state = produceState(initialValue = fallback, repository) {
        value = withContext(Dispatchers.IO) {
            repository.roles().map { it.toUiRole() }.ifEmpty { fallback }
        }
    }
    return state.value
}

private val AssistantElementFilterOptions = listOf("全部", "水属性", "火属性", "光属性", "暗属性", "风属性")

private fun matchesAssistantElement(role: AssistantRole, selectedElement: String): Boolean =
    selectedElement == "全部" || role.element == selectedElement

private fun filterAssistantRolesByElement(roles: List<AssistantRole>, selectedElement: String): List<AssistantRole> =
    roles.filter { matchesAssistantElement(it, selectedElement) }

@Composable
private fun AssistantElementFilterBar(
    selectedElement: String,
    onSelect: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        AssistantElementFilterOptions.forEach { element ->
            Tag(element, selected = selectedElement == element, onClick = { onSelect(element) })
        }
    }
}

@Composable
private fun rememberAssistantTeams(repository: AssistantRepository, limit: Int = 20): List<AssistantTeam> {
    val fallback = remember { sampleAssistantTeams() }
    val state = produceState(initialValue = fallback, repository, limit) {
        value = withContext(Dispatchers.IO) {
            repository.teams(limit).map { it.toUiTeam() }.ifEmpty { fallback }
        }
    }
    return state.value
}

@Composable
private fun rememberAssistantSearchTeams(
    repository: AssistantRepository,
    selected: List<AssistantRole>,
    enabled: Boolean,
    limit: Int = 20
): List<AssistantTeam> {
    val fallback = remember { sampleAssistantTeams() }
    val key = selected.joinToString("|") { it.id }
    val state = produceState(initialValue = emptyList<AssistantTeam>(), repository, key, enabled, limit) {
        value = if (!enabled) {
            emptyList()
        } else {
            withContext(Dispatchers.IO) {
                repository.searchTeams(selected.map { it.id }, limit = limit)
                    .map { it.toUiTeam() }
                    .ifEmpty { fallback }
            }
        }
    }
    return state.value
}

@Composable
private fun rememberAssistantRecommendTeams(
    repository: AssistantRepository,
    selected: List<AssistantRole>,
    bondMap: Map<String, Int>,
    enabled: Boolean,
    limit: Int = 20
): List<AssistantTeam> {
    val fallback = remember { sampleAssistantTeams() }
    val selectedKey = selected.joinToString("|") { it.id }
    val bondKey = selected.map { "${it.id}:${bondMap[it.id] ?: 1}" }.joinToString("|")
    val state = produceState(initialValue = emptyList<AssistantTeam>(), repository, selectedKey, bondKey, enabled, limit) {
        value = if (!enabled) {
            emptyList()
        } else {
            withContext(Dispatchers.IO) {
                repository.recommendTeams(
                    ownedIds = selected.map { it.id },
                    bonds = bondMap,
                    limit = limit
                ).map { it.toUiTeam() }.ifEmpty { fallback }
            }
        }
    }
    return state.value
}

@Composable
private fun rememberAssistantSimulation(
    repository: AssistantRepository,
    selected: List<AssistantRole>,
    bondMap: Map<String, Int>,
    enabled: Boolean
): RemoteAssistantSimulation? {
    val selectedKey = selected.joinToString("|") { it.id }
    val bondKey = selected.map { "${it.id}:${bondMap[it.id] ?: 5}" }.joinToString("|")
    val state = produceState<RemoteAssistantSimulation?>(initialValue = null, repository, selectedKey, bondKey, enabled) {
        value = if (!enabled || selected.isEmpty()) {
            null
        } else {
            withContext(Dispatchers.IO) {
                repository.simulateTeam(
                    ids = selected.map { it.id },
                    bonds = bondMap
                )
            }
        }
    }
    return state.value
}

@Composable
private fun AssistantScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page {
    AssistantHeroCard()
    AssistantToolTabs("浮生助手", navigate)
    GridActions(
        listOf(
            "组合列表" to AppDestination.CombinationList,
            "搜索" to AppDestination.AssistantSearch,
            "注册" to AppDestination.AssistantRegister,
            "全境征才" to AppDestination.Recruit,
            "推荐团队" to AppDestination.TeamRecommend,
            "模拟器" to AppDestination.TeamSimulator,
            "Lab" to AppDestination.AssistantLab,
            "收藏" to AppDestination.AssistantFavorites
        ),
        navigate
    )
}

@Composable
private fun AssistantHeroCard() {
    val shape = RoundedCornerShape(24.dp)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(196.dp)
            .clip(shape)
            .background(Color.White)
            .border(1.dp, FushengLine, shape)
    ) {
        Image(
            painter = painterResource(R.drawable.fusheng_community_hero_v2),
            contentDescription = null,
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color.White.copy(alpha = 0.98f),
                            Color.White.copy(alpha = 0.84f),
                            Color.White.copy(alpha = 0.22f)
                        )
                    )
                )
        )
        Column(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .fillMaxWidth(0.74f)
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Tag("本站本地数据", selected = true)
            Text("浮生助手", color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.headlineSmall)
            Text("组合列表、搜索、注册、全境征才、推荐团队、模拟器和 Lab。", color = FushengMuted)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Tag("角色头像", tone = "purple")
                Tag("本地公式", tone = "green")
            }
        }
    }
}

@Composable
private fun AssistantToolHeaderCard(title: String, subtitle: String, badge: String) {
    val shape = RoundedCornerShape(22.dp)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(shape)
            .background(Color.White)
            .border(1.dp, FushengLine, shape)
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            FushengBlueSoft.copy(alpha = 0.96f),
                            Color.White.copy(alpha = 0.96f),
                            FushengPurpleSoft.copy(alpha = 0.7f)
                        )
                    )
                )
        )
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Tag(badge, selected = true)
            Text(title, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.headlineSmall)
            Text(subtitle, color = FushengMuted)
        }
    }
}

@Composable
private fun AssistantToolTabs(active: String, navigate: (AppDestination) -> Unit) {
    val items = listOf(
        "组合列表" to AppDestination.CombinationList,
        "搜索" to AppDestination.AssistantSearch,
        "注册" to AppDestination.AssistantRegister,
        "全境征才" to AppDestination.Recruit,
        "推荐团队" to AppDestination.TeamRecommend,
        "模拟器" to AppDestination.TeamSimulator,
        "Lab" to AppDestination.AssistantLab,
        "收藏" to AppDestination.AssistantFavorites
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items.forEach { (title, destination) ->
            Tag(title, selected = title == active, onClick = { navigate(destination) })
        }
    }
}

@Composable
private fun CombinationListScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Assistant) }, title = "组合列表") {
    AssistantToolTabs("组合列表", navigate)
    rememberAssistantTeams(repositories.assistant, 20).forEach { team ->
        AssistantTeamResultCard(team, onClick = { openSimulatorWithTeam(team, navigate) })
    }
}

@Composable
private fun AssistantSearchScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Assistant) }, title = "搜索") {
    val query = remember { mutableStateOf("") }
    val elementFilter = remember { mutableStateOf("全部") }
    val selected = remember { mutableStateOf<List<AssistantRole>>(emptyList()) }
    val searched = remember { mutableStateOf(false) }
    val allRoles = rememberAssistantRoles(repositories.assistant)
    val searchResults = rememberAssistantSearchTeams(repositories.assistant, selected.value, searched.value, 20)
    val visibleRoles = allRoles.filter { role ->
        val matchesName = query.value.isBlank() || role.name.contains(query.value.trim(), ignoreCase = true)
        matchesName && matchesAssistantElement(role, elementFilter.value)
    }

    AssistantToolTabs("搜索", navigate)
    FushengCard(tonal = true) {
        Text("搜索条件", color = FushengText, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = query.value,
            onValueChange = { query.value = it.take(16) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("搜索角色") },
            singleLine = true
        )
        Spacer(Modifier.height(10.dp))
        Text("已选：${selected.value.ifEmpty { emptyList() }.joinToString(" / ") { it.name }.ifBlank { "无" }}", color = FushengBlue)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 10.dp)) {
            PrimaryButton("开始搜索", Modifier.weight(1f)) { searched.value = true }
            SecondaryButton("清空条件", Modifier.weight(1f)) {
                selected.value = emptyList()
                elementFilter.value = "全部"
                searched.value = false
            }
        }
        Spacer(Modifier.height(12.dp))
        Text("属性筛选", color = FushengMuted, style = MaterialTheme.typography.labelMedium)
        AssistantElementFilterBar(elementFilter.value) { elementFilter.value = it }
    }
    AssistantCharacterGrid(
        roles = visibleRoles,
        selected = selected.value,
        bondMap = emptyMap(),
        maxSelection = 5,
        selectText = "点击选择",
        compactFiveColumns = true
    ) { role ->
        selected.value = toggleAssistantRole(selected.value, role, 5)
    }
    if (searched.value) {
        SectionHeader("搜索结果")
        searchResults.forEach { team -> AssistantTeamResultCard(team, onClick = { openSimulatorWithTeam(team, navigate) }) }
    }
}

@Composable
private fun AssistantRegisterScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Assistant) }, title = "注册") {
    val selected = remember { mutableStateOf<List<AssistantRole>>(emptyList()) }
    val elementFilter = remember { mutableStateOf("全部") }
    val allRoles = rememberAssistantRoles(repositories.assistant)
    val visibleRoles = filterAssistantRolesByElement(allRoles, elementFilter.value)
    AssistantToolTabs("注册", navigate)
    AssistantSelectedRolePanel(
        title = "注册队伍",
        subtitle = "已选角色需 5 名，点击已选角色可切换羁绊显示",
        selected = selected.value,
        bondMap = selected.value.associate { it.id to 5 },
        showSlots = true,
        compactFiveSlots = true,
        onRoleClick = {},
        onRemove = { role -> selected.value = selected.value.filterNot { it.id == role.id } }
    )
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        PrimaryButton("保存队伍", Modifier.weight(1f)) { }
        SecondaryButton("清空选择", Modifier.weight(1f)) {
            selected.value = emptyList()
            elementFilter.value = "全部"
        }
    }
    AssistantElementFilterBar(elementFilter.value) { elementFilter.value = it }
    AssistantCharacterGrid(
        roles = visibleRoles,
        selected = selected.value,
        bondMap = emptyMap(),
        maxSelection = 5,
        selectText = "点击加入",
        compactFiveColumns = true
    ) { role ->
        selected.value = toggleAssistantRole(selected.value, role, 5)
    }
}

@Composable
private fun TeamRecommendScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Assistant) }, title = "推荐团队") {
    val selected = remember { mutableStateOf<List<AssistantRole>>(emptyList()) }
    val bondMap = remember { mutableStateOf<Map<String, Int>>(emptyMap()) }
    val elementFilter = remember { mutableStateOf("全部") }
    val calculated = remember { mutableStateOf(false) }
    val allRoles = rememberAssistantRoles(repositories.assistant)
    val visibleRoles = filterAssistantRolesByElement(allRoles, elementFilter.value)
    val recommendResults = rememberAssistantRecommendTeams(repositories.assistant, selected.value, bondMap.value, calculated.value, 20)
    AssistantToolTabs("推荐团队", navigate)
    FushengCard(tonal = true) {
        Text("推荐队伍条件", color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
        Text("已选角色可超过 5 名，点击已选角色可切换羁绊。", color = FushengMuted)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 10.dp)) {
            Tag("队伍 HP 20%+", selected = true)
            Tag("最低伤害", selected = true)
            Tag("每回合全体攻击", tone = "green")
        }
    }
    AssistantSelectedRolePanel(
        title = "推荐队伍条件",
        subtitle = "点击角色卡片右上角羁绊角标可提升羁绊",
        selected = selected.value,
        bondMap = bondMap.value,
        showSlots = false,
        compactFiveSlots = true,
        onRoleClick = { role -> bondMap.value = cycleBond(bondMap.value, role.id) },
        onRemove = { role ->
            selected.value = selected.value.filterNot { it.id == role.id }
            bondMap.value = bondMap.value - role.id
        }
    )
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        PrimaryButton("开始计算", Modifier.weight(1f)) { calculated.value = true }
        SecondaryButton("清空条件", Modifier.weight(1f)) {
            selected.value = emptyList()
            bondMap.value = emptyMap()
            elementFilter.value = "全部"
            calculated.value = false
        }
    }
    Text("属性筛选", color = FushengMuted, style = MaterialTheme.typography.labelMedium)
    AssistantElementFilterBar(elementFilter.value) { elementFilter.value = it }
    AssistantCharacterGrid(
        roles = visibleRoles,
        selected = selected.value,
        bondMap = bondMap.value,
        maxSelection = null,
        selectText = "点击加入",
        compactFiveColumns = true
    ) { role ->
        if (selected.value.any { it.id == role.id }) {
            bondMap.value = cycleBond(bondMap.value, role.id)
        } else {
            selected.value = selected.value + role
            bondMap.value = bondMap.value + (role.id to 1)
        }
    }
    if (calculated.value) {
        SectionHeader("推荐结果")
        recommendResults.forEach { team -> AssistantTeamResultCard(team, onClick = { openSimulatorWithTeam(team, navigate) }) }
    }
}

@Composable
private fun RecruitScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Assistant) }, title = "全境征才") {
    val visitorPage = repositories.visitor.loginPage()
    val quickInput = remember { mutableStateOf("") }
    val selectedTags = remember { mutableStateOf(setOf("领袖")) }
    val orderedSelectedTags = visitorPage.recruitFilterGroups
        .flatMap { it.options }
        .filter { it in selectedTags.value }
    val isSsrMode = selectedTags.value.contains("领袖")
    val candidates = repositories.visitor.filterRecruitCandidates(selectedTags.value)
    val rateResults = repositories.visitor.filterRecruitRateResults(selectedTags.value)

    AssistantToolTabs("全境征才", navigate)
    FushengCard(tonal = true) {
        OutlinedTextField(
            value = quickInput.value,
            onValueChange = { value ->
                quickInput.value = value.take(12)
                selectedTags.value = repositories.visitor.quickTags(quickInput.value)
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("快捷输入") },
            singleLine = true
        )
        Spacer(Modifier.height(10.dp))
        Text("已选：${orderedSelectedTags.ifEmpty { listOf("无") }.joinToString(" / ")}", color = FushengText)
    }

    visitorPage.recruitFilterGroups.forEach { group ->
        SectionHeader(group.title)
        RecruitFilterRows(group.options, selectedTags.value) { tag ->
            val next = selectedTags.value.toMutableSet()
            if (next.contains(tag)) {
                next.remove(tag)
            } else if (next.size < 5) {
                next.add(tag)
            }
            selectedTags.value = next
        }
    }

    FushengCard {
        Text(if (isSsrMode) "SSR 候选结果" else "SR 概率结果", fontWeight = FontWeight.Bold)
        if (isSsrMode) {
            if (candidates.isEmpty()) {
                Text("暂无结果，请调整标签组合。", color = FushengMuted)
            } else {
                candidates.forEach { candidate ->
                    RecruitCandidateRow(candidate)
                }
            }
        } else {
            if (rateResults.isEmpty()) {
                Text("暂无结果，请调整标签组合。", color = FushengMuted)
            } else {
                rateResults.forEach { result ->
                    RecruitRateResultRow(result)
                }
            }
        }
    }
}

@Composable
private fun RecruitRateResultRow(result: com.fusheng.community.data.model.RecruitRateResult) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            result.rate,
            modifier = Modifier.width(78.dp),
            color = FushengText,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.End
        )
        Text(
            result.tags.joinToString("，"),
            modifier = Modifier
                .weight(1f)
                .padding(start = 18.dp),
            color = FushengText,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun RecruitCandidateRow(candidate: com.fusheng.community.data.model.RecruitCandidate) {
    val context = LocalContext.current
    val imageRes = remember(candidate.id) {
        context.resources.getIdentifier("char_${candidate.id}", "drawable", context.packageName)
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(54.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(FushengBlueSoft),
            contentAlignment = Alignment.Center
        ) {
            if (imageRes != 0) {
                Image(
                    painter = painterResource(imageRes),
                    contentDescription = candidate.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                Text(candidate.name.take(1), color = FushengBlue, fontWeight = FontWeight.Bold)
            }
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 12.dp)
        ) {
            Text(candidate.name, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Text(
                "${candidate.rarity} · ${candidate.tags.take(4).joinToString(" / ")}",
                color = FushengMuted,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
        Text(candidate.rate, color = FushengMuted, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun RecruitFilterRows(
    items: List<String>,
    selected: Set<String>,
    onToggle: (String) -> Unit
) {
    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val columns = 5
        val gap = if (maxWidth < 360.dp) 6.dp else 8.dp
        val chipHeight = if (maxWidth < 360.dp) 34.dp else 38.dp
        val textStyle = if (maxWidth < 360.dp) {
            MaterialTheme.typography.labelSmall
        } else {
            MaterialTheme.typography.labelMedium
        }

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items.chunked(columns).forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(gap)
                ) {
                    row.forEach { item ->
                        RecruitFilterChip(
                            text = item,
                            selected = selected.contains(item),
                            textStyle = textStyle,
                            modifier = Modifier
                                .weight(1f)
                                .height(chipHeight),
                            onClick = { onToggle(item) }
                        )
                    }
                    repeat(columns - row.size) {
                        Spacer(
                            modifier = Modifier
                                .weight(1f)
                                .height(chipHeight)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RecruitFilterChip(
    text: String,
    selected: Boolean,
    textStyle: androidx.compose.ui.text.TextStyle,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(999.dp))
            .background(if (selected) FushengBlueSoft else Color.White)
            .then(if (selected) Modifier.border(1.dp, FushengBlue, RoundedCornerShape(999.dp)) else Modifier)
            .clickable { onClick() }
            .padding(horizontal = 2.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (selected) FushengBlue else FushengMuted,
            style = textStyle,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center
        )
    }
}

private fun openSimulatorWithTeam(team: AssistantTeam, navigate: (AppDestination) -> Unit) {
    val roles = team.members.map { it.role }.take(5)
    if (roles.size == 5) {
        pendingSimulatorLaunch = SimulatorLaunchState(
            roles = roles,
            bondMap = team.members.take(5).associate { it.role.id to it.bond }
        )
        navigate(AppDestination.TeamSimulatorRun)
    } else {
        navigate(AppDestination.TeamSimulator)
    }
}

@Composable
private fun TeamSimulatorScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Assistant) }, title = "模拟器") {
    val allRoles = rememberAssistantRoles(repositories.assistant)
    val fallbackDefaultIds = remember { assistantRoles().take(5).map { it.id } }
    val selected = remember { mutableStateOf(assistantRoles().take(5)) }
    val bondMap = remember { mutableStateOf(selected.value.associate { it.id to 5 }) }
    val elementFilter = remember { mutableStateOf("全部") }
    val visibleRoles = filterAssistantRolesByElement(allRoles, elementFilter.value)
    LaunchedEffect(allRoles) {
        if (allRoles.isNotEmpty() && selected.value.map { it.id } == fallbackDefaultIds) {
            selected.value = allRoles.take(5)
            bondMap.value = selected.value.associate { it.id to 5 }
        }
    }

    AssistantToolTabs("模拟器", navigate)
    AssistantSelectedRolePanel(
        title = "模拟器队伍",
        subtitle = "已选角色需 5 名，点击已选角色可切换羁绊",
        selected = selected.value,
        bondMap = bondMap.value,
        showSlots = true,
        compactFiveSlots = true,
        onRoleClick = { role -> bondMap.value = cycleBond(bondMap.value, role.id) },
        onRemove = { role ->
            selected.value = selected.value.filterNot { it.id == role.id }
            bondMap.value = bondMap.value - role.id
        }
    )
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        PrimaryButton("开始测试", Modifier.weight(1f)) {
            if (selected.value.size == 5) {
                pendingSimulatorLaunch = SimulatorLaunchState(selected.value, bondMap.value)
                navigate(AppDestination.TeamSimulatorRun)
            }
        }
        SecondaryButton("重置", Modifier.weight(1f)) {
            selected.value = allRoles.take(5)
            bondMap.value = selected.value.associate { it.id to 5 }
            elementFilter.value = "全部"
        }
    }
    AssistantElementFilterBar(elementFilter.value) { elementFilter.value = it }
    AssistantCharacterGrid(
        roles = visibleRoles,
        selected = selected.value,
        bondMap = bondMap.value,
        maxSelection = 5,
        selectText = "点击加入",
        compactFiveColumns = true
    ) { role ->
        if (selected.value.any { it.id == role.id }) {
            bondMap.value = cycleBond(bondMap.value, role.id)
        } else {
            selected.value = toggleAssistantRole(selected.value, role, 5)
            bondMap.value = bondMap.value + (role.id to 5)
        }
    }
}

@Composable
private fun TeamSimulatorRunScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) {
    val allRoles = rememberAssistantRoles(repositories.assistant)
    val fallbackRoles = if (allRoles.isNotEmpty()) allRoles.take(5) else assistantRoles().take(5)
    val launch = pendingSimulatorLaunch
    val selected = launch?.roles?.takeIf { it.size == 5 } ?: fallbackRoles
    val bondMap = launch?.bondMap ?: selected.associate { it.id to 5 }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        FushengTopBar("模拟器测试", onBack = { navigate(AppDestination.TeamSimulator) })
        LocalTenkaSimulatorFrame(
            url = buildAndroidLocalSimulatorUrl(selected, bondMap),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        )
    }
}

private fun buildAndroidLocalSimulatorUrl(
    selected: List<AssistantRole>,
    bondMap: Map<String, Int>
): String {
    val roles = selected.take(5)
    val ids = roles.joinToString(",") { it.id }
    val bonds = roles.joinToString(",") { (bondMap[it.id] ?: 5).coerceIn(1, 5).toString() }
    return "http://10.0.2.2:5177/local-tenka-simulator/?list=$ids&bond=$bonds&_ts=${System.currentTimeMillis()}"
}

@Composable
private fun LocalTenkaSimulatorFrame(url: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
    ) {
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { context ->
                WebView(context).apply {
                    setBackgroundColor(AndroidColor.WHITE)
                    webViewClient = WebViewClient()
                    clearCache(true)
                    settings.javaScriptEnabled = true
                    settings.domStorageEnabled = true
                    settings.cacheMode = WebSettings.LOAD_NO_CACHE
                    settings.loadWithOverviewMode = true
                    settings.useWideViewPort = true
                    settings.textZoom = 100
                    settings.builtInZoomControls = false
                    settings.displayZoomControls = false
                    isNestedScrollingEnabled = false
                    overScrollMode = WebView.OVER_SCROLL_NEVER
                    tag = url
                    loadUrl(url)
                }
            },
            update = { webView ->
                if (webView.tag != url) {
                    webView.tag = url
                    webView.clearCache(true)
                    webView.loadUrl(url)
                }
            }
        )
    }
}

@Composable
private fun AssistantLabScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Assistant) }, title = "Lab") {
    val allRoles = rememberAssistantRoles(repositories.assistant)
    val fallbackDefaultIds = remember { assistantRoles().take(5).map { it.id } }
    val selected = remember { mutableStateOf(assistantRoles().take(5)) }
    LaunchedEffect(allRoles) {
        if (allRoles.isNotEmpty() && selected.value.map { it.id } == fallbackDefaultIds) {
            selected.value = allRoles.take(5)
        }
    }
    AssistantToolTabs("Lab", navigate)
    AssistantSelectedRolePanel(
        title = "Lab 队伍",
        subtitle = "用于生成测试参数，后续可接入更多公式参数。",
        selected = selected.value,
        bondMap = selected.value.associate { it.id to 5 },
        showSlots = true,
        compactFiveSlots = true,
        onRoleClick = {},
        onRemove = { role -> selected.value = selected.value.filterNot { it.id == role.id } }
    )
    FushengCard {
        Text("参数摘要", color = FushengText, fontWeight = FontWeight.Bold)
        Text("角色数量：${selected.value.size}", color = FushengMuted)
        Text("默认回合：13 回合", color = FushengMuted)
        Text("Boss 血量：108.54 亿", color = FushengMuted)
    }
    PrimaryButton("生成参数", Modifier.fillMaxWidth()) { }
}

@Composable
private fun AssistantFavoritesScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Assistant) }, title = "收藏") {
    AssistantToolTabs("收藏", navigate)
    rememberAssistantTeams(repositories.assistant, 2).forEach { team ->
        AssistantTeamResultCard(team, onClick = { openSimulatorWithTeam(team, navigate) })
    }
}

@Composable
private fun AssistantSelectedRolePanel(
    title: String,
    subtitle: String,
    selected: List<AssistantRole>,
    bondMap: Map<String, Int>,
    showSlots: Boolean,
    compactFiveSlots: Boolean = false,
    onRoleClick: (AssistantRole) -> Unit,
    onRemove: (AssistantRole) -> Unit
) {
    FushengCard(tonal = true) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(title, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
            Text(subtitle, color = FushengMuted, style = MaterialTheme.typography.bodySmall)
        }
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
        ) {
            if (compactFiveSlots) {
                AssistantCompactSelectedRoleRow(
                    selected = selected,
                    bondMap = bondMap,
                    showSlots = showSlots,
                    availableWidth = maxWidth,
                    onRoleClick = onRoleClick,
                    onRemove = onRemove
                )
            } else {
                val columns = responsiveAssistantColumns(maxWidth)
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    val cards = selected.mapIndexed { index, role ->
                        Triple("${index + 1}号位", role, bondMap[role.id] ?: 1)
                    }
                    val emptyLabels = if (showSlots) {
                        (selected.size until 5).map { "${it + 1}号位" }
                    } else {
                        emptyList()
                    }
                    cards.chunked(columns).forEach { row ->
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            row.forEach { (label, role, bond) ->
                                AssistantSelectedRoleCard(
                                    label = label,
                                    role = role,
                                    bond = bond,
                                    modifier = Modifier.weight(1f),
                                    onRoleClick = { onRoleClick(role) },
                                    onRemove = { onRemove(role) }
                                )
                            }
                            repeat(columns - row.size) { Spacer(Modifier.weight(1f)) }
                        }
                    }
                    emptyLabels.chunked(columns).forEach { row ->
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            row.forEach { label ->
                                AssistantEmptyRoleSlot(label, Modifier.weight(1f))
                            }
                            repeat(columns - row.size) { Spacer(Modifier.weight(1f)) }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AssistantCompactSelectedRoleRow(
    selected: List<AssistantRole>,
    bondMap: Map<String, Int>,
    showSlots: Boolean,
    availableWidth: Dp,
    onRoleClick: (AssistantRole) -> Unit,
    onRemove: (AssistantRole) -> Unit
) {
    val gap = if (availableWidth < 340.dp) 6.dp else 8.dp
    val slotCount = if (showSlots) 5 else selected.size
    val rows = (0 until slotCount).chunked(5)
    Column(verticalArrangement = Arrangement.spacedBy(gap)) {
        rows.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(gap)
            ) {
                row.forEach { index ->
                    val role = selected.getOrNull(index)
                    if (role != null) {
                        AssistantCompactSelectedRoleCard(
                            label = "${index + 1}号",
                            role = role,
                            bond = bondMap[role.id] ?: 1,
                            modifier = Modifier.weight(1f),
                            onRoleClick = { onRoleClick(role) },
                            onRemove = { onRemove(role) }
                        )
                    } else if (showSlots) {
                        AssistantCompactEmptyRoleSlot(
                            label = "${index + 1}号",
                            modifier = Modifier.weight(1f)
                        )
                    } else {
                        Spacer(Modifier.weight(1f))
                    }
                }
                repeat(5 - row.size) { Spacer(Modifier.weight(1f)) }
            }
        }
    }
}

@Composable
private fun AssistantCompactSelectedRoleCard(
    label: String,
    role: AssistantRole,
    bond: Int,
    modifier: Modifier = Modifier,
    onRoleClick: () -> Unit,
    onRemove: () -> Unit
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White)
            .border(1.dp, FushengLine, RoundedCornerShape(14.dp))
            .padding(horizontal = 4.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(
            label,
            color = FushengBlue,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.labelSmall,
            maxLines = 1
        )
        AssistantRoleAvatar(role, bond, Modifier.clickable { onRoleClick() }, size = 42.dp)
        Text(
            role.name,
            color = FushengText,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.labelSmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            "羁绊 $bond",
            color = FushengMuted,
            style = MaterialTheme.typography.labelSmall,
            maxLines = 1
        )
        Text(
            "移除",
            color = FushengBlue,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier
                .clip(RoundedCornerShape(999.dp))
                .clickable { onRemove() }
                .padding(horizontal = 4.dp, vertical = 2.dp),
            maxLines = 1
        )
    }
}

@Composable
private fun AssistantCompactEmptyRoleSlot(label: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White)
            .border(1.dp, FushengLine, RoundedCornerShape(14.dp))
            .padding(horizontal = 4.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(label, color = FushengBlue, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelSmall, maxLines = 1)
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(13.dp))
                .background(FushengBlueSoft)
                .border(1.dp, FushengBlue.copy(alpha = 0.35f), RoundedCornerShape(13.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("+", color = FushengBlue, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(42.dp))
    }
}

@Composable
private fun AssistantSelectedRoleCard(
    label: String,
    role: AssistantRole,
    bond: Int,
    modifier: Modifier = Modifier,
    onRoleClick: () -> Unit,
    onRemove: () -> Unit
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White)
            .border(1.dp, FushengLine, RoundedCornerShape(14.dp))
            .padding(10.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Tag(label, selected = true)
            AssistantRoleAvatar(role, bond, Modifier.clickable { onRoleClick() })
            Text(role.name, color = FushengText, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text("羁绊 $bond", color = FushengMuted, style = MaterialTheme.typography.labelSmall)
            SecondaryButton("移除", Modifier.fillMaxWidth()) { onRemove() }
        }
    }
}

@Composable
private fun AssistantEmptyRoleSlot(label: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White)
            .border(1.dp, FushengLine, RoundedCornerShape(14.dp))
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Tag(label, selected = true)
        Box(
            modifier = Modifier
                .size(58.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(FushengBlueSoft)
                .border(1.dp, FushengBlue.copy(alpha = 0.35f), RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("+", color = FushengBlue, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
        }
        Spacer(Modifier.height(42.dp))
    }
}

@Composable
private fun AssistantCharacterGrid(
    roles: List<AssistantRole>,
    selected: List<AssistantRole>,
    bondMap: Map<String, Int>,
    maxSelection: Int?,
    selectText: String,
    compactFiveColumns: Boolean = false,
    onRoleClick: (AssistantRole) -> Unit
) {
    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val columns = if (compactFiveColumns) 5 else responsiveAssistantColumns(maxWidth)
        val gap = if (compactFiveColumns && maxWidth < 340.dp) 6.dp else 12.dp
        Column(verticalArrangement = Arrangement.spacedBy(if (compactFiveColumns) 8.dp else 12.dp)) {
            roles.chunked(columns).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(gap)) {
                    row.forEach { role ->
                        val isSelected = selected.any { it.id == role.id }
                        val disabled = maxSelection != null && !isSelected && selected.size >= maxSelection
                        if (compactFiveColumns) {
                            AssistantCompactRolePickerCard(
                                role = role,
                                selected = isSelected,
                                bond = bondMap[role.id],
                                selectText = if (isSelected) "已选择" else selectText,
                                disabled = disabled,
                                modifier = Modifier.weight(1f),
                                onClick = { onRoleClick(role) }
                            )
                        } else {
                            AssistantRolePickerCard(
                                role = role,
                                selected = isSelected,
                                bond = bondMap[role.id],
                                selectText = if (isSelected) "已选择" else selectText,
                                disabled = disabled,
                                modifier = Modifier.weight(1f),
                                onClick = { onRoleClick(role) }
                            )
                        }
                    }
                    repeat(columns - row.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        }
    }
}

@Composable
private fun AssistantRolePickerCard(
    role: AssistantRole,
    selected: Boolean,
    bond: Int?,
    selectText: String,
    disabled: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(if (selected) FushengBlueSoft else Color.White)
            .border(1.dp, if (selected) FushengBlue else FushengLine, RoundedCornerShape(14.dp))
            .clickable(enabled = !disabled || selected) { onClick() }
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        AssistantRoleAvatar(role, bond)
        Text(role.name, color = FushengText, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Text("${role.rarity} · ${role.element} · ${role.role}", color = FushengMuted, style = MaterialTheme.typography.labelSmall, textAlign = TextAlign.Center)
        Tag(if (disabled && !selected) "已满" else selectText, selected = selected)
    }
}

@Composable
private fun AssistantCompactRolePickerCard(
    role: AssistantRole,
    selected: Boolean,
    bond: Int?,
    selectText: String,
    disabled: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(if (selected) FushengBlueSoft else Color.White)
            .border(1.dp, if (selected) FushengBlue else FushengLine, RoundedCornerShape(14.dp))
            .clickable(enabled = !disabled || selected) { onClick() }
            .padding(horizontal = 4.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        AssistantRoleAvatar(role, bond, size = 42.dp)
        Text(
            role.name,
            color = FushengText,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.labelSmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun AssistantRoleAvatar(role: AssistantRole, bond: Int?, modifier: Modifier = Modifier, size: Dp = 58.dp) {
    val context = LocalContext.current
    val imageRes = remember(role.id) {
        context.resources.getIdentifier("char_${role.id}", "drawable", context.packageName)
    }
    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Box(
            modifier = Modifier
                .size(size - 4.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Brush.linearGradient(listOf(FushengPurpleSoft, FushengGreenSoft)))
                .border(1.dp, if (bond != null) FushengBlue else FushengLine, RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            if (imageRes != 0) {
                Image(
                    painter = painterResource(imageRes),
                    contentDescription = role.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                Text(role.name.take(1), color = FushengBlue, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
            }
        }
        if (bond != null) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size((size * 0.38f).coerceAtLeast(18.dp))
                    .clip(CircleShape)
                    .background(FushengBlue),
                contentAlignment = Alignment.Center
            ) {
                Text(bond.toString(), color = Color.White, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}

@Composable
private fun AssistantTeamResultCard(
    team: AssistantTeam,
    onClick: () -> Unit,
    actions: (@Composable () -> Unit)? = null
) {
    val hasDamage = team.damage.isNotBlank() && team.damage != "0" && team.damage != "待测试"
    val damageSummary = if (hasDamage && team.rounds.isNotBlank()) {
        "${team.rounds} 回合伤害 ${team.damage}"
    } else {
        "伤害待测试"
    }
    val damageTag = if (hasDamage) team.damage else "待测试"
    FushengCard(
        modifier = Modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable { onClick() }
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(FushengBlueSoft)
                    .border(1.dp, FushengBlue.copy(alpha = 0.42f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("#${team.rank}", color = FushengBlue, fontWeight = FontWeight.Bold)
            }
            Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                Text(team.name, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text(damageSummary, color = FushengMuted)
            }
            Tag(damageTag, selected = true)
        }
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
        ) {
            val avatarSize = if (maxWidth < 340.dp) 42.dp else 48.dp
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                team.members.forEach { member ->
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        AssistantRoleAvatar(member.role, member.bond, size = avatarSize)
                        Text(
                            member.role.name,
                            color = FushengText,
                            fontWeight = FontWeight.SemiBold,
                            style = MaterialTheme.typography.labelSmall,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
        if (actions != null) {
            Spacer(Modifier.height(12.dp))
            actions()
        }
    }
}

@Composable
private fun AssistantSimulationResult(
    selected: List<AssistantRole>,
    bondMap: Map<String, Int>,
    simulation: RemoteAssistantSimulation?
) {
    FushengCard {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatBlock("Boss HP", simulation?.bossHpText ?: "108.54亿", Modifier.weight(1f))
            StatBlock("累计伤害", simulation?.damage ?: if (selected.size == 5) "299.03亿" else "0", Modifier.weight(1f))
            StatBlock("当前回合", "第 ${simulation?.currentTurn ?: 1} 回合", Modifier.weight(1f))
        }
        Spacer(Modifier.height(10.dp))
        LinearProgressIndicator(progress = { if (selected.size == 5) 0.72f else 0f }, color = FushengBlue, modifier = Modifier.fillMaxWidth())
        Column(
            modifier = Modifier.padding(top = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            selected.chunked(2).forEachIndexed { rowIndex, row ->
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    row.forEachIndexed { columnIndex, role ->
                        val index = rowIndex * 2 + columnIndex
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(FushengBlueSoft)
                                .border(1.dp, FushengLine, RoundedCornerShape(14.dp))
                                .padding(10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(7.dp)
                        ) {
                            Tag("${index + 1}号位", selected = true)
                            AssistantRoleAvatar(role, bondMap[role.id] ?: 1)
                            Text(role.name, color = FushengText, fontWeight = FontWeight.Bold)
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Tag("普攻", selected = true)
                                Tag("大招")
                            }
                            Tag("防御")
                        }
                    }
                    if (row.size == 1) Spacer(Modifier.weight(1f))
                }
            }
        }
        val rows = simulation?.actionRows.orEmpty()
        if (rows.isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            Text("行动顺序", color = FushengText, fontWeight = FontWeight.Bold)
            rows.take(6).forEach { row ->
                Text(row, color = FushengMuted, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun AssistantManualSimulator(
    selected: List<AssistantRole>,
    bondMap: Map<String, Int>,
    state: ManualSimulatorState,
    canUndo: Boolean,
    onSelectActor: (Int) -> Unit,
    onAction: (String) -> Unit,
    onPreviousActor: () -> Unit,
    onNextActor: () -> Unit,
    onNextTurn: () -> Unit,
    onUndo: () -> Unit,
    onClear: () -> Unit
) {
    val bossHp = 10_854_389_981L
    val progress = ((bossHp - state.totalDamage).coerceAtLeast(0L).toFloat() / bossHp.toFloat()).coerceIn(0f, 1f)
    FushengCard {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatBlock("Boss HP", formatManualDamage((bossHp - state.totalDamage).coerceAtLeast(0L)), Modifier.weight(1f))
            StatBlock("累计伤害", formatManualDamage(state.totalDamage), Modifier.weight(1f))
            StatBlock("当前回合", "第 ${state.turn} 回合", Modifier.weight(1f))
        }
        Spacer(Modifier.height(10.dp))
        LinearProgressIndicator(progress = { 1f - progress }, color = FushengBlue, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(14.dp))
        Text("当前出手", color = FushengText, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            selected.forEachIndexed { index, role ->
                val active = index == state.actorIndex.coerceIn(0, selected.lastIndex)
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (active) FushengBlueSoft else Color.White)
                        .border(1.dp, if (active) FushengBlue else FushengLine, RoundedCornerShape(14.dp))
                        .clickable { onSelectActor(index) }
                        .padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    AssistantRoleAvatar(role, bondMap[role.id] ?: 1, size = 46.dp)
                    Text("${index + 1}号位", color = if (active) FushengBlue else FushengMuted, style = MaterialTheme.typography.labelSmall)
                    Text(role.name, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SecondaryButton("上个出手", Modifier.weight(1f)) { onPreviousActor() }
            SecondaryButton("下个出手", Modifier.weight(1f)) { onNextActor() }
            SecondaryButton("下一回合", Modifier.weight(1f)) { onNextTurn() }
        }
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            PrimaryButton("普攻", Modifier.weight(1f)) { onAction("普攻") }
            PrimaryButton("大招", Modifier.weight(1f)) { onAction("大招") }
            SecondaryButton("防御", Modifier.weight(1f)) { onAction("防御") }
        }
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SecondaryButton("追击", Modifier.weight(1f)) { onAction("追击") }
            SecondaryButton("持续", Modifier.weight(1f)) { onAction("持续") }
            SecondaryButton("反击", Modifier.weight(1f)) { onAction("反击") }
        }
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SecondaryButton("撤销上一步", Modifier.weight(1f)) { if (canUndo) onUndo() }
            SecondaryButton("清空记录", Modifier.weight(1f)) { onClear() }
        }
        Spacer(Modifier.height(14.dp))
        Text("行动顺序", color = FushengText, fontWeight = FontWeight.Bold)
        if (state.records.isEmpty()) {
            Text("暂无行动记录。请选择出手角色后点击动作。", color = FushengMuted, style = MaterialTheme.typography.bodySmall)
        } else {
            state.records.takeLast(12).forEachIndexed { index, record ->
                Text(
                    "${index + 1}. ${record.turn}t：${record.slot}号位 ${record.roleName} ${record.action}  ${formatManualActionDamage(record.damage)}",
                    color = FushengMuted,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

private fun manualActionDamage(role: AssistantRole, bond: Int, action: String): Long {
    val roleBase = when (role.role) {
        "攻击者" -> 180_000_000L
        "妨碍者" -> 120_000_000L
        "辅助者" -> 95_000_000L
        "治疗者" -> 80_000_000L
        "守护者" -> 70_000_000L
        else -> 100_000_000L
    }
    val elementBase = when (role.element) {
        "火属性" -> 112
        "水属性" -> 108
        "风属性" -> 105
        "光属性" -> 110
        "暗属性" -> 110
        else -> 100
    }
    val actionBase = when (action) {
        "普攻" -> 100
        "大招" -> 260
        "追击" -> 70
        "持续" -> 55
        "反击" -> 80
        else -> 0
    }
    val bondBase = 100 + bond.coerceIn(1, 5) * 12
    return roleBase * elementBase * bondBase * actionBase / 1_000_000L
}

private fun formatManualDamage(value: Long): String {
    if (value <= 0L) return "0"
    return if (value >= 100_000_000L) {
        val whole = value / 100_000_000L
        val decimal = ((value % 100_000_000L) / 1_000_000L).toString().padStart(2, '0')
        "$whole.${decimal}亿"
    } else {
        "${value / 10_000L}万"
    }
}

private fun formatManualActionDamage(value: Long): String =
    if (value > 0L) "+${formatManualDamage(value)}" else "+0"

private fun toggleAssistantRole(current: List<AssistantRole>, role: AssistantRole, maxSelection: Int): List<AssistantRole> =
    if (current.any { it.id == role.id }) {
        current.filterNot { it.id == role.id }
    } else if (current.size < maxSelection) {
        current + role
    } else {
        current
    }

private fun cycleBond(current: Map<String, Int>, roleId: String): Map<String, Int> {
    val next = ((current[roleId] ?: 1) % 5) + 1
    return current + (roleId to next)
}

private fun responsiveAssistantColumns(width: Dp): Int = when {
    width < 360.dp -> 2
    width < 560.dp -> 3
    width < 760.dp -> 4
    else -> 5
}

@Composable
private fun InviteCodesScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(title = "邀请码") {
    if (!repositories.isLoggedIn) {
        FushengCard(tonal = true) {
            Text("未登录用户", color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Text("邀请码为用户专属数据。登录后只能查看自己的邀请码，不同用户之间不会共享。", color = FushengMuted)
            Spacer(Modifier.height(12.dp))
            PrimaryButton("登录 / 注册", Modifier.fillMaxWidth()) { navigate(AppDestination.Login) }
        }
        return@Page
    }
    val profile = repositories.user.profile()
    val inviteCode = remember(profile.id, profile.nickname) { userInviteCode(profile) }
    FushengCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                inviteCode,
                modifier = Modifier.weight(1f),
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.headlineSmall
            )
            Tag("仅查看", tone = "purple")
        }
        Spacer(Modifier.height(8.dp))
        Text("${profile.nickname} 的专属邀请码", color = FushengMuted)
        Text("每个用户只能查看自己的邀请码，管理操作仅限后台管理员。", color = FushengMuted, style = MaterialTheme.typography.bodySmall)
    }
}

private fun userInviteCode(profile: UserProfile): String {
    val chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"
    val seedText = "${profile.id}-${profile.nickname}"
    var state = seedText.fold(17L) { acc, char -> (acc * 131 + char.code).and(0x7fffffffL) }
    return (0 until 6).map {
        state = (state * 1103515245 + 12345 + it).and(0x7fffffffL)
        chars[(state % chars.length).toInt()]
    }.joinToString("")
}

@Composable
private fun ActivityCalendarScreen(navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Home) }, title = "活动日历") {
    val events = listOf(
        Triple("今日进行", "夏日盛典签到", "每日登录领取体力与活动代币，推荐先完成日常资源。"),
        Triple("3 天后结束", "摸鱼塔冲层赛", "冲层排行结算前可继续优化队伍和关卡打法。"),
        Triple("本周开放", "全境征才补给", "招募筛选、角色标签和邀请码奖励同步开放。"),
        Triple("下周预告", "主线关卡掉落提升", "主线资源掉落提升，适合补角色练度。")
    )
    PageTitle("活动日历", "查看社区活动、攻略更新和兑换提醒")
    FushengCard(tonal = true) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatBlock("进行中", "3", Modifier.weight(1f))
            StatBlock("即将结束", "1", Modifier.weight(1f))
            StatBlock("待开启", "1", Modifier.weight(1f))
        }
    }
    events.forEachIndexed { index, event ->
        FushengCard {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(if (index == 0) FushengGreenSoft else FushengBlueSoft),
                    contentAlignment = Alignment.Center
                ) {
                    Text("${index + 1}", color = if (index == 0) FushengGreen else FushengBlue, fontWeight = FontWeight.Bold)
                }
                Column(Modifier.weight(1f).padding(start = 12.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(event.second, color = FushengText, fontWeight = FontWeight.Bold)
                        Tag(event.first, tone = if (index == 0) "green" else "purple")
                    }
                    Text(event.third, color = FushengMuted, maxLines = 2, overflow = TextOverflow.Ellipsis)
                }
            }
        }
    }
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        SecondaryButton("查看攻略", Modifier.weight(1f)) { navigate(AppDestination.Guides) }
        PrimaryButton("进入助手", Modifier.weight(1f)) { navigate(AppDestination.Assistant) }
    }
}

@Composable
private fun GiftCodesScreen(navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Home) }, title = "虚宝码") {
    val giftInput = remember { mutableStateOf("") }
    val submitted = remember { mutableStateOf("") }
    val giftCodes = listOf(
        Triple("FS2026", "可用", "社区预约奖励，包含体力与金币。"),
        Triple("SUMMER", "已领取", "夏日活动补给码。"),
        Triple("GUIDE1", "可用", "攻略站联动奖励。")
    )
    val normalized = giftInput.value.trim().uppercase()
    val matched = giftCodes.firstOrNull { it.first == submitted.value }
    PageTitle("虚宝码", "输入兑换码，查看格式和领取状态")
    FushengCard(tonal = true) {
        Text("虚宝码兑换", color = FushengText, fontWeight = FontWeight.Bold)
        Text("当前为本地展示流程，后续可连接后端兑换接口。", color = FushengMuted)
        OutlinedTextField(
            value = giftInput.value,
            onValueChange = { value ->
                giftInput.value = value.uppercase().filter { char -> char in 'A'..'Z' || char.isDigit() }.take(12)
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("输入虚宝码") },
            singleLine = true
        )
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            PrimaryButton("查询状态", Modifier.weight(1f)) { submitted.value = normalized }
            SecondaryButton("清空", Modifier.weight(1f)) {
                giftInput.value = ""
                submitted.value = ""
            }
        }
        Text(
            when {
                submitted.value.isBlank() -> "等待输入"
                submitted.value.length < 5 -> "格式不正确：至少 5 位英文或数字"
                matched == null -> "未收录：可检查是否输入正确"
                matched.second == "已领取" -> "已收录，状态：已领取"
                else -> "已收录，状态：可用"
            },
            color = when {
                matched?.second == "可用" -> FushengGreen
                submitted.value.isBlank() -> FushengMuted
                else -> Color(0xFFBA1A1A)
            },
            fontWeight = FontWeight.SemiBold
        )
    }
    SectionHeader("已收录虚宝码")
    giftCodes.forEach { code ->
        FushengCard {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    code.first,
                    modifier = Modifier.weight(1f),
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )
                Tag(code.second, tone = if (code.second == "可用") "green" else "purple")
            }
            Text(code.third, color = FushengMuted)
        }
    }
}

@Composable
private fun ImageManagerScreen(navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Assistant) }, title = "图片管理") {
    PageTitle("图片管理", "管理攻略素材、帖子截图和分享长图")
    listOf("攻略素材", "招募截图", "阵容分享卡", "待上传图片").forEach {
        FushengCard { Text(it, fontWeight = FontWeight.Bold); Text("支持预览、删除和选择", color = FushengMuted) }
    }
}

@Composable
private fun AuditStatusScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Assistant) }, title = "审核状态") {
    PageTitle("审核状态", "查看招募、举报和内容审核进度")
    repositories.assistant.recruitRecords().forEach { ListRow(it.title, it.note, it.status) }
    SecondaryButton("前往消息中心", Modifier.fillMaxWidth()) { navigate(AppDestination.Messages) }
}

@Composable
private fun ProfileScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit, onLogout: () -> Unit) =
    ModernProfileScreen(repositories, navigate, onLogout)

@Composable
private fun rememberUserMessages(repository: UserRepository): List<MessageItem> {
    val state = produceState(initialValue = emptyList<MessageItem>(), repository) {
        value = withContext(Dispatchers.IO) { repository.messages() }
    }
    return state.value
}

@Composable
private fun rememberUserFavorites(repository: UserRepository): List<FavoriteItem> {
    val state = produceState(initialValue = emptyList<FavoriteItem>(), repository) {
        value = withContext(Dispatchers.IO) { repository.favorites() }
    }
    return state.value
}

@Composable
private fun rememberUserBrowsingHistory(repository: UserRepository, refreshKey: Int = 0): List<FavoriteItem> {
    val state = produceState(initialValue = emptyList<FavoriteItem>(), repository, refreshKey) {
        value = withContext(Dispatchers.IO) { repository.browsingHistory() }
    }
    return state.value
}

@Composable
private fun rememberUserPosts(repository: UserRepository): List<Post> {
    val state = produceState(initialValue = emptyList<Post>(), repository) {
        value = withContext(Dispatchers.IO) { repository.posts() }
    }
    return state.value
}

@Composable
private fun rememberUserSavedTeams(repository: UserRepository, refreshKey: Int = 0): List<AssistantTeam> {
    val state = produceState(initialValue = emptyList<AssistantTeam>(), repository, refreshKey) {
        value = withContext(Dispatchers.IO) { repository.savedTeams().map { it.toUiTeam() } }
    }
    return state.value
}

@Composable
private fun rememberUserFeedback(repository: UserRepository): List<FavoriteItem> {
    val state = produceState(initialValue = emptyList<FavoriteItem>(), repository) {
        value = withContext(Dispatchers.IO) { repository.feedback() }
    }
    return state.value
}

@Composable
private fun ModernProfileScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit, onLogout: () -> Unit) = Page {
    val profile = repositories.user.profile()
    val userPosts = rememberUserPosts(repositories.user)
    val favorites = rememberUserFavorites(repositories.user)
    val history = rememberUserBrowsingHistory(repositories.user)
    val savedTeams = rememberUserSavedTeams(repositories.user)
    val messages = rememberUserMessages(repositories.user)
    ModernProfileTopBar(navigate)
    if (!repositories.isLoggedIn) {
        GuestProfileCard(navigate)
        ModernProfileMenuCard(
            listOf(
                ModernProfileMenuItem("◇", "浏览内容", "可查看社区、攻略和助手公开内容", AppDestination.Home),
                ModernProfileMenuItem("邀", "邀请码", "登录后查看自己的专属邀请码", AppDestination.InviteCodes),
                ModernProfileMenuItem("?", "问题反馈", "提交建议与异常反馈", AppDestination.Feedback)
            ),
            navigate
        )
        Spacer(Modifier.height(18.dp))
        return@Page
    }
    val userPostsCount = userPosts.size
    val favoriteCount = favorites.size
    val historyCount = history.size
    val teamCount = savedTeams.size
    val unreadMessages = messages.count { it.unread }
    ModernProfileHeader(profile)
    ModernProfileLevelProgress(profile)
    ModernProfileMenuCard(
        listOf(
            ModernProfileMenuItem("▣", "我的帖子", "已发布 $userPostsCount 条帖子", AppDestination.MyPosts),
            ModernProfileMenuItem("◇", "我的收藏", "已收藏 $favoriteCount 条内容", AppDestination.MyFavorites),
            ModernProfileMenuItem("↺", "浏览历史", "最近浏览 $historyCount 条内容", AppDestination.BrowsingHistory),
            ModernProfileMenuItem("♟", "我的队伍", "已保存 $teamCount 个阵容/招募记录", AppDestination.MyTeams),
            ModernProfileMenuItem("铃", "消息通知", "$unreadMessages 条未读通知", AppDestination.Messages, unread = unreadMessages > 0),
            ModernProfileMenuItem("盾", "设置与隐私", "通知、推荐和可见范围", AppDestination.Settings),
            ModernProfileMenuItem("?", "问题反馈", "提交建议与异常反馈", AppDestination.Feedback)
        ),
        navigate
    )
    SecondaryButton("退出登录", Modifier.fillMaxWidth()) { onLogout() }
    Spacer(Modifier.height(18.dp))
}

@Composable
private fun GuestProfileCard(navigate: (AppDestination) -> Unit) {
    FushengCard(tonal = true) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(58.dp)
                    .clip(CircleShape)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Text("访", color = FushengBlue, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
            }
            Column(Modifier.weight(1f).padding(start = 14.dp)) {
                Text("未登录用户", color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text("当前为访客模式，只能浏览公开内容。登录后可查看个人邀请码、发帖、收藏和同步数据。", color = FushengMuted, maxLines = 3, overflow = TextOverflow.Ellipsis)
            }
        }
        Spacer(Modifier.height(14.dp))
        PrimaryButton("登录 / 注册", Modifier.fillMaxWidth()) { navigate(AppDestination.Login) }
    }
}

@Composable
private fun ModernProfileTopBar(navigate: (AppDestination) -> Unit) {
    val backHandler = LocalPageBackHandler.current
    Box(modifier = Modifier.fillMaxWidth()) {
        CircularBackButton(
            modifier = Modifier.align(Alignment.CenterStart)
        ) { (backHandler ?: { navigate(AppDestination.Home) })() }
        Text(
            "用户信息",
            color = FushengText,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.align(Alignment.Center)
        )
        Text(
            "⋮",
            color = FushengBlue,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.align(Alignment.CenterEnd)
        )
    }
}

private data class ModernProfileMenuItem(
    val icon: String,
    val title: String,
    val subtitle: String,
    val destination: AppDestination,
    val unread: Boolean = false
)

@Composable
private fun ModernProfileHeader(profile: UserProfile) {
    val shape = RoundedCornerShape(24.dp)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(210.dp)
            .clip(shape)
            .background(Color.White)
            .border(1.dp, FushengLine, shape)
    ) {
        Image(
            painter = painterResource(R.drawable.fusheng_community_hero_v2),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color.White.copy(alpha = 0.9f),
                            Color.White.copy(alpha = 0.74f),
                            Color.White.copy(alpha = 0.38f)
                        )
                    )
                )
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(contentAlignment = Alignment.BottomEnd) {
                    Box(
                        modifier = Modifier
                            .size(58.dp)
                            .clip(CircleShape)
                            .background(Brush.linearGradient(listOf(FushengBlue.copy(alpha = 0.88f), FushengPurple.copy(alpha = 0.72f))))
                            .border(3.dp, Color.White, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(profile.nickname.take(1), color = Color.White, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                    }
                    Box(
                        modifier = Modifier
                            .size(22.dp)
                            .clip(CircleShape)
                            .background(FushengBlue)
                            .border(2.dp, Color.White, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("✓", color = Color.White, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelSmall)
                    }
                }
                Spacer(Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(profile.nickname, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                    Text(
                        "Lv.${profile.level}",
                        color = FushengBlue,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(Color.White.copy(alpha = 0.82f))
                            .border(1.dp, FushengBlue, RoundedCornerShape(999.dp))
                            .padding(horizontal = 14.dp, vertical = 4.dp)
                    )
                    Text(
                        "探索浮生游戏世界，分享真实攻略心得。专注策略与角色养成解析。",
                        color = FushengText,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color.White.copy(alpha = 0.7f))
                    .heightIn(min = 58.dp)
                    .padding(horizontal = 6.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ModernProfileStat("获赞数", formatProfileCount(profile.likedCount), Modifier.weight(1f))
                ModernProfileDivider()
                ModernProfileStat("关注", formatProfileCount(profile.followingCount), Modifier.weight(1f))
                ModernProfileDivider()
                ModernProfileStat("粉丝", formatProfileCount(profile.followersCount), Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun ModernProfileStat(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.heightIn(min = 42.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(value, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
        Text(
            label,
            color = FushengText,
            style = MaterialTheme.typography.bodySmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

private fun formatProfileCount(value: Int): String = "%,d".format(value.coerceAtLeast(0))

@Composable
private fun ModernProfileDivider() {
    Box(modifier = Modifier.width(1.dp).height(28.dp).background(FushengLine))
}

@Composable
private fun ModernProfileLevelProgress(profile: UserProfile) {
    val currentExperience = profile.experience.coerceAtLeast(0)
    val nextLevelExperience = profile.nextLevelExperience.coerceAtLeast(1)
    val progress = (currentExperience.toFloat() / nextLevelExperience.toFloat()).coerceIn(0f, 1f)
    val remainingExperience = (nextLevelExperience - currentExperience).coerceAtLeast(0)
    FushengCard(tonal = true) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("等级进度", color = FushengBlue, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            Text("$currentExperience / $nextLevelExperience EXP", color = FushengText, style = MaterialTheme.typography.labelMedium)
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
                .height(9.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(Color.White)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress)
                    .height(9.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(FushengBlue)
            )
        }
        Text(
            "距离 Lv.${profile.level + 1} 还需 $remainingExperience 点经验",
            color = FushengText,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Composable
private fun ModernProfileMenuCard(items: List<ModernProfileMenuItem>, navigate: (AppDestination) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White)
            .border(1.dp, FushengLine, RoundedCornerShape(14.dp))
    ) {
        items.forEachIndexed { index, item ->
            ModernProfileMenuRow(item, navigate)
            if (index != items.lastIndex) {
                HorizontalDivider(color = FushengLine)
            }
        }
    }
}

@Composable
private fun ModernProfileMenuRow(item: ModernProfileMenuItem, navigate: (AppDestination) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { navigate(item.destination) }
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(item.icon, color = FushengBlue, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
        Column(Modifier.weight(1f).padding(start = 16.dp)) {
            Text(item.title, color = FushengText, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.titleSmall)
            Text(item.subtitle, color = FushengMuted, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodySmall)
        }
        if (item.unread) {
            Box(
                modifier = Modifier
                    .padding(end = 12.dp)
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFD32F2F))
            )
        }
        Text("›", color = FushengMuted, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
    }
}

@Composable
private fun LegacyProfileScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page {
    val profile = repositories.user.profile()
    ProfileHeader(profile.nickname, profile.level, profile.bio)
    ProfileStats()
    ProfileSection("内容管理")
    ProfileMenuCard(
        listOf(
            Triple("消息中心", "评论、系统和审核通知", AppDestination.Messages),
            Triple("收藏历史", "攻略、帖子和角色记录", AppDestination.Favorites),
            Triple("我的动态", "查看发布与互动记录", AppDestination.Community),
            Triple("审核协作", "招募与举报处理进度", AppDestination.AuditStatus)
        ),
        navigate
    )
    ProfileSection("账号与设置")
    ProfileMenuCard(
        listOf(
            Triple("设置隐私", "通知、推荐和可见范围", AppDestination.Settings),
            Triple("页面结构", "查看页面与跳转链路", AppDestination.Structure),
            Triple("组件规范", "颜色、卡片和状态组件", AppDestination.Components),
            Triple("交付索引", "最终页面与开发索引", AppDestination.HandoffIndex)
        ),
        navigate
    )
}

@Composable
private fun ProfileHeader(nickname: String, level: Int, bio: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(FushengPurpleSoft, FushengBlueSoft, FushengGreenSoft)
                )
            )
            .border(1.dp, FushengLine, RoundedCornerShape(24.dp))
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(82.dp)
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                FushengPurple.copy(alpha = 0.18f),
                                FushengBlue.copy(alpha = 0.18f),
                                FushengGreen.copy(alpha = 0.14f)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(78.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                            .border(3.dp, Color.White, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(66.dp)
                                .clip(CircleShape)
                                .background(FushengPurpleSoft),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(nickname.take(1), color = FushengPurple, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.headlineMedium)
                        }
                    }
                    Column(Modifier.weight(1f).padding(start = 14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(nickname, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                            Tag("Lv.$level", selected = true)
                        }
                        Text(bio, color = FushengMuted, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("攻略收藏家", "社区活跃", "招募协作").forEach {
                        Tag(it, tone = "purple")
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileStats() {
    FushengCard {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ProfileStat("收藏", "36", Modifier.weight(1f))
            ProfileStat("动态", "18", Modifier.weight(1f))
            ProfileStat("关注", "24", Modifier.weight(1f))
            ProfileStat("消息", "6", Modifier.weight(1f))
        }
    }
}

@Composable
private fun ProfileStat(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(FushengBlueSoft)
            .padding(vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(value, color = FushengText, fontWeight = FontWeight.Bold)
        Text(label, color = FushengMuted, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun ProfileSection(title: String) {
    Text(title, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
}

@Composable
private fun ProfileMenuCard(items: List<Triple<String, String, AppDestination>>, navigate: (AppDestination) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .border(1.dp, FushengLine, RoundedCornerShape(18.dp))
    ) {
        items.forEachIndexed { index, item ->
            ProfileMenuRow(item.first, item.second, item.third, navigate)
            if (index != items.lastIndex) {
                HorizontalDivider(color = FushengLine)
            }
        }
    }
}

@Composable
private fun ProfileMenuRow(title: String, subtitle: String, destination: AppDestination, navigate: (AppDestination) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { navigate(destination) }
            .padding(horizontal = 14.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(if (title.contains("消息") || title.contains("收藏")) FushengBlueSoft else FushengPurpleSoft),
            contentAlignment = Alignment.Center
        ) {
            Text(title.take(1), color = if (title.contains("消息") || title.contains("收藏")) FushengBlue else FushengPurple, fontWeight = FontWeight.Bold)
        }
        Column(Modifier.weight(1f).padding(start = 12.dp)) {
            Text(title, color = FushengText, fontWeight = FontWeight.Bold)
            Text(subtitle, color = FushengMuted, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        Text("进入", color = FushengBlue, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun MyPostsScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Profile) }, title = "我的帖子") {
    val posts = rememberUserPosts(repositories.user)
    PageTitle("我的帖子", "查看发布与互动记录")
    ProfileMetricPanel(
        items = listOf(
            "已发布" to posts.size.toString(),
            "获赞" to posts.sumOf { it.likes }.toString(),
            "评论" to posts.sumOf { it.comments }.toString()
        )
    )
    if (posts.isEmpty()) {
        ProfileEmptyState("▣", "暂无发布记录", "发布过的帖子会显示在这里，并同步展示互动数据。") {
            PrimaryButton("去发布帖子", Modifier.fillMaxWidth()) { navigate(AppDestination.PublishPost) }
        }
    } else {
        posts.forEach { post ->
            FushengCard(modifier = Modifier.clickable { navigate(AppDestination.PostDetail) }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Tag(post.topic, selected = true)
                    Spacer(Modifier.weight(1f))
                    Text("${post.likes} 赞 · ${post.comments} 评论", color = FushengMuted, style = MaterialTheme.typography.labelSmall)
                }
                Text(post.title, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 10.dp))
                Text(post.content, color = FushengMuted, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
private fun MyFavoritesScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Profile) }, title = "我的收藏") {
    val favorites = rememberUserFavorites(repositories.user)
    val selectedType = remember { mutableStateOf("全部") }
    val visibleFavorites = favorites.filter { item ->
        selectedType.value == "全部" || item.type.contains(selectedType.value)
    }
    PageTitle("我的收藏", "攻略、帖子、角色和阵容记录")
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.horizontalScroll(rememberScrollState())) {
        listOf("全部", "攻略", "帖子", "角色", "阵容").forEach { text ->
            Tag(text, selected = selectedType.value == text, onClick = { selectedType.value = text })
        }
    }
    if (visibleFavorites.isEmpty()) {
        val emptyTitle = if (selectedType.value == "全部") "暂无收藏内容" else "暂无${selectedType.value}收藏"
        ProfileEmptyState("◇", emptyTitle, "收藏的攻略、帖子、角色和阵容记录会显示在这里。")
    } else {
        visibleFavorites.forEach { item -> ProfileRecordCard(item) }
    }
}

@Composable
private fun BrowsingHistoryScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Profile) }, title = "浏览历史") {
    val refreshKey = remember { mutableStateOf(0) }
    val history = rememberUserBrowsingHistory(repositories.user, refreshKey.value)
    PageTitle("浏览历史", "最近查看的攻略与帖子")
    ProfileMetricPanel(
        items = listOf(
            "浏览记录" to history.size.toString(),
            "攻略" to history.count { it.type.contains("攻略") }.toString(),
            "帖子" to history.count { it.type.contains("帖子") }.toString()
        )
    )
    if (history.isEmpty()) {
        ProfileEmptyState(
            icon = "↻",
            title = "暂无浏览历史",
            subtitle = if (refreshKey.value == 0) {
                "你看过的攻略、帖子和角色页面会按时间记录在这里。"
            } else {
                "已刷新，暂无新的浏览记录。"
            },
            onIconClick = { refreshKey.value += 1 }
        )
    } else {
        history.forEach { item -> ProfileRecordCard(item) }
    }
}

@Composable
private fun MyTeamsScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Profile) }, title = "我的队伍") {
    val refreshKey = remember { mutableStateOf(0) }
    val status = remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    val teams = rememberUserSavedTeams(repositories.user, refreshKey.value)
    PageTitle("我的队伍", "查看已保存队伍，或进入添加页面创建新队伍")
    PrimaryButton("添加队伍", Modifier.fillMaxWidth()) { navigate(AppDestination.MyTeamsAdd) }
    if (status.value.isNotBlank()) {
        FushengCard(tonal = true) {
            Text(status.value, color = FushengBlue, fontWeight = FontWeight.SemiBold)
        }
    }
    if (teams.isEmpty()) {
        ProfileEmptyState("♟", "暂无保存队伍", "保存后的队伍会显示伤害、成员和羁绊。")
    } else {
        teams.forEach { team ->
            AssistantTeamResultCard(
                team = team,
                onClick = { navigate(AppDestination.TeamSimulator) },
                actions = {
                    SecondaryButton("删除队伍", Modifier.fillMaxWidth()) {
                        status.value = "正在删除 ${team.name}..."
                        scope.launch {
                            val deleted = withContext(Dispatchers.IO) {
                                repositories.user.deleteTeam(team.id)
                            }
                            if (deleted) {
                                status.value = "已删除 ${team.name}"
                                refreshKey.value += 1
                            } else {
                                status.value = "删除失败，请确认已登录并保持后端服务可用。"
                            }
                        }
                    }
                }
            )
        }
    }
}

@Composable
private fun MyTeamsAddScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.MyTeams) }, title = "添加队伍") {
    val selected = remember { mutableStateOf<List<AssistantRole>>(emptyList()) }
    val bondMap = remember { mutableStateOf<Map<String, Int>>(emptyMap()) }
    val status = remember { mutableStateOf("") }
    val saving = remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val allRoles = rememberAssistantRoles(repositories.assistant)

    PageTitle("添加队伍", "选择 5 名角色，后台按角色和羁绊计算队伍伤害")
    FushengCard(tonal = true) {
        Text("队伍角色", color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
        Text("点击下方角色加入队伍，点击已选角色头像可切换羁绊。保存后会调用本站本地伤害公式计算结果。", color = FushengMuted)
        if (status.value.isNotBlank()) {
            Text(status.value, color = FushengBlue, modifier = Modifier.padding(top = 8.dp))
        }
    }
    AssistantSelectedRolePanel(
        title = "队伍角色",
        subtitle = "需要 5 名角色，点击角色切换羁绊",
        selected = selected.value,
        bondMap = bondMap.value,
        showSlots = true,
        onRoleClick = { role -> bondMap.value = cycleBond(bondMap.value, role.id) },
        onRemove = { role ->
            selected.value = selected.value.filterNot { it.id == role.id }
            bondMap.value = bondMap.value - role.id
        }
    )
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        PrimaryButton(if (saving.value) "计算中" else "保存队伍", Modifier.weight(1f)) {
            if (selected.value.size != 5) {
                status.value = "请先选择 5 名角色。"
                return@PrimaryButton
            }
            saving.value = true
            status.value = "正在后台计算队伍伤害..."
            scope.launch {
                val saved = withContext(Dispatchers.IO) {
                    repositories.user.saveTeam(
                        roleIds = selected.value.map { it.id },
                        bonds = selected.value.associate { it.id to (bondMap.value[it.id] ?: 5) }
                    )
                }
                saving.value = false
                if (saved == null) {
                    status.value = "保存失败，请确认已登录并保持后端服务可用。"
                } else {
                    navigate(AppDestination.MyTeams)
                }
            }
        }
        SecondaryButton("清空", Modifier.weight(1f)) {
            selected.value = emptyList()
            bondMap.value = emptyMap()
            status.value = ""
        }
    }
    AssistantCharacterGrid(
        roles = allRoles,
        selected = selected.value,
        bondMap = bondMap.value,
        maxSelection = 5,
        selectText = "点击加入"
    ) { role ->
        if (selected.value.any { it.id == role.id }) {
            bondMap.value = cycleBond(bondMap.value, role.id)
        } else {
            selected.value = toggleAssistantRole(selected.value, role, 5)
            bondMap.value = bondMap.value + (role.id to 5)
        }
    }
}

@Composable
private fun MessagesScreen(repositories: AppRepositories, readMessages: Set<String>, onRead: (String) -> Unit, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Profile) }, title = "消息通知") {
    val messages = rememberUserMessages(repositories.user)
    val selectedType = remember { mutableStateOf("全部") }
    val visibleMessages = messages.filter { selectedType.value == "全部" || it.type == selectedType.value }
    PageTitle("消息通知", "评论、点赞、关注、系统和审核通知")
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.horizontalScroll(rememberScrollState())) {
        listOf("全部", "评论", "点赞", "关注", "系统", "审核").forEach { text ->
            Tag(text, selected = selectedType.value == text, onClick = { selectedType.value = text })
        }
    }
    if (visibleMessages.isEmpty()) {
        ProfileEmptyState("铃", "暂无消息通知", "评论、系统和审核通知会显示在这里。")
    } else {
        visibleMessages.forEach { message ->
            ListRow(message.title, message.content, "${message.type} · ${message.time}", message.unread && !readMessages.contains(message.id)) {
                onRead(message.id)
            }
        }
    }
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        SecondaryButton("全部已读", Modifier.weight(1f)) { visibleMessages.forEach { onRead(it.id) } }
        PrimaryButton("消息设置", Modifier.weight(1f)) { navigate(AppDestination.Settings) }
    }
}

@Composable
private fun FavoritesScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) =
    MyFavoritesScreen(repositories, navigate)

@Composable
private fun SettingsScreen(navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Profile) }, title = "设置与隐私") {
    PageTitle("设置与隐私", "管理偏好、通知和隐私设置")
    FushengCard(tonal = true) {
        Text("账号安全", color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
        Text("登录信息由后端进行加密校验，账号数据存储在 MySQL。", color = FushengMuted)
    }
    listOf("消息通知", "关注内容推荐", "公开收藏列表", "浏览历史记录").forEach { ToggleRow(it, true) }
    FushengCard {
        Text("隐私说明", fontWeight = FontWeight.Bold)
        Text("个人帖子、收藏、历史和队伍记录均按当前登录用户隔离显示。", color = FushengMuted)
    }
}

@Composable
private fun FeedbackScreen(repositories: AppRepositories, navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Profile) }, title = "问题反馈") {
    val feedbackItems = rememberUserFeedback(repositories.user)
    val scope = rememberCoroutineScope()
    val type = remember { mutableStateOf("建议") }
    val title = remember { mutableStateOf("") }
    val content = remember { mutableStateOf("") }
    val status = remember { mutableStateOf("") }
    PageTitle("问题反馈", "提交建议与异常反馈")
    FushengCard(tonal = true) {
        Text("反馈类型", color = FushengText, fontWeight = FontWeight.Bold)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 10.dp)) {
            listOf("建议", "异常", "内容", "账号").forEach { item ->
                Tag(item, selected = type.value == item, onClick = { type.value = item })
            }
        }
    }
    FushengCard {
        OutlinedTextField(
            value = title.value,
            onValueChange = { title.value = it.take(40) },
            label = { Text("反馈标题") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = content.value,
            onValueChange = { content.value = it.take(300) },
            label = { Text("反馈内容") },
            modifier = Modifier.fillMaxWidth().height(120.dp)
        )
        if (status.value.isNotBlank()) {
            Text(status.value, color = FushengMuted, modifier = Modifier.padding(top = 8.dp))
        }
        Spacer(Modifier.height(12.dp))
        PrimaryButton("提交反馈", Modifier.fillMaxWidth()) {
            scope.launch {
                val success = withContext(Dispatchers.IO) {
                    repositories.user.submitFeedback(type.value, title.value, content.value)
                }
                status.value = if (success) "反馈已提交，后台会在审核后处理。" else "提交失败，请确认已登录并填写完整内容。"
            }
        }
    }
    SectionHeader("反馈记录")
    if (feedbackItems.isEmpty()) {
        ProfileEmptyState("?", "暂无反馈记录", "提交后的反馈状态会显示在这里。")
    } else {
        feedbackItems.forEach { item -> ProfileRecordCard(item) }
    }
}

@Composable
private fun ProfileMetricPanel(items: List<Pair<String, String>>) {
    FushengCard(tonal = true) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            items.forEach { (label, value) ->
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color.White.copy(alpha = 0.72f))
                        .padding(vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(value, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                    Text(label, color = FushengMuted, style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}

@Composable
private fun ProfileRecordCard(item: FavoriteItem) {
    FushengCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(FushengBlueSoft),
                contentAlignment = Alignment.Center
            ) {
                Text(item.type.take(1), color = FushengBlue, fontWeight = FontWeight.Bold)
            }
            Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                Text(item.title, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text(item.summary, color = FushengMuted, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
            Text("›", color = FushengMuted, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
        }
    }
}

@Composable
private fun ProfileEmptyState(
    icon: String,
    title: String,
    subtitle: String,
    onIconClick: (() -> Unit)? = null,
    action: @Composable ColumnScope.() -> Unit = {}
) {
    FushengCard {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .size(58.dp)
                    .clip(CircleShape)
                    .background(FushengBlueSoft)
                    .clickable(enabled = onIconClick != null) { onIconClick?.invoke() },
                contentAlignment = Alignment.Center
            ) {
                Text(icon, color = FushengBlue, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
            }
            Text(title, color = FushengText, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 12.dp))
            Text(subtitle, color = FushengMuted, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 6.dp))
            Column(modifier = Modifier.padding(top = 12.dp), content = action)
        }
    }
}

@Composable
private fun ComponentsSpecScreen(navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Profile) }, title = "组件规范") {
    PageTitle("组件规范", "颜色、按钮、卡片、标签与列表")
    FushengCard { Text("标准卡片", fontWeight = FontWeight.Bold); Text("白底、浅描边、12dp 圆角。", color = FushengMuted) }
    FushengCard(tonal = true) { Text("浅色强调卡片", fontWeight = FontWeight.Bold); Text("用于推荐、助手和状态提示。", color = FushengMuted) }
    ChipRows(listOf("浅蓝标签", "浅绿状态", "浅紫分类"), setOf("浅蓝标签"))
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        SecondaryButton("次要按钮", Modifier.weight(1f)) {}
        PrimaryButton("主要按钮", Modifier.weight(1f)) {}
    }
}

@Composable
private fun StatesScreen(navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Profile) }, title = "状态与异常") {
    PageTitle("状态与异常", "空状态、加载中、网络异常和审核中")
    listOf("暂无收藏", "内容加载中", "网络异常", "审核中", "内容已删除").forEach {
        FushengCard {
            Text(it, fontWeight = FontWeight.Bold)
            Text("使用统一浅色组件展示状态说明和下一步操作。", color = FushengMuted)
        }
    }
}

@Composable
private fun StructureScreen(navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Profile) }, title = "页面结构说明") {
    PageTitle("页面结构", "五个主导航和关键跳转链路")
    mapOf(
        "首页" to "推荐动态、热门攻略、浮生助手入口、消息入口",
        "社区" to "社区列表、帖子详情、发布帖子、举报与内容审核、社区等级成长",
        "攻略" to "攻略列表、攻略详情、角色图鉴、角色详情、角色对比、分享长图",
        "助手" to "全域招募、组合模拟、邀请码查看、图片管理、审核状态",
        "我的" to "个人主页、收藏与浏览历史、消息中心、设置与隐私、登录注册"
    ).forEach { (title, body) -> FushengCard { Text(title, fontWeight = FontWeight.Bold); Text(body, color = FushengMuted) } }
    SectionHeader("关键跳转链路")
    listOf("访客入口 -> 登录注册 -> 新手引导 -> 首页", "社区 -> 帖子详情 -> 评论/举报/收藏", "攻略详情 -> 分享长图/相关角色", "助手 -> 全域招募 -> 审核状态 -> 消息中心").forEach {
        ListRow("链路", it)
    }
}

@Composable
private fun HandoffIndexScreen(navigate: (AppDestination) -> Unit) = Page(onBack = { navigate(AppDestination.Profile) }, title = "最终交付索引") {
    PageTitle("最终交付索引", "建议开发优先使用的最终页面，旧版仅作备份参考")
    HandoffGroup("核心导航", "用于主流程开发", "首页-品牌一致性版、社区-统一规范版、攻略-统一规范版、浮生助手、我的-统一规范版")
    HandoffGroup("社区闭环", "用于二级详情开发", "帖子详情、发布帖子、举报与内容审核、社区等级成长")
    HandoffGroup("攻略闭环", "用于攻略系统开发", "攻略详情-深度优化版、攻略生成分享长图、角色图鉴、角色详情-补齐版、角色对比")
    HandoffGroup("助手工具", "用于工具功能开发", "全域招募、组合模拟、邀请码查看、图片管理、审核状态")
    HandoffGroup("账号与个人", "用于账户体系开发", "访客入口-产品化优化版、登录注册-补齐版、新手引导三步、消息中心-深度优化版、收藏与浏览历史、设置与隐私")
    HandoffGroup("规范与状态", "用于全局状态参考", "组件规范、状态与异常、页面结构说明")
    FushengCard(tonal = true) {
        Text("交付规则", fontWeight = FontWeight.Bold)
        Text("优先使用命名含品牌一致性版、深度优化版、补齐版的页面；原始版仅作历史参考；所有新增页面保持全中文、纯白背景、浅色组件。", color = FushengMuted)
    }
}

@Composable
private fun HandoffGroup(title: String, desc: String, pages: String) {
    FushengCard {
        Text(title, fontWeight = FontWeight.Bold)
        Text(desc, color = FushengBlue)
        Text(pages, color = FushengMuted)
    }
}

@Composable
private fun GridActions(items: List<Pair<String, AppDestination>>, navigate: (AppDestination) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        items.chunked(2).forEachIndexed { rowIndex, row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                row.forEachIndexed { columnIndex, item ->
                    val title = item.first
                    val destination = item.second
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .height(112.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .background(Color.White)
                            .border(1.dp, FushengLine, RoundedCornerShape(18.dp))
                            .clickable { navigate(destination) }
                            .padding(14.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(FushengBlueSoft),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(title.take(1), color = FushengBlue, fontWeight = FontWeight.Bold)
                        }
                        Column {
                            Text(title, color = FushengText, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("进入$title", color = FushengMuted, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun ToggleRow(title: String, checkedDefault: Boolean) {
    val checked = remember { mutableStateOf(checkedDefault) }
    FushengCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(title, modifier = Modifier.weight(1f), fontWeight = FontWeight.SemiBold)
            Switch(checked = checked.value, onCheckedChange = { checked.value = it })
        }
    }
}

@Composable
private fun StatBlock(title: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(FushengBlueSoft)
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(value, fontWeight = FontWeight.Bold, color = FushengBlue)
        Text(title, color = FushengMuted, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun Avatar(text: String, size: Int = 42) {
    Box(
        modifier = Modifier
            .size(size.dp)
            .clip(CircleShape)
            .background(FushengPurpleSoft),
        contentAlignment = Alignment.Center
    ) {
        Text(text.take(1), color = FushengPurple, fontWeight = FontWeight.Bold)
    }
}


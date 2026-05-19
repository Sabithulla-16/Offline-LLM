@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.example.llama.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.viewinterop.AndroidView
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.widget.HorizontalScrollView
import android.widget.TextView
import io.noties.prism4j.Prism4j
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import android.net.Uri
import com.example.llama.llama.RuntimeStepStatus
import com.example.llama.models.DownloadSnapshot
import com.example.llama.models.DownloadStatus
import com.example.llama.models.InstalledModelInfo
import com.example.llama.models.ModelCatalog
import com.example.llama.models.ModelSpec
import com.example.llama.models.StorageSummary
import com.example.llama.models.UiConversation
import com.example.llama.models.UiMessage
import com.example.llama.models.WebSource
import com.example.llama.navigation.AppDestination
import com.example.llama.ui.theme.BackgroundAmoled
import com.example.llama.ui.theme.CardBackground
import com.example.llama.ui.theme.DangerColor
import com.example.llama.ui.theme.NeonGlow
import com.example.llama.ui.theme.PurpleAccent
import com.example.llama.ui.theme.SuccessColor
import com.example.llama.ui.theme.TextPrimary
import com.example.llama.ui.theme.TextSecondary
import com.example.llama.utils.toSizeLabel
import com.example.llama.utils.toTimeLabel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlin.math.PI
import kotlin.math.sin
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private const val APP_LOGO_ASSET = "file:///android_asset/brand_logo_zoom.png"
private const val CHAT_AVATAR_ASSET = "file:///android_asset/brand_logo_zoom.png"
private const val CENTER_CHAT_LOGO_ASSET = "file:///android_asset/llama_logo_transparent.png"
private const val SPLASH_LOGO_ASSET = "file:///android_asset/llama_logo_transparent.png"
private const val MODEL_ICON_ASSET = "file:///android_asset/llama_logo_transparent.png"
private const val WEB_SEARCH_TAG = "[WEB_SEARCH_REQUIRED]"

@Composable
fun LlamaApp(viewModel: LlamaViewModel) {
    val navController = rememberNavController()
    val snackbars = remember { SnackbarHostState() }
    val error by viewModel.error.collectAsState()
    val exportPath by viewModel.lastExportPath.collectAsState()

    LaunchedEffect(error) {
        if (!error.isNullOrBlank()) {
            snackbars.showSnackbar(error ?: "")
            viewModel.clearError()
        }
    }
    LaunchedEffect(exportPath) {
        if (!exportPath.isNullOrBlank()) {
            snackbars.showSnackbar("Chats exported: $exportPath")
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbars) },
        containerColor = Color.Transparent,
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = AppDestination.Splash.route,
            modifier = Modifier.padding(padding),
        ) {
            composable(AppDestination.Splash.route) {
                val scope = rememberCoroutineScope()
                SplashScreen(
                    onDone = {
                        scope.launch {
                            val route = viewModel.destinationAfterSplash()
                            navController.navigate(route) {
                                popUpTo(AppDestination.Splash.route) { inclusive = true }
                            }
                        }
                    }
                )
            }
            composable(AppDestination.Welcome.route) {
                WelcomeScreen(
                    onContinue = { navController.navigate(AppDestination.ModelSelection.route) }
                )
            }
            composable(AppDestination.ModelSelection.route) {
                val installed by viewModel.installedModels.collectAsState()
                ModelSelectionScreen(
                    models = viewModel.modelCatalog,
                    installed = installed,
                    onBack = { navController.popBackStack() },
                    onPick = { model ->
                        val installedModel = installed.firstOrNull { it.modelId == model.id }
                        val isDownloaded = installedModel?.isDownloaded == true
                        val hasPartial = (installedModel?.downloadedBytes ?: 0L) > 0L && !isDownloaded
                        viewModel.setSelectedModel(model.id)
                        when {
                            isDownloaded -> {
                                viewModel.activateModel(model.id)
                                navController.navigate(AppDestination.Initializing.route)
                            }
                            hasPartial -> {
                                navController.navigate(AppDestination.DownloadProgress.create(model.id))
                            }
                            else -> navController.navigate(AppDestination.DownloadConfirm.create(model.id))
                        }
                    },
                )
            }
            composable(AppDestination.DownloadConfirm.route) { backStack ->
                val modelId = backStack.arguments?.getString("modelId").orEmpty()
                val model = ModelCatalog.byId(modelId)
                if (model == null) {
                    MissingModelScreen(onBack = { navController.popBackStack() })
                } else {
                    DownloadConfirmScreen(
                        model = model,
                        onBack = { navController.popBackStack() },
                        onDownload = {
                            viewModel.beginDownload(model.id)
                            navController.navigate(AppDestination.DownloadProgress.create(model.id))
                        },
                    )
                }
            }
            composable(AppDestination.DownloadProgress.route) { backStack ->
                val modelId = backStack.arguments?.getString("modelId").orEmpty()
                val model = ModelCatalog.byId(modelId)
                if (model == null) {
                    MissingModelScreen(onBack = { navController.popBackStack() })
                } else {
                    val downloadSnapshots by viewModel.downloads.collectAsState()
                    val snapshot = downloadSnapshots[modelId] ?: DownloadSnapshot(
                        modelId = modelId,
                        totalBytes = model.sizeBytes,
                    )
                    val latestSnapshot by rememberUpdatedState(snapshot)
                    DisposableEffect(Unit) {
                        onDispose {
                            if (latestSnapshot.status == DownloadStatus.DOWNLOADING ||
                                latestSnapshot.status == DownloadStatus.QUEUED
                            ) {
                                viewModel.pauseDownload(modelId)
                            }
                        }
                    }
                    DownloadProgressScreen(
                        model = model,
                        snapshot = snapshot,
                        onBack = { navController.popBackStack() },
                        onPauseResume = {
                            when (snapshot.status) {
                                DownloadStatus.DOWNLOADING -> viewModel.pauseDownload(modelId)
                                DownloadStatus.PAUSED, DownloadStatus.IDLE, DownloadStatus.FAILED, DownloadStatus.QUEUED -> viewModel.beginDownload(modelId)
                                else -> Unit
                            }
                        },
                    )

                    LaunchedEffect(snapshot.status) {
                        if (snapshot.status == DownloadStatus.COMPLETED) {
                            navController.navigate(AppDestination.ModelInstalled.create(modelId)) {
                                popUpTo(AppDestination.DownloadProgress.route)
                            }
                        }
                    }
                }
            }
            composable(AppDestination.ModelInstalled.route) { backStack ->
                val modelId = backStack.arguments?.getString("modelId").orEmpty()
                val model = ModelCatalog.byId(modelId)
                if (model == null) {
                    MissingModelScreen(onBack = { navController.popBackStack() })
                } else {
                    ModelInstalledScreen(
                        model = model,
                        onStart = {
                            viewModel.setSelectedModel(model.id)
                            viewModel.activateModel(model.id)
                            navController.navigate(AppDestination.Initializing.route) {
                                popUpTo(AppDestination.Welcome.route) { inclusive = true }
                            }
                        },
                    )
                }
            }
            composable(AppDestination.Initializing.route) {
                val runtime by viewModel.runtimeState.collectAsState()
                val isSwitching by viewModel.isSwitchingModel.collectAsState()
                val selectedModelId by viewModel.selectedModelId.collectAsState()
                InitializingScreen(
                    runtimeState = runtime,
                    modelName = ModelCatalog.byId(selectedModelId)?.displayName,
                    onBack = { navController.popBackStack() },
                )
                LaunchedEffect(Unit) {
                    viewModel.initializeActiveModel()
                }
                LaunchedEffect(runtime.isReady, isSwitching) {
                    if (runtime.isReady && !isSwitching) {
                        navController.navigate(AppDestination.Chat.route) {
                            popUpTo(AppDestination.Initializing.route) { inclusive = true }
                        }
                    }
                }
            }
            composable(AppDestination.Chat.route) {
                ChatRoute(
                    viewModel = viewModel,
                    navController = navController,
                )
            }
            composable(AppDestination.Conversations.route) {
                ConversationsScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onOpenChat = {
                        navController.navigate(AppDestination.Chat.route)
                    },
                )
            }
            composable(AppDestination.Models.route) {
                ModelManagementScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onChangeModel = { navController.navigate(AppDestination.ChangeModel.route) },
                    onConfirmDownload = { modelId ->
                        navController.navigate(AppDestination.DownloadConfirm.create(modelId))
                    },
                    onResumeDownload = { modelId ->
                        navController.navigate(AppDestination.DownloadProgress.create(modelId))
                    },
                    onSelectInstalled = { modelId ->
                        viewModel.activateModel(modelId)
                        navController.navigate(AppDestination.Initializing.route)
                    },
                )
            }
            composable(AppDestination.ChangeModel.route) {
                ChangeModelScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onDone = {
                        navController.navigate(AppDestination.Initializing.route) {
                            popUpTo(AppDestination.ChangeModel.route) { inclusive = true }
                        }
                    },
                )
            }
            composable(AppDestination.Settings.route) {
                SettingsScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                )
            }
            composable(AppDestination.Storage.route) {
                StorageScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                )
            }
            composable(AppDestination.About.route) {
                AboutScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}

@Composable
private fun SplashScreen(onDone: () -> Unit) {
    val pulse = rememberInfiniteTransition(label = "pulse")
    val alpha by pulse.animateFloat(
        initialValue = 0.45f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1300),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "alpha",
    )
    LaunchedEffect(Unit) {
        delay(1500L)
        onDone()
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundAmoled),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            AsyncImage(
                model = SPLASH_LOGO_ASSET,
                contentDescription = "Llama AI",
                modifier = Modifier
                    .size(220.dp)
                    .alpha(alpha),
            )
            Text(
                text = "Llama AI",
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary,
            )
            Spacer(Modifier.height(22.dp))
            LinearProgressIndicator(
                modifier = Modifier.width(220.dp),
                color = PurpleAccent,
                trackColor = CardBackground,
            )
        }
    }
}

@Composable
private fun WelcomeScreen(onContinue: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(10.dp))
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            AsyncImage(
                model = APP_LOGO_ASSET,
                contentDescription = null,
                modifier = Modifier.size(132.dp),
            )
            Spacer(Modifier.height(18.dp))
            Text(
                text = "Welcome to",
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary,
            )
            Text(
                text = "Llama AI",
                style = MaterialTheme.typography.headlineMedium,
                color = PurpleAccent,
            )
            Spacer(Modifier.height(24.dp))
            FeatureRow("100% Offline")
            FeatureRow("Private & Secure")
            FeatureRow("Runs On Your Device")
        }
        NeonButton(
            label = "Continue",
            modifier = Modifier.fillMaxWidth(),
            onClick = onContinue,
        )
    }
}

@Composable
private fun FeatureRow(text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 7.dp),
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(CardBackground)
                .border(1.dp, NeonGlow.copy(alpha = 0.4f), CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Icon(Icons.Outlined.Check, contentDescription = null, tint = SuccessColor, modifier = Modifier.size(16.dp))
        }
        Spacer(Modifier.width(10.dp))
        Text(text = text, color = TextSecondary, style = MaterialTheme.typography.titleMedium)
    }
}

@Composable
private fun ModelSelectionScreen(
    models: List<ModelSpec>,
    installed: List<InstalledModelInfo>,
    onBack: () -> Unit,
    onPick: (ModelSpec) -> Unit,
) {
    ScreenScaffold(title = "Choose a Model", onBack = onBack) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 18.dp)
                .padding(bottom = 16.dp),
        ) {
            Text(
                text = "Select a model to download and run locally.",
                color = TextSecondary,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(bottom = 16.dp),
            )
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 12.dp),
            ) {
                items(models, key = { it.id }) { model ->
                    val isInstalled = installed.any { it.modelId == model.id && it.isDownloaded }
                    ModelCard(
                        model = model,
                        installed = isInstalled,
                        onClick = { onPick(model) },
                    )
                }
            }
        }
    }
}

@Composable
private fun ModelCard(
    model: ModelSpec,
    installed: Boolean,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        border = BorderStroke(1.dp, NeonGlow.copy(alpha = 0.18f)),
        shape = RoundedCornerShape(18.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(CardBackground),
                contentAlignment = Alignment.Center,
            ) {
                AsyncImage(
                    model = MODEL_ICON_ASSET,
                    contentDescription = null,
                    modifier = Modifier.size(40.dp),
                )
            }
            Spacer(Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = model.displayName,
                        color = TextPrimary,
                        style = MaterialTheme.typography.titleMedium,
                    )
                    if (model.isRecommended) {
                        Spacer(Modifier.width(8.dp))
                        Surface(
                            color = PurpleAccent.copy(alpha = 0.35f),
                            shape = RoundedCornerShape(30.dp),
                        ) {
                            Text(
                                text = "Recommended",
                                color = TextPrimary,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            )
                        }
                    }
                }
                Text(text = model.subtitle, color = TextSecondary, style = MaterialTheme.typography.bodyMedium)
                Text(
                    text = "Size: ${model.sizeLabel} · ${model.requiredRamGb}GB RAM",
                    color = TextSecondary.copy(alpha = 0.9f),
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
            if (installed) {
                Text(text = "Installed", color = SuccessColor, style = MaterialTheme.typography.labelLarge)
            } else {
                Icon(Icons.Default.Download, contentDescription = null, tint = PurpleAccent)
            }
        }
    }
}

@Composable
private fun DownloadConfirmScreen(
    model: ModelSpec,
    onBack: () -> Unit,
    onDownload: () -> Unit,
) {
    ScreenScaffold(title = model.displayName, onBack = onBack) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 22.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Column {
                Spacer(Modifier.height(12.dp))
                Box(
                    modifier = Modifier
                        .size(96.dp)
                        .clip(CircleShape)
                        .background(PurpleAccent.copy(alpha = 0.35f)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(Icons.Default.Download, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(40.dp))
                }
                Spacer(Modifier.height(14.dp))
                Text(model.displayName, color = TextPrimary, style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(8.dp))
                Text("Size: ${model.sizeLabel}", color = TextSecondary, style = MaterialTheme.typography.bodyLarge)
                Text("Required Space: ${(model.sizeBytes * 1.55).toLong().toSizeLabel()}", color = TextSecondary, style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(18.dp))
                GlassCard {
                    Text(
                        text = "This model will be downloaded and stored on your device.",
                        color = TextSecondary,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                Spacer(Modifier.height(18.dp))
                ModelDetailSection(title = "Description") {
                    Text(model.description, color = TextSecondary, style = MaterialTheme.typography.bodyMedium)
                }
                Spacer(Modifier.height(12.dp))
                ModelDetailSection(title = "Capabilities") {
                    BulletList(items = model.capabilities)
                }
                Spacer(Modifier.height(12.dp))
                ModelDetailSection(title = "Best for") {
                    BulletList(items = model.useCases)
                }
            }
            NeonButton(
                label = "Download",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 14.dp),
                onClick = onDownload,
            )
        }
    }
}

@Composable
private fun DownloadProgressScreen(
    model: ModelSpec,
    snapshot: DownloadSnapshot,
    onBack: () -> Unit,
    onPauseResume: () -> Unit,
) {
    ScreenScaffold(title = "Downloading", onBack = onBack) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(Modifier.height(14.dp))
            Text(text = model.displayName, color = TextPrimary, style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(20.dp))
            Box(contentAlignment = Alignment.Center) {
                CircularProgressIndicator(
                    progress = { snapshot.progress },
                    color = PurpleAccent,
                    trackColor = CardBackground,
                    strokeWidth = 10.dp,
                    modifier = Modifier.size(210.dp),
                )
                Text(
                    text = "${(snapshot.progress * 100f).toInt()}%",
                    color = TextPrimary,
                    style = MaterialTheme.typography.headlineMedium,
                )
            }
            Spacer(Modifier.height(16.dp))
            Text(
                text = "${snapshot.downloadedBytes.toSizeLabel()} / ${(snapshot.totalBytes.takeIf { it > 0L } ?: model.sizeBytes).toSizeLabel()}",
                color = TextSecondary,
                style = MaterialTheme.typography.titleMedium,
            )
            Text(
                text = when (snapshot.status) {
                    DownloadStatus.DOWNLOADING -> "${snapshot.speedBytesPerSec.toSizeLabel()}/s"
                    DownloadStatus.PAUSED -> "Paused"
                    DownloadStatus.FAILED -> snapshot.error ?: "Failed"
                    else -> snapshot.status.name.lowercase().replaceFirstChar { it.uppercase() }
                },
                color = if (snapshot.status == DownloadStatus.FAILED) DangerColor else TextSecondary,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 6.dp),
            )
            if (snapshot.status == DownloadStatus.PAUSED) {
                Spacer(Modifier.height(12.dp))
                GlassCard {
                    Text(
                        text = "Download paused. Tap Resume to continue.",
                        color = TextSecondary,
                        style = MaterialTheme.typography.titleMedium,
                    )
                }
            }
            Spacer(Modifier.height(24.dp))
            NeonButton(
                label = if (snapshot.status == DownloadStatus.DOWNLOADING) "Pause" else "Resume",
                icon = if (snapshot.status == DownloadStatus.DOWNLOADING) Icons.Default.Pause else Icons.Default.PlayArrow,
                onClick = onPauseResume,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
private fun VoicePulseIndicator(
    isSpeaking: Boolean,
    intensity: Float,
    startMs: Long?,
    durationMs: Long,
    modifier: Modifier = Modifier,
) {
    val transition = rememberInfiniteTransition(label = "voicePulse")
    val progress = remember { androidx.compose.animation.core.Animatable(0f) }
    val base = if (isSpeaking) 0.3f else 0.2f
    val peak = if (isSpeaking) (0.6f + 0.4f * intensity).coerceIn(0.5f, 1f) else 0.25f
    val barCount = 18
    val bars = (0 until barCount).toList()
    LaunchedEffect(isSpeaking, startMs, durationMs) {
        if (isSpeaking && startMs != null && durationMs > 0L) {
            progress.snapTo(0f)
            progress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = durationMs.coerceAtMost(120_000L).toInt()),
            )
        } else {
            progress.snapTo(0f)
        }
    }
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        bars.forEach { index ->
            val wave by transition.animateFloat(
                initialValue = 0f,
                targetValue = 1f,
                animationSpec = infiniteRepeatable(
                    animation = tween(durationMillis = 600 + (index * 120)),
                    repeatMode = RepeatMode.Reverse,
                ),
                label = "voiceWave$index",
            )
            val waveHeight = 0.5f + 0.5f * sin((wave + (index * 0.18f)) * (2f * PI).toFloat())
            val progressFalloff = (1f - (progress.value * 0.25f)).coerceIn(0.6f, 1f)
            val height by transition.animateFloat(
                initialValue = base,
                targetValue = peak,
                animationSpec = infiniteRepeatable(
                    animation = tween(durationMillis = 520 + (index * 120), delayMillis = index * 90),
                    repeatMode = RepeatMode.Reverse,
                ),
                label = "voiceBar$index",
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 1.dp)
                    .height(16.dp)
                    .graphicsLayer(
                        scaleY = (height * waveHeight * progressFalloff).coerceIn(0.2f, 1f),
                        transformOrigin = TransformOrigin(0.5f, 1f),
                    )
                    .background(PurpleAccent.copy(alpha = 0.7f), RoundedCornerShape(2.dp)),
            )
        }
    }
}

@Composable
private fun ModelDetailSection(
    title: String,
    content: @Composable () -> Unit,
) {
    Column {
        Text(title, color = TextPrimary, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(6.dp))
        content()
    }
}

@Composable
private fun BulletList(items: List<String>) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        items.forEach { item ->
            Text(text = "• $item", color = TextSecondary, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

private fun estimateSpeechDurationMs(text: String): Long {
    val words = text.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
    val wordCount = words.size.coerceAtLeast(1)
    val estimated = wordCount * 320L
    return estimated.coerceIn(1500L, 120_000L)
}

@Composable
private fun ModelInstalledScreen(model: ModelSpec, onStart: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(22.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .clip(CircleShape)
                    .background(SuccessColor.copy(alpha = 0.24f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(Icons.Outlined.Check, contentDescription = null, tint = SuccessColor, modifier = Modifier.size(56.dp))
            }
            Spacer(Modifier.height(18.dp))
            Text("Model Installed Successfully!", color = TextPrimary, style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center)
            Spacer(Modifier.height(8.dp))
            Text("${model.displayName} is ready to use.", color = TextSecondary, style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(22.dp))
            NeonButton(label = "Start Chatting", onClick = onStart, modifier = Modifier.fillMaxWidth())
        }
    }
}

@Composable
private fun InitializingScreen(
    runtimeState: com.example.llama.llama.RuntimeUiState,
    modelName: String?,
    onBack: () -> Unit,
) {
    ScreenScaffold(title = "Initializing Model", onBack = onBack, showBack = false) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(Modifier.height(20.dp))
            AsyncImage(
                model = CENTER_CHAT_LOGO_ASSET,
                contentDescription = null,
                modifier = Modifier.size(160.dp),
            )
            Spacer(Modifier.height(14.dp))
            Text("Loading AI Model...", color = TextPrimary, style = MaterialTheme.typography.headlineMedium)
            modelName?.let { name ->
                Spacer(Modifier.height(8.dp))
                Text("Switching to $name", color = TextSecondary, style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(Modifier.height(18.dp))
            runtimeState.steps.forEach { step ->
                val color = when (step.status) {
                    RuntimeStepStatus.DONE -> SuccessColor
                    RuntimeStepStatus.RUNNING -> PurpleAccent
                    RuntimeStepStatus.PENDING -> TextSecondary
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .size(14.dp)
                            .clip(CircleShape)
                            .background(color.copy(alpha = 0.2f))
                            .border(1.dp, color, CircleShape),
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(step.label, color = color, style = MaterialTheme.typography.titleMedium)
                }
            }
            AnimatedVisibility(runtimeState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.padding(top = 20.dp),
                    color = PurpleAccent,
                    trackColor = CardBackground,
                )
            }
            runtimeState.error?.let {
                Text(
                    text = it,
                    color = DangerColor,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 16.dp),
                )
            }
        }
    }
}

@Composable
private fun ChatRoute(
    viewModel: LlamaViewModel,
    navController: NavHostController,
) {
    val conversations by viewModel.conversations.collectAsState()
    val messages by viewModel.messages.collectAsState()
    val selectedConversationId by viewModel.selectedConversationId.collectAsState()
    val isGenerating by viewModel.isGenerating.collectAsState()
    val isThinking by viewModel.isThinking.collectAsState()
    val pendingNewConversation by viewModel.pendingNewConversation.collectAsState()
    val runtime by viewModel.runtimeState.collectAsState()
    val activeModelId by viewModel.activeModelId.collectAsState()
    val drawerState = rememberDrawerState(initialValue = androidx.compose.material3.DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    var speakingMessageId by remember { mutableStateOf<String?>(null) }
    var speakingText by remember { mutableStateOf("") }
    var isSpeaking by remember { mutableStateOf(false) }
    var speakingStartMs by remember { mutableStateOf<Long?>(null) }
    var speakingDurationMs by remember { mutableStateOf(0L) }
    var ttsReady by remember { mutableStateOf(false) }
    var ttsBusyId by remember { mutableStateOf<String?>(null) }
    val tts = remember {
        TextToSpeech(context) { status ->
            ttsReady = status == TextToSpeech.SUCCESS
        }
    }
    DisposableEffect(tts) {
        tts.language = Locale.getDefault()
        tts.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String) {
                isSpeaking = true
                ttsBusyId = utteranceId
            }

            override fun onDone(utteranceId: String) {
                if (ttsBusyId == utteranceId) {
                    isSpeaking = false
                    ttsBusyId = null
                    speakingMessageId = null
                    speakingStartMs = null
                }
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String) {
                if (ttsBusyId == utteranceId) {
                    isSpeaking = false
                    ttsBusyId = null
                    speakingMessageId = null
                    speakingStartMs = null
                }
            }
        })
        onDispose {
            tts.stop()
            tts.shutdown()
        }
    }
    var input by rememberSaveable { mutableStateOf("") }

    ModalNavigationDrawer(
        drawerState = drawerState,
        scrimColor = NeonGlow.copy(alpha = 0.08f),
        drawerContent = {
            DrawerPanel(
                onRoute = { route ->
                    scope.launch {
                        drawerState.close()
                        when (route) {
                            "new" -> viewModel.startNewChat()
                            "export" -> viewModel.exportChats()
                            else -> navController.navigate(route)
                        }
                    }
                },
            )
        },
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            val isDarkTheme = MaterialTheme.colorScheme.background.luminance() < 0.5f
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("Llama", color = TextPrimary)
                                Text(" AI", color = if (isDarkTheme) PurpleAccent else Color(0xFF5C3DCB))
                            }
                            Text(
                                text = activeModelId?.let { id -> ModelCatalog.byId(id)?.displayName } ?: "Offline Runtime",
                                color = TextSecondary,
                                style = MaterialTheme.typography.bodyMedium,
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu", tint = TextPrimary)
                        }
                    },
                    actions = {
                        IconButton(onClick = { navController.navigate(AppDestination.Settings.route) }) {
                            Icon(Icons.Default.Settings, contentDescription = "Settings", tint = TextPrimary)
                        }
                    },
                )
            },
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(horizontal = 14.dp),
            ) {
                val pulseIntensity = (speakingText.length.coerceAtMost(160) / 160f) * 0.6f + 0.4f
                if (isSpeaking) {
                    Surface(
                        color = CardBackground,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, NeonGlow.copy(alpha = 0.16f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.VolumeUp, contentDescription = null, tint = PurpleAccent)
                                    Spacer(Modifier.width(8.dp))
                                    Text("Reading aloud...", color = TextPrimary, style = MaterialTheme.typography.bodyMedium)
                                }
                                Spacer(Modifier.height(6.dp))
                                VoicePulseIndicator(
                                    isSpeaking = isSpeaking,
                                    intensity = pulseIntensity,
                                    startMs = speakingStartMs,
                                    durationMs = speakingDurationMs,
                                    modifier = Modifier.fillMaxWidth(),
                                )
                            }
                            IconButton(onClick = {
                                tts.stop()
                                isSpeaking = false
                                speakingMessageId = null
                                ttsBusyId = null
                                speakingStartMs = null
                            }) {
                                Icon(Icons.Default.Close, contentDescription = "Stop", tint = TextSecondary)
                            }
                        }
                    }
                }
                if (!runtime.isReady) {
                    LinearProgressIndicator(
                        modifier = Modifier.fillMaxWidth(),
                        color = PurpleAccent,
                        trackColor = CardBackground,
                    )
                }
                val visibleMessages = if (pendingNewConversation) emptyList() else messages
                Box(modifier = Modifier.weight(1f)) {
                    MessagesList(
                        messages = visibleMessages,
                        isGenerating = isGenerating,
                        isThinking = isThinking,
                        onRegenerate = viewModel::regenerateLastResponse,
                        onReadAloud = { messageId, text ->
                            if (ttsReady) {
                                speakingMessageId = messageId
                                speakingText = text
                                speakingStartMs = System.currentTimeMillis()
                                speakingDurationMs = estimateSpeechDurationMs(text)
                                val params = android.os.Bundle()
                                params.putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, messageId)
                                tts.speak(text, TextToSpeech.QUEUE_FLUSH, params, messageId)
                            }
                        },
                        speakingMessageId = speakingMessageId,
                        isSpeaking = isSpeaking,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = CardBackground,
                    border = BorderStroke(1.dp, NeonGlow.copy(alpha = 0.23f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        TextField(
                            value = input,
                            onValueChange = { input = it },
                            modifier = Modifier.weight(1f),
                            placeholder = { Text("Type a message...", color = TextSecondary) },
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                disabledContainerColor = Color.Transparent,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                            ),
                            maxLines = 3,
                        )
                        Spacer(Modifier.width(8.dp))
                        NeonIconButton(
                            icon = if (isGenerating) Icons.Default.Stop else Icons.Default.Send,
                            enabled = if (isGenerating) true else (input.isNotBlank() && runtime.isReady),
                            onClick = {
                                if (isGenerating) {
                                    viewModel.stopGenerating()
                                } else {
                                    val text = input.trim()
                                    if (text.isNotBlank()) {
                                        viewModel.sendMessage(text)
                                        input = ""
                                    }
                                }
                            },
                        )
                    }
                }
            }
        }
    }

    LaunchedEffect(conversations.size, pendingNewConversation, selectedConversationId) {
        if (!pendingNewConversation && conversations.isNotEmpty() && selectedConversationId == null) {
            viewModel.selectConversation(conversations.first().id)
        }
    }

    LaunchedEffect(runtime.isReady) {
        if (!runtime.isReady) {
            navController.navigate(AppDestination.Initializing.route) {
                popUpTo(AppDestination.Chat.route) { inclusive = true }
            }
        }
    }
}

@Composable
private fun MessagesList(
    messages: List<UiMessage>,
    isGenerating: Boolean,
    isThinking: Boolean,
    onRegenerate: (String) -> Unit,
    onReadAloud: (String, String) -> Unit,
    speakingMessageId: String?,
    isSpeaking: Boolean,
    modifier: Modifier = Modifier,
) {
    val listState = rememberLazyListState()
    LaunchedEffect(messages.size, isGenerating) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    LazyColumn(
        state = listState,
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(top = 12.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        if (messages.isEmpty()) {
            item {
                EmptyChatCard()
            }
        } else {
            itemsIndexed(messages, key = { _, item -> item.id }) { _, message ->
                MessageRow(
                    message = message,
                    onRegenerate = onRegenerate,
                    onReadAloud = onReadAloud,
                    isSpeaking = isSpeaking && speakingMessageId == message.id,
                )
            }
            if (isGenerating) {
                item {
                    Text(
                        text = if (isThinking) "Llama is thinking..." else "Llama is typing...",
                        color = TextSecondary,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(start = 56.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyChatCard() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 50.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        AsyncImage(model = CENTER_CHAT_LOGO_ASSET, contentDescription = null, modifier = Modifier.size(132.dp))
        Spacer(Modifier.height(14.dp))
        Text("Start a new conversation", color = TextPrimary, style = MaterialTheme.typography.titleLarge)
        Text("Ask me anything!", color = TextSecondary, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
private fun MessageRow(
    message: UiMessage,
    onRegenerate: (String) -> Unit,
    onReadAloud: (String, String) -> Unit,
    isSpeaking: Boolean,
) {
    val isUser = message.role == "user"
    val clipboard = LocalClipboardManager.current
    val thinkSplit = remember(message.content) { splitThinking(message.content) }
    val rawVisible = cleanModelTokens(if (isUser) thinkSplit.visibleText else thinkSplit.visibleText.trimStart())
    val displayText = sanitizePlainText(rawVisible)
    val readAloudText = stripCodeBlocks(displayText)
    val hasThink = !isUser && thinkSplit.thinkText.isNotBlank()
    var thinkCollapsed by rememberSaveable(message.id) { mutableStateOf(false) }
    val hasWebSources = !isUser && message.webUsed && message.webSources.isNotEmpty()
    var webSourcesCollapsed by rememberSaveable(message.id + "_web") { mutableStateOf(true) }
    LaunchedEffect(thinkSplit.isComplete) {
        if (thinkSplit.isComplete) {
            thinkCollapsed = true
        }
    }
    var copied by remember { mutableStateOf(false) }
    LaunchedEffect(copied) {
        if (copied) {
            delay(1200)
            copied = false
        }
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Top,
    ) {
        if (!isUser) {
            AsyncImage(
                model = CHAT_AVATAR_ASSET,
                contentDescription = null,
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(CardBackground),
            )
            Spacer(Modifier.width(8.dp))
        }
        Column(modifier = Modifier.widthIn(max = 300.dp)) {
            if (hasWebSources) {
                WebSearchBadge(onClick = { webSourcesCollapsed = !webSourcesCollapsed })
                Spacer(Modifier.height(6.dp))
                WebSourcesBlock(
                    sources = message.webSources,
                    collapsed = webSourcesCollapsed,
                    onToggle = { webSourcesCollapsed = !webSourcesCollapsed },
                )
                Spacer(Modifier.height(8.dp))
            } else if (!isUser && message.webUsed) {
                WebSearchBadge(onClick = {})
                Spacer(Modifier.height(6.dp))
            }
            if (hasThink) {
                ThinkBlock(
                    text = thinkSplit.thinkText,
                    isComplete = thinkSplit.isComplete,
                    collapsed = thinkCollapsed,
                    onToggle = {
                        if (thinkSplit.isComplete) {
                            thinkCollapsed = !thinkCollapsed
                        }
                    },
                )
                Spacer(Modifier.height(8.dp))
            }
            Surface(
                color = if (isUser) PurpleAccent.copy(alpha = 0.28f) else CardBackground,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, if (isUser) PurpleAccent.copy(alpha = 0.55f) else NeonGlow.copy(alpha = 0.16f)),
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    RenderMessageContent(
                        text = rawVisible,
                        onCopyCode = { code -> clipboard.setText(AnnotatedString(code)) },
                    )
                }
            }
            if (!isUser && !message.isStreaming) {
                Row(
                    modifier = Modifier.padding(top = 6.dp, start = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(
                        onClick = {
                            clipboard.setText(AnnotatedString(displayText))
                            copied = true
                        },
                    ) {
                        Icon(Icons.Default.ContentCopy, contentDescription = "Copy", tint = TextSecondary)
                    }
                    IconButton(onClick = { onRegenerate(message.id) }) {
                        Icon(Icons.Outlined.Refresh, contentDescription = "Regenerate", tint = TextSecondary)
                    }
                    IconButton(
                        onClick = { onReadAloud(message.id, readAloudText) },
                        enabled = !isSpeaking,
                    ) {
                        Icon(
                            Icons.Default.VolumeUp,
                            contentDescription = "Read aloud",
                            tint = if (isSpeaking) PurpleAccent else TextSecondary,
                        )
                    }
                    if (copied) {
                        Text("Copied", color = TextSecondary, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun WebSearchBadge(onClick: () -> Unit) {
    Surface(
        color = PurpleAccent.copy(alpha = 0.14f),
        contentColor = PurpleAccent,
        shape = RoundedCornerShape(999.dp),
        border = BorderStroke(1.dp, PurpleAccent.copy(alpha = 0.5f)),
        modifier = Modifier.clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null,
            onClick = onClick,
        ),
    ) {
        Text(
            text = "🌐 Web Search Used",
            color = PurpleAccent,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
        )
    }
}

@Composable
private fun WebSourcesBlock(
    sources: List<WebSource>,
    collapsed: Boolean,
    onToggle: () -> Unit,
) {
    val uriHandler = LocalUriHandler.current
    Surface(
        color = CardBackground,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, NeonGlow.copy(alpha = 0.16f)),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onToggle,
            ),
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text("Web sources", color = TextSecondary, style = MaterialTheme.typography.labelLarge)
            if (!collapsed) {
                Spacer(Modifier.height(6.dp))
                sources.forEach { source ->
                    val displayUrl = source.url.trim()
                    Text(
                        text = source.title,
                        color = PurpleAccent,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { safeOpenUri(uriHandler, displayUrl) },
                        ),
                    )
                    val host = hostFromUrl(displayUrl)
                    if (host.isNotBlank()) {
                        Text(
                            text = host,
                            color = TextSecondary,
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }
                    if (source.snippet.isNotBlank()) {
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = source.snippet,
                            color = TextSecondary,
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                }
            } else {
                Spacer(Modifier.height(4.dp))
                Text("Tap to view", color = TextSecondary, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun DrawerPanel(onRoute: (String) -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxHeight()
            .width(280.dp),
        color = MaterialTheme.colorScheme.surface,
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(model = APP_LOGO_ASSET, contentDescription = null, modifier = Modifier.size(34.dp))
                Spacer(Modifier.width(8.dp))
                Text("Llama AI", color = TextPrimary, style = MaterialTheme.typography.titleLarge)
            }
            Spacer(Modifier.height(18.dp))
            DrawerItem("New Chat", Icons.Default.ChatBubbleOutline) { onRoute("new") }
            DrawerItem("Conversations", Icons.Default.ChatBubbleOutline) { onRoute(AppDestination.Conversations.route) }
            DrawerItem("Models", Icons.Default.Download) { onRoute(AppDestination.Models.route) }
            DrawerItem("Settings", Icons.Default.Settings) { onRoute(AppDestination.Settings.route) }
            DrawerItem("Storage", Icons.Default.Storage) { onRoute(AppDestination.Storage.route) }
            DrawerItem("Export Chats", Icons.Default.FolderOpen) { onRoute("export") }
            DrawerItem("About", Icons.Default.Info) { onRoute(AppDestination.About.route) }
        }
    }
}

@Composable
private fun DrawerItem(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, contentDescription = null, tint = TextSecondary)
        Spacer(Modifier.width(10.dp))
        Text(label, color = TextPrimary, style = MaterialTheme.typography.titleMedium)
    }
}

private fun sanitizePlainText(text: String): String {
    return text
        .let { cleanModelTokens(it) }
        .replace("```", "")
        .replace(Regex("[\\[\\]\\(\\)<>]"), "")
        .replace(Regex("[*_~`#]"), "")
        .replace(Regex("(?m)^#{1,6}\\s+"), "")
        .replace(Regex("(?m)^>\\s?"), "")
        .replace(Regex("(?m)^[-+*]\\s+"), "")
    .trim()
}

private fun cleanModelTokens(text: String): String {
    return text
        .replace("<|im_start|>assistant", "")
        .replace("<|im_end|>", "")
        .replace("|assistant|", "")
    .replace(WEB_SEARCH_TAG, "")
        .trim()
}

private fun stripCodeBlocks(text: String): String {
    return text.replace(Regex("```[\\s\\S]*?```"), "").trim()
}

private fun hostFromUrl(raw: String): String {
    return runCatching { Uri.parse(raw).host.orEmpty() }.getOrDefault("")
}

private fun safeOpenUri(handler: androidx.compose.ui.platform.UriHandler, raw: String) {
    if (raw.isBlank()) return
    val normalized = when {
        raw.startsWith("//") -> "https:$raw"
        raw.startsWith("http://") || raw.startsWith("https://") -> raw
        else -> "https://$raw"
    }
    runCatching { handler.openUri(normalized) }
}

private fun shortenUrlForDisplay(raw: String, maxLength: Int = 48): String {
    if (raw.isBlank()) return ""
    val host = hostFromUrl(raw)
    if (host.isBlank()) return raw.take(maxLength)
    val path = runCatching { Uri.parse(raw).path.orEmpty() }.getOrDefault("")
    val shortPath = if (path.length > 20) path.take(18) + "…" else path
    val base = if (shortPath.isNotBlank()) "$host$shortPath" else host
    return if (base.length <= maxLength) base else base.take(maxLength - 1) + "…"
}

private fun buildLinkAnnotatedString(text: String, linkColor: Color): AnnotatedString {
    val urlRegex = Regex("https?://[^\\s)]+")
    val builder = AnnotatedString.Builder()
    var lastIndex = 0
    urlRegex.findAll(text).forEach { match ->
        val start = match.range.first
        val end = match.range.last + 1
        if (start > lastIndex) {
            builder.append(text.substring(lastIndex, start))
        }
        val url = match.value
        val display = shortenUrlForDisplay(url)
        val annotStart = builder.length
        builder.append(display)
        val annotEnd = builder.length
        builder.addStringAnnotation("url", url, annotStart, annotEnd)
        builder.addStyle(
            androidx.compose.ui.text.SpanStyle(color = linkColor),
            annotStart,
            annotEnd,
        )
        lastIndex = end
    }
    if (lastIndex < text.length) {
        builder.append(text.substring(lastIndex))
    }
    return builder.toAnnotatedString()
}

private sealed class MessageSegment {
    data class Text(val value: String) : MessageSegment()
    data class Code(val language: String, val value: String) : MessageSegment()
}

private fun parseCodeBlocks(input: String): List<MessageSegment> {
    val segments = mutableListOf<MessageSegment>()
    var index = 0
    while (index < input.length) {
        val start = input.indexOf("```", index)
        if (start == -1) {
            segments.add(MessageSegment.Text(input.substring(index)))
            break
        }
        if (start > index) {
            segments.add(MessageSegment.Text(input.substring(index, start)))
        }
        val langLineStart = start + 3
        val newline = input.indexOf('\n', langLineStart).let { if (it == -1) input.length else it }
        val language = input.substring(langLineStart, newline).trim().ifBlank { "text" }
        val codeStart = if (newline < input.length) newline + 1 else input.length
        val end = input.indexOf("```", codeStart)
        if (end == -1) {
            segments.add(MessageSegment.Text(input.substring(start)))
            break
        }
        val code = input.substring(codeStart, end)
        segments.add(MessageSegment.Code(language, code))
        index = end + 3
    }
    return segments
}

@Composable
private fun RenderMessageContent(
    text: String,
    onCopyCode: (String) -> Unit,
) {
    val uriHandler = LocalUriHandler.current
    val linkColor = PurpleAccent
    val segments = remember(text) { parseCodeBlocks(text) }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        segments.forEach { segment ->
            when (segment) {
                is MessageSegment.Text -> {
                    val cleaned = sanitizePlainText(segment.value)
                    if (cleaned.isNotBlank()) {
                        val annotated = remember(cleaned, linkColor) { buildLinkAnnotatedString(cleaned, linkColor) }
                        ClickableText(
                            text = annotated,
                            style = MaterialTheme.typography.bodyLarge.copy(color = MaterialTheme.colorScheme.onSurface),
                            onClick = { offset ->
                                annotated.getStringAnnotations("url", offset, offset)
                                    .firstOrNull()
                                    ?.let { safeOpenUri(uriHandler, it.item) }
                            },
                        )
                    }
                }
                is MessageSegment.Code -> {
                    CodeBlock(
                        language = segment.language,
                        code = segment.value,
                        onCopy = { onCopyCode(segment.value) },
                    )
                }
            }
        }
    }
}

@Composable
private fun CodeBlock(
    language: String,
    code: String,
    onCopy: () -> Unit,
) {
    val headerColor = Color(0xFF1F1F1F)
    val bodyColor = Color(0xFF151515)
    val prism4j = remember { Prism4j(AppGrammarLocator()) }
    Surface(
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, NeonGlow.copy(alpha = 0.18f)),
        color = bodyColor,
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(headerColor)
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = language.lowercase(),
                    color = TextSecondary,
                    style = MaterialTheme.typography.labelMedium,
                )
                IconButton(onClick = onCopy) {
                    Icon(Icons.Default.ContentCopy, contentDescription = "Copy code", tint = TextSecondary)
                }
            }
            AndroidView(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                factory = { context ->
                    val textView = TextView(context).apply {
                        setTextColor(0xFFE6E6E6.toInt())
                        typeface = android.graphics.Typeface.MONOSPACE
                        textSize = 13f
                        setLineSpacing(0f, 1.2f)
                        setHorizontallyScrolling(true)
                    }
                    HorizontalScrollView(context).apply {
                        isHorizontalScrollBarEnabled = true
                        addView(textView)
                    }
                },
                update = { view ->
                    val textView = view.getChildAt(0) as TextView
                    textView.text = buildHighlightedCode(prism4j, language, code.trimEnd())
                },
            )
        }
    }
}

private fun buildHighlightedCode(prism4j: Prism4j, language: String, code: String): CharSequence {
    val grammar = prism4j.grammar(language.lowercase()) ?: return code
    val nodes = prism4j.tokenize(code, grammar)
    val builder = SpannableStringBuilder()
    appendNodes(builder, nodes)
    return builder
}

private fun appendNodes(builder: SpannableStringBuilder, nodes: List<Prism4j.Node>) {
    nodes.forEach { node ->
        if (!node.isSyntax) {
            val text = (node as Prism4j.Text).literal()
            builder.append(text)
        } else {
            val syntax = node as Prism4j.Syntax
            val tokenName = syntax.alias() ?: syntax.type()
            val hasNestedSyntax = syntax.children().any { it.isSyntax }
            if (hasNestedSyntax) {
                appendNodes(builder, syntax.children())
            } else {
                val start = builder.length
                syntax.children().forEach { child ->
                    if (!child.isSyntax) {
                        builder.append((child as Prism4j.Text).literal())
                    } else {
                        builder.append((child as Prism4j.Syntax).matchedString())
                    }
                }
                val end = builder.length
                tokenColor(tokenName)?.let { color ->
                    builder.setSpan(
                        ForegroundColorSpan(color),
                        start,
                        end,
                        Spanned.SPAN_EXCLUSIVE_EXCLUSIVE,
                    )
                }
            }
        }
    }
}

private fun tokenColor(token: String): Int? {
    return when (token.lowercase()) {
        "comment", "prolog", "doctype", "cdata" -> 0xFF6A9955.toInt()
        "string", "char", "attr-value" -> 0xFFCE9178.toInt()
        "keyword", "atrule", "selector" -> 0xFFC586C0.toInt()
        "number", "constant", "symbol" -> 0xFFB5CEA8.toInt()
        "function", "method" -> 0xFFDCDCAA.toInt()
        "class-name", "type", "namespace" -> 0xFF4EC9B0.toInt()
        "boolean", "builtin" -> 0xFF569CD6.toInt()
        "operator", "punctuation" -> 0xFFD4D4D4.toInt()
        "property", "variable" -> 0xFF9CDCFE.toInt()
        "tag" -> 0xFF569CD6.toInt()
        "attr-name" -> 0xFF9CDCFE.toInt()
        else -> null
    }
}

private data class ThinkSplit(
    val thinkText: String,
    val visibleText: String,
    val isComplete: Boolean,
)

private fun splitThinking(raw: String): ThinkSplit {
    val open = "<think>"
    val close = "</think>"
    val start = raw.indexOf(open, ignoreCase = true)
    if (start == -1) {
        return ThinkSplit("", raw, true)
    }
    val afterOpen = start + open.length
    val end = raw.indexOf(close, startIndex = afterOpen, ignoreCase = true)
    return if (end == -1) {
        val think = raw.substring(afterOpen)
        val visible = raw.substring(0, start)
        ThinkSplit(think, visible, false)
    } else {
        val think = raw.substring(afterOpen, end)
        val before = raw.substring(0, start)
        val after = raw.substring(end + close.length)
        ThinkSplit(think, before + after, true)
    }
}

@Composable
private fun ThinkBlock(
    text: String,
    isComplete: Boolean,
    collapsed: Boolean,
    onToggle: () -> Unit,
) {
    Surface(
        color = CardBackground,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, NeonGlow.copy(alpha = 0.16f)),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                enabled = isComplete,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onToggle,
            ),
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            val title = if (isComplete) "Thinked" else "Thinking..."
            Text(title, color = TextSecondary, style = MaterialTheme.typography.labelLarge)
            if (!collapsed || !isComplete) {
                Spacer(Modifier.height(6.dp))
                Text(
                    text = sanitizePlainText(text),
                    color = TextSecondary,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
            if (isComplete && collapsed) {
                Spacer(Modifier.height(4.dp))
                Text("Tap to view", color = TextSecondary, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun ConversationsScreen(
    viewModel: LlamaViewModel,
    onBack: () -> Unit,
    onOpenChat: () -> Unit,
) {
    val conversations by viewModel.conversations.collectAsState()
    val selectedId by viewModel.selectedConversationId.collectAsState()
    val pendingNewConversation by viewModel.pendingNewConversation.collectAsState()
    var renameTarget by remember { mutableStateOf<UiConversation?>(null) }
    var renameValue by remember { mutableStateOf("") }

    ScreenScaffold(title = "Conversations", onBack = onBack) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 18.dp),
        ) {
            NeonButton(
                label = "New Chat",
                modifier = Modifier.fillMaxWidth(),
                icon = Icons.Default.ChatBubbleOutline,
                onClick = {
                    viewModel.startNewChat()
                    onOpenChat()
                },
            )
            Spacer(Modifier.height(12.dp))
            val grouped = remember(conversations) { groupConversations(conversations) }
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 88.dp),
            ) {
                if (pendingNewConversation) {
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = CardBackground),
                            border = BorderStroke(1.dp, NeonGlow.copy(alpha = 0.16f)),
                            modifier = Modifier.fillMaxWidth().clickable {
                                onOpenChat()
                            },
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 11.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(Icons.Default.ChatBubbleOutline, contentDescription = null, tint = PurpleAccent)
                                Spacer(Modifier.width(9.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("New chat", color = TextPrimary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Text("Draft", color = TextSecondary, style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                        }
                    }
                }
                grouped.forEach { section ->
                    item {
                        Text(section.first, color = TextSecondary, style = MaterialTheme.typography.titleMedium)
                    }
                    items(section.second, key = { it.id }) { item ->
                        var expanded by remember { mutableStateOf(false) }
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = if (selectedId == item.id) PurpleAccent.copy(alpha = 0.18f) else CardBackground
                            ),
                            border = BorderStroke(1.dp, NeonGlow.copy(alpha = 0.16f)),
                            modifier = Modifier.fillMaxWidth().clickable {
                                viewModel.selectConversation(item.id)
                                onOpenChat()
                            },
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 11.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(Icons.Default.ChatBubbleOutline, contentDescription = null, tint = PurpleAccent)
                                Spacer(Modifier.width(9.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(item.title, color = TextPrimary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Text(item.updatedAt.toTimeLabel(), color = TextSecondary, style = MaterialTheme.typography.bodyMedium)
                                }
                                Box {
                                    IconButton(onClick = { expanded = true }) {
                                        Icon(Icons.Default.MoreVert, contentDescription = null, tint = TextSecondary)
                                    }
                                    DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                                        DropdownMenuItem(
                                            text = { Text("Rename") },
                                            onClick = {
                                                renameTarget = item
                                                renameValue = item.title
                                                expanded = false
                                            },
                                        )
                                        DropdownMenuItem(
                                            text = { Text("Delete", color = DangerColor) },
                                            onClick = {
                                                viewModel.deleteConversation(item.id)
                                                expanded = false
                                            },
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (renameTarget != null) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { renameTarget = null },
            confirmButton = {
                TextButton(onClick = {
                    val target = renameTarget ?: return@TextButton
                    viewModel.renameConversation(target.id, renameValue)
                    renameTarget = null
                }) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { renameTarget = null }) { Text("Cancel") }
            },
            title = { Text("Rename chat") },
            text = {
                TextField(value = renameValue, onValueChange = { renameValue = it })
            },
        )
    }
}

@Composable
private fun ModelManagementScreen(
    viewModel: LlamaViewModel,
    onBack: () -> Unit,
    onChangeModel: () -> Unit,
    onConfirmDownload: (String) -> Unit,
    onResumeDownload: (String) -> Unit,
    onSelectInstalled: (String) -> Unit,
) {
    val installed by viewModel.installedModels.collectAsState()
    ScreenScaffold(title = "Models", onBack = onBack) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 18.dp),
        ) {
            Text("Current Model", color = TextSecondary, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(6.dp))
            installed.firstOrNull { it.isActive }?.let { active ->
                InstalledModelRow(
                    model = active,
                    showDelete = false,
                    onDelete = {},
                    onClick = null,
                    activeBadge = true,
                )
            } ?: GlassCard {
                Text("No active model", color = TextSecondary)
            }
            Spacer(Modifier.height(14.dp))
            Text("Available Models", color = TextSecondary, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 12.dp),
            ) {
                items(ModelCatalog.all, key = { it.id }) { model ->
                    val installedModel = installed.firstOrNull { it.modelId == model.id && it.isDownloaded }
                    if (installedModel != null) {
                        InstalledModelRow(
                            model = installedModel,
                            showDelete = true,
                            onDelete = { viewModel.deleteModel(model.id) },
                            onClick = { onSelectInstalled(installedModel.modelId) },
                            activeBadge = installedModel.isActive,
                        )
                    } else {
                        val partial = installed.firstOrNull { it.modelId == model.id }
                        val hasPartial = (partial?.downloadedBytes ?: 0L) > 0L
                        ModelCard(
                            model = model,
                            installed = false,
                            onClick = {
                                if (hasPartial) {
                                    onResumeDownload(model.id)
                                } else {
                                    onConfirmDownload(model.id)
                                }
                            },
                        )
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            NeonButton(
                label = "Change Model",
                modifier = Modifier.fillMaxWidth(),
                onClick = onChangeModel,
                icon = Icons.Outlined.Refresh,
            )
        }
    }
}

@Composable
private fun InstalledModelRow(
    model: InstalledModelInfo,
    showDelete: Boolean,
    onDelete: () -> Unit,
    onClick: (() -> Unit)?,
    activeBadge: Boolean,
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        border = BorderStroke(1.dp, NeonGlow.copy(alpha = 0.16f)),
        modifier = if (onClick != null) {
            Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
        } else {
            Modifier.fillMaxWidth()
        },
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(CardBackground),
            )
            {
                AsyncImage(
                    model = MODEL_ICON_ASSET,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxSize(),
                )
            }
            Spacer(Modifier.width(9.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(model.displayName, color = TextPrimary, style = MaterialTheme.typography.titleMedium)
                Text(model.sizeBytes.toSizeLabel(), color = TextSecondary, style = MaterialTheme.typography.bodyMedium)
            }
            if (activeBadge) {
                Surface(color = SuccessColor.copy(alpha = 0.22f), shape = RoundedCornerShape(50)) {
                    Text("Active", color = SuccessColor, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                }
            }
            if (showDelete) {
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = null, tint = DangerColor)
                }
            }
        }
    }
}

@Composable
private fun ChangeModelScreen(
    viewModel: LlamaViewModel,
    onBack: () -> Unit,
    onDone: () -> Unit,
) {
    val installed by viewModel.installedModels.collectAsState()
    ScreenScaffold(title = "Change Model", onBack = onBack) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 18.dp),
        ) {
            val downloaded = installed.filter { it.isDownloaded }
            if (downloaded.isEmpty()) {
                GlassCard { Text("Download a model first.", color = TextSecondary) }
            } else {
                downloaded.forEach { model ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = CardBackground),
                        border = BorderStroke(
                            1.dp,
                            if (model.isActive) PurpleAccent else NeonGlow.copy(alpha = 0.15f)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp)
                            .clickable {
                                viewModel.activateModel(model.modelId)
                                onDone()
                            },
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(model.displayName, color = TextPrimary)
                                Text(model.sizeBytes.toSizeLabel(), color = TextSecondary, style = MaterialTheme.typography.bodyMedium)
                            }
                            if (model.isActive) {
                                Icon(Icons.Outlined.Check, contentDescription = null, tint = SuccessColor)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
                GlassCard {
                    Text(
                        text = "Changing model restarts the runtime and can clear recent context.",
                        color = TextSecondary,
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsScreen(
    viewModel: LlamaViewModel,
    onBack: () -> Unit,
) {
    val settings by viewModel.settings.collectAsState()
    ScreenScaffold(title = "Settings", onBack = onBack) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 18.dp),
        ) {
            SettingsSliderRow(
                title = "Context Size",
                value = settings.contextSize.toFloat(),
                valueRange = 128f..2048f,
                valueText = "${settings.contextSize} tokens",
                onChange = { viewModel.updateContextSize(it.toInt()) },
            )
            SettingsSliderRow(
                title = "Temperature",
                value = settings.temperature,
                valueRange = 0.1f..1.3f,
                valueText = String.format(Locale.getDefault(), "%.2f", settings.temperature),
                onChange = { viewModel.updateTemperature(it) },
            )
            SettingsSliderRow(
                title = "Threads",
                value = settings.threads.toFloat(),
                valueRange = 1f..8f,
                valueText = settings.threads.toString(),
                onChange = { viewModel.updateThreads(it.toInt()) },
            )
            SettingsSliderRow(
                title = "Max Response Length",
                value = settings.maxTokens.toFloat(),
                valueRange = 64f..2048f,
                valueText = settings.maxTokens.toString(),
                onChange = { viewModel.updateMaxTokens(it.toInt()) },
            )

            Spacer(Modifier.height(16.dp))
            SettingsSwitchRow("Dark Mode", checked = settings.darkMode, onCheckedChange = viewModel::updateDarkMode)
            SettingsSelectRow(
                label = "Language",
                selected = settings.language,
                options = listOf("English", "Spanish", "German", "Hindi"),
                onSelect = viewModel::updateLanguage,
            )
            SettingsSelectRow(
                label = "Font Size",
                selected = when {
                    settings.fontScale < 0.95f -> "Small"
                    settings.fontScale > 1.1f -> "Large"
                    else -> "Medium"
                },
                options = listOf("Small", "Medium", "Large"),
                onSelect = {
                    val scale = when (it) {
                        "Small" -> 0.9f
                        "Large" -> 1.15f
                        else -> 1.0f
                    }
                    viewModel.updateFontScale(scale)
                },
            )
        }
    }
}

@Composable
private fun SettingsSliderRow(
    title: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    valueText: String,
    onChange: (Float) -> Unit,
) {
    GlassCard(modifier = Modifier.padding(bottom = 10.dp)) {
        Text(title, color = TextPrimary)
        Spacer(Modifier.height(6.dp))
        Slider(value = value, onValueChange = onChange, valueRange = valueRange)
        Text(valueText, color = TextSecondary)
    }
}

@Composable
private fun SettingsSwitchRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    GlassCard(modifier = Modifier.padding(bottom = 10.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(label, color = TextPrimary)
            Switch(checked = checked, onCheckedChange = onCheckedChange)
        }
    }
}

@Composable
private fun SettingsSelectRow(
    label: String,
    selected: String,
    options: List<String>,
    onSelect: (String) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    GlassCard(modifier = Modifier.padding(bottom = 10.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true },
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(label, color = TextPrimary)
            Text(selected, color = TextSecondary)
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onSelect(option)
                        expanded = false
                    },
                )
            }
        }
    }
}

@Composable
private fun StorageScreen(
    viewModel: LlamaViewModel,
    onBack: () -> Unit,
) {
    val summary by viewModel.storageSummary.collectAsState()
    val installed by viewModel.installedModels.collectAsState()
    ScreenScaffold(title = "Storage & Data", onBack = onBack) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 18.dp),
        ) {
            Text("Model Storage", color = TextSecondary, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            installed.filter { it.isDownloaded }.forEach { item ->
                InstalledModelRow(
                    model = item,
                    showDelete = true,
                    onDelete = { viewModel.deleteModel(item.modelId) },
                    onClick = null,
                    activeBadge = item.isActive,
                )
            }
            Spacer(Modifier.height(10.dp))
            GlassCard(modifier = Modifier.padding(vertical = 8.dp)) {
                StorageRow("Models", summary.modelBytes.toSizeLabel())
                HorizontalDivider(color = NeonGlow.copy(alpha = 0.1f))
                StorageRow("Conversations", summary.conversationBytes.toSizeLabel())
                HorizontalDivider(color = NeonGlow.copy(alpha = 0.1f))
                StorageRow("Cache", summary.cacheBytes.toSizeLabel())
            }
            NeonButton(
                label = "Clear Cache",
                onClick = { viewModel.clearCache() },
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(10.dp))
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = DangerColor.copy(alpha = 0.14f),
                border = BorderStroke(1.dp, DangerColor.copy(alpha = 0.5f)),
            ) {
                TextButton(onClick = { viewModel.clearAllData() }, modifier = Modifier.fillMaxWidth()) {
                    Text("Clear All Data", color = DangerColor, style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}

@Composable
private fun StorageRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(label, color = TextPrimary)
        Text(value, color = TextSecondary)
    }
}

@Composable
private fun AboutScreen(onBack: () -> Unit) {
    ScreenScaffold(title = "About", onBack = onBack) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 18.dp),
        ) {
            AsyncImage(model = CENTER_CHAT_LOGO_ASSET, contentDescription = null, modifier = Modifier.size(180.dp))
            Spacer(Modifier.height(16.dp))
            Text("Llama AI", color = TextPrimary, style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(6.dp))
            Text(
                "Offline AI assistant running fully on your device.",
                color = TextSecondary,
                style = MaterialTheme.typography.bodyLarge,
            )
            Text(
                "No cloud. Private by design. Built on GGUF models and llama.cpp.",
                color = TextSecondary,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 6.dp),
            )
            Spacer(Modifier.height(16.dp))
            GlassCard {
                Text("Version", color = TextSecondary, style = MaterialTheme.typography.bodyMedium)
                Text("1.0", color = TextPrimary, style = MaterialTheme.typography.titleMedium)
            }
            Spacer(Modifier.height(12.dp))
            GlassCard {
                Text("Highlights", color = TextSecondary, style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(6.dp))
                Text("• Runs offline with local models", color = TextPrimary, style = MaterialTheme.typography.bodyMedium)
                Text("• No account or network required", color = TextPrimary, style = MaterialTheme.typography.bodyMedium)
                Text("• Your chats stay on your device", color = TextPrimary, style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(Modifier.height(12.dp))
            GlassCard {
                Text("Tips", color = TextSecondary, style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(6.dp))
                Text("• Use smaller models for faster replies", color = TextPrimary, style = MaterialTheme.typography.bodyMedium)
                Text("• Increase context size for longer chats", color = TextPrimary, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
private fun MissingModelScreen(onBack: () -> Unit) {
    ScreenScaffold(title = "Model Missing", onBack = onBack) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("This model is no longer available in catalog.", color = TextSecondary)
        }
    }
}

@Composable
private fun ScreenScaffold(
    title: String,
    onBack: () -> Unit,
    showBack: Boolean = true,
    content: @Composable (PaddingValues) -> Unit,
) {
    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = { Text(title, color = TextPrimary) },
                navigationIcon = if (showBack) {
                    {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextPrimary)
                        }
                    }
                } else {
                    {}
                },
            )
        },
    ) { padding ->
        content(padding)
    }
}

@Composable
private fun GlassCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Surface(
        color = CardBackground,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, NeonGlow.copy(alpha = 0.16f)),
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.padding(12.dp), content = { content() })
    }
}

@Composable
private fun NeonButton(
    label: String,
    modifier: Modifier = Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null,
    onClick: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color.Transparent,
        border = BorderStroke(1.dp, NeonGlow.copy(alpha = 0.55f)),
        modifier = modifier.background(
            Brush.horizontalGradient(
                listOf(PurpleAccent, NeonGlow)
            ),
            shape = RoundedCornerShape(16.dp),
        ),
        onClick = onClick,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 13.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (icon != null) {
                Icon(icon, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
            }
            Text(label, color = TextPrimary, style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
private fun NeonIconButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    val isDarkTheme = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val enabledColor = if (isDarkTheme) PurpleAccent else Color(0xFF5C3DCB)
    val iconTint = if (enabled) Color.White else TextSecondary
    Surface(
        shape = CircleShape,
        color = if (enabled) enabledColor else CardBackground,
        modifier = Modifier.size(44.dp),
        onClick = onClick,
        enabled = enabled,
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = null, tint = iconTint)
        }
    }
}

private fun groupConversations(conversations: List<UiConversation>): List<Pair<String, List<UiConversation>>> {
    if (conversations.isEmpty()) return emptyList()
    val formatter = SimpleDateFormat("yyyyMMdd", Locale.getDefault())
    val now = System.currentTimeMillis()
    val todayKey = formatter.format(Date(now))
    val yesterdayKey = formatter.format(Date(now - 24 * 60 * 60 * 1000L))

    val grouped = linkedMapOf<String, MutableList<UiConversation>>(
        "Today" to mutableListOf(),
        "Yesterday" to mutableListOf(),
        "Earlier" to mutableListOf(),
    )

    conversations.forEach { item ->
        val key = formatter.format(Date(item.updatedAt))
        when (key) {
            todayKey -> grouped["Today"]?.add(item)
            yesterdayKey -> grouped["Yesterday"]?.add(item)
            else -> grouped["Earlier"]?.add(item)
        }
    }

    return grouped
        .filter { it.value.isNotEmpty() }
        .map { it.key to it.value.toList() }
}

package dev.wearstral.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.wear.compose.material3.AppScaffold
import androidx.wear.compose.material3.Icon
import androidx.wear.compose.material3.Text
import androidx.wear.compose.material3.TimeText
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.ScalingLazyColumnDefaults
import androidx.wear.compose.foundation.lazy.rememberScalingLazyListState
import dev.wearstral.R
import dev.wearstral.update.ApkInstaller
import dev.wearstral.update.UpdateChecker

// 56. Wait, 56?!

@Composable
fun SettingsScreen(
    nostalgic: Boolean,
    onToggleNostalgic: (Boolean) -> Unit,
    hapticsEnabled: Boolean,
    onToggleHaptics: (Boolean) -> Unit,
    onOpenApiKey: () -> Unit,
    onOpenModel: () -> Unit,
    onOpenVoice: () -> Unit,
    onClearHistory: () -> Unit,
    onOpenInfo: () -> Unit,
    modifier: Modifier = Modifier
) {
    var confirmClear by remember { mutableStateOf(false) }
    var clearedFlash by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val updateState by UpdateChecker.state.collectAsState()
    var downloading by remember { mutableStateOf(false) }
    var downloadProgress by remember { mutableStateOf(0f) }
    var downloadFailed by remember { mutableStateOf(false) }
    val listState = rememberScalingLazyListState()
    // keep the screen awake while an update downloads
    val view = LocalView.current
    DisposableEffect(downloading) {
        view.keepScreenOn = downloading
        onDispose { view.keepScreenOn = false }
    }
    LaunchedEffect(confirmClear) {
        if (confirmClear) {
            delay(4_000)
            confirmClear = false
        }
    }
    LaunchedEffect(clearedFlash) {
        if (clearedFlash) {
            delay(2_500)
            clearedFlash = false
        }
    }
    AppScaffold(timeText = { TimeText() }, modifier = modifier) {
        ScalingLazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .rotaryScroll(listState),
            contentPadding = PaddingValues(top = 32.dp, start = 24.dp, end = 24.dp, bottom = 44.dp),
            autoCentering = null,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            scalingParams = ScalingLazyColumnDefaults.scalingParams(edgeAlpha = 1f)
        ) {
            item {
                Text(
                    text = stringResource(R.string.settings_title),
                    style = TextStyle(fontSize = 15.sp, color = MutedColor)
                )
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(SurfaceColor)
                        .border(1.dp, BorderColor, RoundedCornerShape(14.dp))
                        .clickable { onOpenApiKey() }
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Key,
                        contentDescription = null,
                        tint = colorResource(R.color.mistral_orange),
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = stringResource(R.string.settings_api_key),
                        style = TextStyle(fontSize = 15.sp, color = Color.White)
                    )
                }
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(SurfaceColor)
                        .border(1.dp, BorderColor, RoundedCornerShape(14.dp))
                        .clickable { onOpenModel() }
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Memory,
                        contentDescription = null,
                        tint = colorResource(R.color.mistral_orange),
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = stringResource(R.string.settings_model),
                        style = TextStyle(fontSize = 15.sp, color = Color.White)
                    )
                }
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(SurfaceColor)
                        .border(1.dp, BorderColor, RoundedCornerShape(14.dp))
                        .clickable { onOpenVoice() }
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Mic,
                        contentDescription = null,
                        tint = colorResource(R.color.mistral_orange),
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = stringResource(R.string.settings_voice),
                        style = TextStyle(fontSize = 15.sp, color = Color.White)
                    )
                }
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(SurfaceColor)
                        .border(1.dp, BorderColor, RoundedCornerShape(14.dp))
                        .clickable { onToggleNostalgic(!nostalgic) }
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Favorite,
                        contentDescription = null,
                        tint = colorResource(R.color.mistral_orange),
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = stringResource(R.string.settings_nostalgic),
                        style = TextStyle(fontSize = 15.sp, color = Color.White),
                        modifier = Modifier.weight(1f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    MiniToggle(checked = nostalgic)
                }
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(SurfaceColor)
                        .border(1.dp, BorderColor, RoundedCornerShape(14.dp))
                        .clickable { onToggleHaptics(!hapticsEnabled) }
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Vibration,
                        contentDescription = null,
                        tint = colorResource(R.color.mistral_orange),
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = stringResource(R.string.settings_haptics),
                        style = TextStyle(fontSize = 15.sp, color = Color.White),
                        modifier = Modifier.weight(1f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    MiniToggle(checked = hapticsEnabled)
                }
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(SurfaceColor)
                        .border(1.dp, BorderColor, RoundedCornerShape(14.dp))
                        .clickable { onOpenInfo() }
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Info,
                        contentDescription = null,
                        tint = colorResource(R.color.mistral_orange),
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = stringResource(R.string.settings_info),
                        style = TextStyle(fontSize = 15.sp, color = Color.White)
                    )
                }
            }
            item {
                val release =
                    (updateState as? UpdateChecker.UpdateState.UpdateAvailable)?.release
                val apkUrl = release?.apkUrl
                val busy = downloading || updateState is UpdateChecker.UpdateState.Checking
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(SurfaceColor)
                        .border(1.dp, BorderColor, RoundedCornerShape(14.dp))
                        .clickable {
                            when {
                                busy -> Unit
                                apkUrl != null -> {
                                    downloading = true
                                    downloadFailed = false
                                    downloadProgress = 0f
                                    scope.launch {
                                        ApkInstaller.downloadAndInstall(
                                            context = context,
                                            url = apkUrl,
                                            onProgress = { p -> downloadProgress = p }
                                        ).onFailure { downloadFailed = true }
                                        downloading = false
                                    }
                                }

                                release != null -> {
                                    runCatching {
                                        context.startActivity(
                                            Intent(Intent.ACTION_VIEW, Uri.parse(release.htmlUrl))
                                        )
                                    }
                                }

                                else -> UpdateChecker.checkNow(context)
                            }
                        }
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.CloudDownload,
                        contentDescription = null,
                        tint = colorResource(R.color.mistral_orange),
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = when {
                            downloading -> stringResource(
                                R.string.update_downloading,
                                (downloadProgress * 100).toInt()
                            )

                            downloadFailed -> stringResource(R.string.update_download_failed)
                            else -> when (val s = updateState) {
                                is UpdateChecker.UpdateState.Idle ->
                                    stringResource(R.string.settings_check_updates)

                                is UpdateChecker.UpdateState.Checking ->
                                    stringResource(R.string.update_checking)

                                is UpdateChecker.UpdateState.UpToDate ->
                                    stringResource(R.string.update_up_to_date)

                                is UpdateChecker.UpdateState.UpdateAvailable ->
                                    stringResource(R.string.update_available, s.release.tagName)

                                is UpdateChecker.UpdateState.Error ->
                                    stringResource(R.string.update_check_failed)
                            }
                        },
                        style = TextStyle(fontSize = 14.sp, color = Color.White),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(SurfaceColor)
                        .border(
                            1.dp,
                            if (confirmClear) Color(0xFFFF8A65) else BorderColor,
                            RoundedCornerShape(14.dp)
                        )
                        .clickable {
                            if (confirmClear) {
                                confirmClear = false
                                onClearHistory()
                                context.haptic(Haptic.HeavyClick)
                                clearedFlash = true
                            } else {
                                context.haptic(Haptic.Tick)
                                confirmClear = true
                            }
                        }
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = if (clearedFlash) Icons.Filled.Check else Icons.Filled.Delete,
                        contentDescription = null,
                        tint = colorResource(R.color.mistral_orange),
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = stringResource(
                            when {
                                clearedFlash -> R.string.settings_cleared
                                confirmClear -> R.string.settings_clear_confirm
                                else -> R.string.settings_clear_history
                            }
                        ),
                        style = TextStyle(
                            fontSize = 14.sp,
                            color = when {
                                clearedFlash -> colorResource(R.color.mistral_orange)
                                confirmClear -> Color(0xFFFF8A65)
                                else -> Color.White
                            }
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun MiniToggle(checked: Boolean) {
    Box(
        modifier = Modifier
            .width(36.dp)
            .height(20.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(if (checked) colorResource(R.color.mistral_orange) else BorderColor),
        contentAlignment = if (checked) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .padding(horizontal = 2.dp)
                .size(16.dp)
                .clip(CircleShape)
                .background(Color.White)
        )
    }
}

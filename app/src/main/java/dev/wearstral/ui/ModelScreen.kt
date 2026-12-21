package dev.wearstral.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material3.AppScaffold
import androidx.wear.compose.material3.Text
import androidx.wear.compose.material3.TimeText
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.ScalingLazyColumnDefaults
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.foundation.lazy.rememberScalingLazyListState
import dev.wearstral.R
import dev.wearstral.chat.AiModel

// model picker screen (Settings -> Model)

@Composable
fun ModelScreen(
    models: List<AiModel>,
    activeId: String,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val listState = rememberScalingLazyListState()
    AppScaffold(timeText = { TimeText() }, modifier = modifier) {
        ScalingLazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .rotaryScroll(listState),
            contentPadding = PaddingValues(top = 32.dp, start = 24.dp, end = 24.dp, bottom = 44.dp),
            autoCentering = null,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
            scalingParams = ScalingLazyColumnDefaults.scalingParams(edgeAlpha = 1f)
        ) {
            item {
                Text(
                    text = stringResource(R.string.model_title),
                    style = TextStyle(fontSize = 15.sp, color = MutedColor)
                )
            }
            items(models) { model ->
                val active = model.id == activeId
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(SurfaceColor)
                        .border(
                            1.dp,
                            if (active) colorResource(R.color.mistral_orange) else BorderColor,
                            RoundedCornerShape(14.dp)
                        )
                        .clickable {
                            if (!active) {
                                context.haptic(Haptic.Click)
                                onSelect(model.id)
                            }
                        }
                        .padding(horizontal = 14.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = model.name,
                        style = TextStyle(fontSize = 13.sp, color = Color.White)
                    )
                    Text(
                        text = if (active) stringResource(R.string.model_active) else model.tagline,
                        style = TextStyle(
                            fontSize = 11.sp,
                            color = if (active) colorResource(R.color.mistral_orange) else MutedColor
                        )
                    )
                }
            }
        }
    }
}

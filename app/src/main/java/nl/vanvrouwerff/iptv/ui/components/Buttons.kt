
package nl.vanvrouwerff.iptv.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.Icon
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Text
import nl.vanvrouwerff.iptv.ui.theme.FocusStyle
import nl.vanvrouwerff.iptv.ui.theme.IptvPalette
import nl.vanvrouwerff.iptv.ui.theme.tvFocus

enum class ButtonTone {
    Primary,
    Secondary,
    OnMedia,
    Danger,
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun AppButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    iconDescription: String? = null,
    tone: ButtonTone = ButtonTone.Secondary,
    large: Boolean = false,
    enabled: Boolean = true,
) {
    var focused by remember { mutableStateOf(false) }

    val shape = RoundedCornerShape(999.dp)

    val container = when (tone) {
        ButtonTone.Primary -> IptvPalette.AccentStrong
        ButtonTone.Secondary -> IptvPalette.SurfaceElevated
        ButtonTone.OnMedia -> Color(0x40FFFFFF)
        ButtonTone.Danger -> IptvPalette.AccentDeep
    }

    val backgroundColor = when {
        !enabled -> IptvPalette.SurfaceLift
        focused -> Color.White
        else -> container
    }

    val contentColor = when {
        !enabled -> IptvPalette.TextTertiary
        focused -> IptvPalette.BackgroundDeep
        else -> Color.White
    }

    Row(
        modifier = modifier
            .clip(shape)
            .background(backgroundColor)
            .then(
                if (focused) {
                    Modifier.border(2.dp, Color.White, shape)
                } else {
                    Modifier
                }
            )
            .clickable(
                enabled = enabled,
                onClick = onClick
            )
            .onFocusChanged { focused = it.isFocused }
            .tvFocus(focused, shape, FocusStyle.ChipScale)
            .padding(
                horizontal = if (large) 22.dp else 18.dp,
                vertical = if (large) 12.dp else 9.dp,
            ),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = iconDescription,
                modifier = Modifier.size(if (large) 22.dp else 19.dp),
                tint = contentColor,
            )
        }

        Text(
            text = text,
            color = contentColor,
            style = (
                if (large) MaterialTheme.typography.titleMedium
                else MaterialTheme.typography.labelLarge
            ).copy(fontWeight = FontWeight.SemiBold),
            maxLines = 1,
            softWrap = false,
        )
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun AppIconButton(
    icon: ImageVector,
    description: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    tone: ButtonTone = ButtonTone.Secondary,
) {
    var focused by remember { mutableStateOf(false) }

    val backgroundColor = when {
        focused -> Color.White
        tone == ButtonTone.OnMedia -> Color(0x40FFFFFF)
        else -> IptvPalette.SurfaceElevated.copy(alpha = 0.7f)
    }

    val contentColor = if (focused) {
        IptvPalette.BackgroundDeep
    } else {
        Color.White
    }

    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(backgroundColor)
            .then(
                if (focused) {
                    Modifier.border(2.dp, Color.White, CircleShape)
                } else {
                    Modifier
                }
            )
            .clickable(onClick = onClick)
            .onFocusChanged { focused = it.isFocused }
            .tvFocus(focused, CircleShape, 1.1f),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = description,
            modifier = Modifier.size(size * 0.52f),
            tint = contentColor,
        )
    }
}

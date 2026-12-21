package org.sopt.official.mds.components.tab

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import org.sopt.official.mds.theme.SoptTheme

@Immutable
data class MdsTabColors(
    val selected: Color,
    val unselected: Color,
    val disabled: Color,
    val indicator: Color,
    val divider: Color,
)

object MdsTabDefaults {

    @Composable
    fun colors(): MdsTabColors = MdsTabColors(
        selected = SoptTheme.colors.fg.neutral.bold,
        unselected = SoptTheme.colors.fg.neutral.ghost,
        disabled = SoptTheme.colors.fg.neutral.ghostDisabled,
        indicator = SoptTheme.colors.stroke.neutral.inverse,
        divider = SoptTheme.colors.stroke.neutral.ghost
    )

    @Composable
    fun typography(size: MdsTabSize): TextStyle = when (size) {
        MdsTabSize.SMALL -> SoptTheme.typography.heading4
        MdsTabSize.MEDIUM -> SoptTheme.typography.heading3
        MdsTabSize.LARGE -> SoptTheme.typography.heading2
    }
}

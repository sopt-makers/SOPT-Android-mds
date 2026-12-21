package org.sopt.official.mds.components.tab

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class MdsTabItem(
    val text: String,
    val tag: String? = null,
    val enabled: Boolean = true
)

enum class MdsTabVariant {
    HUG,
    FILL
}

enum class MdsTabSize {
    SMALL,
    MEDIUM,
    LARGE
}

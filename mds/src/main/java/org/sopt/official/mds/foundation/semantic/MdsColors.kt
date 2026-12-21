package org.sopt.official.mds.foundation.semantic

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
class MdsColors(
    val bg: MdsBgColors,
    val fg: MdsFgColors,
    val stroke: MdsStrokeColors,
    val deco: MdsDecoColors,
    val isLight: Boolean
)

@Immutable
data class MdsBgColors(
    val neutral: Neutral,
    val brand: Brand,
    val secondary: Secondary,
    val danger: Danger,
    val success: Success,
    val information: Information,
    val dim: Dim,
    val layer: Layer
) {
    data class Neutral(
        val inverse: Color,
        val inverseHover: Color,
        val inversePressed: Color,
        val bold: Color,
        val boldDisabled: Color,
        val default: Color,
        val defaultHover: Color,
        val defaultPressed: Color,
        val defaultDisabled: Color,
        val subtle: Color,
        val subtleHover: Color,
        val subtlePressed: Color,
        val ghost: Color,
        val ghostHover: Color,
        val ghostPressed: Color
    )

    data class Brand(val default: Color, val subtle: Color, val ghost: Color)
    data class Secondary(
        val default: Color,
        val defaultHover: Color,
        val defaultPressed: Color,
        val subtle: Color,
        val ghost: Color
    )

    data class Danger(
        val default: Color,
        val defaultHover: Color,
        val defaultPressed: Color,
        val ghost: Color
    )

    data class Success(val ghost: Color)
    data class Information(val ghost: Color)
    data class Dim(val default: Color)
    data class Layer(
        val basement: Color,
        val basementHover: Color,
        val default: Color,
        val defaultHover: Color
    )
}

@Immutable
data class MdsFgColors(
    val neutral: Neutral,
    val brand: Brand,
    val secondary: Secondary,
    val success: Success,
    val danger: Danger,
    val attention: Attention,
    val information: Information
) {
    data class Neutral(
        val bold: Color, val default: Color, val defaultDisabled: Color,
        val subtle: Color, val ghost: Color, val ghostDisabled: Color,
        val inverse: Color
    )

    data class Brand(val default: Color)
    data class Secondary(val default: Color)
    data class Success(val bold: Color, val default: Color, val subtle: Color)
    data class Danger(val bold: Color, val default: Color, val subtle: Color)
    data class Attention(val bold: Color, val default: Color, val subtle: Color)
    data class Information(val default: Color, val subtle: Color)
}

@Immutable
data class MdsStrokeColors(
    val neutral: Neutral,
    val brand: Brand,
    val secondary: Secondary,
    val information: Information,
    val danger: Danger
) {
    data class Neutral(
        val default: Color, val defaultFocused: Color, val defaultDisabled: Color,
        val inverse: Color, val subtle: Color, val ghost: Color
    )

    data class Brand(val default: Color, val subtle: Color)
    data class Secondary(val default: Color, val subtle: Color)
    data class Information(val subtle: Color)
    data class Danger(val default: Color)
}

@Immutable
data class MdsDecoColors(
    val pink: Pink,
    val purple: Purple,
    val mint: Mint
) {
    data class Pink(val pink100: Color, val pink200: Color, val pink300: Color)
    data class Purple(val purple100: Color, val purple200: Color, val purple300: Color)
    data class Mint(val mint100: Color, val mint200: Color, val mint300: Color)
}

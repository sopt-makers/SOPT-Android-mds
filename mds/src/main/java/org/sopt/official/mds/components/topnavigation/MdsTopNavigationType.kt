package org.sopt.official.mds.components.topnavigation

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Composable

/**
 * TopNavigation의 중앙 영역 타입
 */
sealed interface MdsTopNavigationTitleSlotType {
    data class Title(
        val title: String
    ) : MdsTopNavigationTitleSlotType

    data object Logo : MdsTopNavigationTitleSlotType

    class Custom(
        val content: @Composable () -> Unit,
    ) : MdsTopNavigationTitleSlotType
}

/**
 * TopNavigation 우측 버튼 타입
 */
enum class MdsTopNavigationButtonType {
    TEXT,
    ACTION,
}

/**
 * 우측 버튼 정보
 */
data class MdsTopNavigationButton(
    val type: MdsTopNavigationButtonType,
    val text: String,
    val onClick: () -> Unit,
)

/**
 * 우측 아이콘 정보
 */
data class MdsTopNavigationIcon(
    @param:DrawableRes val icon: Int,
    val onClick: () -> Unit,
)

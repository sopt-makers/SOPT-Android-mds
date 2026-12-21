package org.sopt.official.mds.components.topnavigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.sopt.official.mds.R
import org.sopt.official.mds.components.button.MdsActionButton
import org.sopt.official.mds.components.button.MdsActionButtonSize
import org.sopt.official.mds.components.button.MdsActionButtonType
import org.sopt.official.mds.components.button.MdsTextButton
import org.sopt.official.mds.components.button.MdsTextButtonSize
import org.sopt.official.mds.components.button.MdsTextButtonType
import org.sopt.official.mds.theme.SoptTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MdsTopNavigation(
    modifier: Modifier = Modifier,
    showLeftIcon: Boolean = true,
    onLeftIconClick: () -> Unit = {},
    showTitle: Boolean = true,
    titleSlot: MdsTopNavigationTitleSlotType = MdsTopNavigationTitleSlotType.Title(""),
    rightIcons: List<MdsTopNavigationIcon>? = null,
    rightButton: MdsTopNavigationButton? = null,
) {
    require(rightIcons.orEmpty().size <= 3) { "우측 아이콘은 최대 3개까지 사용할 수 있습니다." }

    TopAppBar(
        modifier = modifier.padding(horizontal = 12.dp),
        navigationIcon = {
            if (showLeftIcon) {
                IconButton(
                    onClick = onLeftIconClick,
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_chevron_left_outlined),
                        contentDescription = null,
                        tint = SoptTheme.colors.fg.neutral.bold,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        },
        title = {
            if (showTitle) {
                when (titleSlot) {
                    is MdsTopNavigationTitleSlotType.Title -> {
                        Text(
                            text = titleSlot.title,
                            style = SoptTheme.typography.title4,
                            color = SoptTheme.colors.fg.neutral.bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }

                    is MdsTopNavigationTitleSlotType.Logo -> {
                        Image(
                            painter = painterResource(id = R.drawable.mds_img_sopt_logo),
                            contentDescription = null,
                            modifier = Modifier.height(40.dp)
                        )
                    }

                    is MdsTopNavigationTitleSlotType.Custom -> {
                        titleSlot.content()
                    }
                }
            }
        },
        actions = {
            // 최대 3개의 아이콘 표시
            rightIcons?.forEach { item ->
                IconButton(
                    onClick = item.onClick,
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(item.icon),
                        contentDescription = null,
                        tint = SoptTheme.colors.fg.neutral.bold,
                        modifier = Modifier
                            .size(24.dp)
                    )
                }
            }

            rightButton?.let { button ->
                when (button.type) {
                    MdsTopNavigationButtonType.TEXT -> {
                        MdsTextButton(
                            text = button.text,
                            type = MdsTextButtonType.EMPHASIS,
                            size = MdsTextButtonSize.MEDIUM,
                            showSuffix = false,
                            onClick = button.onClick,
                        )
                    }

                    MdsTopNavigationButtonType.ACTION -> {
                        MdsActionButton(
                            text = button.text,
                            type = MdsActionButtonType.PRIMARY,
                            size = MdsActionButtonSize.SMALL,
                            onClick = button.onClick,
                        )
                    }
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = SoptTheme.colors.bg.layer.basement,
            navigationIconContentColor = SoptTheme.colors.fg.neutral.bold,
            titleContentColor = SoptTheme.colors.fg.neutral.bold,
            actionIconContentColor = SoptTheme.colors.fg.neutral.bold
        )
    )
}

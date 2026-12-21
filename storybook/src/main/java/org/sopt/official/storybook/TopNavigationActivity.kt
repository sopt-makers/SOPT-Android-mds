package org.sopt.official.storybook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.sopt.official.mds.R
import org.sopt.official.mds.components.button.MdsActionButton
import org.sopt.official.mds.components.button.MdsActionButtonSize
import org.sopt.official.mds.components.button.MdsActionButtonType
import org.sopt.official.mds.components.control.radio.MdsRadio
import org.sopt.official.mds.components.control.radio.MdsRadioSize
import org.sopt.official.mds.components.control.toggle.MdsToggle
import org.sopt.official.mds.components.control.toggle.MdsToggleSize
import org.sopt.official.mds.components.topnavigation.MdsTopNavigation
import org.sopt.official.mds.components.topnavigation.MdsTopNavigationButton
import org.sopt.official.mds.components.topnavigation.MdsTopNavigationButtonType
import org.sopt.official.mds.components.topnavigation.MdsTopNavigationIcon
import org.sopt.official.mds.components.topnavigation.MdsTopNavigationTitleSlotType
import org.sopt.official.mds.theme.SoptTheme

class TopNavigationActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SoptTheme {
                MdsTopNavigationScreen(
                    onLeftIconClick = {
                        this.finish()
                    }
                )
            }
        }
    }
}

@Composable
private fun MdsTopNavigationScreen(
    onLeftIconClick: () -> Unit = {},
) {
    val rightIconList = listOf(
        MdsTopNavigationIcon(
            icon = R.drawable.ic_heart_filled,
            onClick = onLeftIconClick,
        ),
        MdsTopNavigationIcon(
            icon = R.drawable.ic_pin_filled,
            onClick = onLeftIconClick,
        ),
        MdsTopNavigationIcon(
            icon = R.drawable.ic_bell_filled,
            onClick = onLeftIconClick,
        )
    )

    var showLeftIcon by remember { mutableStateOf(true) }
    var showTitle by remember { mutableStateOf(true) }
    var showIcons by remember { mutableIntStateOf(0) }
    var showRightButton by remember { mutableStateOf(true) }
    var rightButtonType by remember { mutableStateOf(MdsTopNavigationButtonType.TEXT) }

    Scaffold(
        containerColor = SoptTheme.colors.bg.layer.basement,
        topBar = {
            MdsTopNavigation(
                showLeftIcon = showLeftIcon,
                onLeftIconClick = onLeftIconClick,

                // Title
                showTitle = true,
                titleSlot = if (!showTitle) MdsTopNavigationTitleSlotType.Title("Top Navigation") else MdsTopNavigationTitleSlotType.Logo,

                // Right Icons (최대 3개)
                rightIcons = rightIconList.take(showIcons),

                // Right Button
                rightButton = if (showRightButton) {
                    when (rightButtonType) {
                        MdsTopNavigationButtonType.TEXT -> MdsTopNavigationButton(
                            type = MdsTopNavigationButtonType.TEXT,
                            text = "Button",
                            onClick = onLeftIconClick,
                        )

                        MdsTopNavigationButtonType.ACTION ->
                            MdsTopNavigationButton(
                                type = MdsTopNavigationButtonType.ACTION,
                                text = "Button",
                                onClick = onLeftIconClick,
                            )
                    }
                } else null,
            )
        },
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Column(
            Modifier
                .padding(it)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "show leftIcon",
                    style = SoptTheme.typography.body1,
                    color = SoptTheme.colors.fg.neutral.default
                )

                MdsToggle(
                    selected = showLeftIcon,
                    size = MdsToggleSize.SMALL,
                ) { showLeftIcon = !showLeftIcon }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "show title / logo",
                    style = SoptTheme.typography.body1,
                    color = SoptTheme.colors.fg.neutral.default
                )

                MdsToggle(
                    selected = showTitle,
                    size = MdsToggleSize.SMALL,
                ) { showTitle = !showTitle }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "show icons",
                    style = SoptTheme.typography.body1,
                    color = SoptTheme.colors.fg.neutral.default
                )

                MdsActionButton(
                    text = "-",
                    type = MdsActionButtonType.PRIMARY,
                    size = MdsActionButtonSize.XSMALL
                ) {
                    if (showIcons > 0) {
                        showIcons--
                    }
                }

                MdsActionButton(
                    text = "+",
                    type = MdsActionButtonType.PRIMARY,
                    size = MdsActionButtonSize.XSMALL
                ) {
                    if (showIcons < 3) {
                        showIcons++
                    }
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "show right button",
                    style = SoptTheme.typography.body1,
                    color = SoptTheme.colors.fg.neutral.default
                )

                MdsToggle(
                    selected = showRightButton,
                    size = MdsToggleSize.SMALL,
                ) { showRightButton = !showRightButton }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                MdsRadio(
                    text = "text button",
                    selected = rightButtonType == MdsTopNavigationButtonType.TEXT,
                    size = MdsRadioSize.SMALL,
                    enabled = showRightButton
                ) {
                    rightButtonType = MdsTopNavigationButtonType.TEXT
                }

                MdsRadio(
                    text = "action button",
                    selected = rightButtonType == MdsTopNavigationButtonType.ACTION,
                    size = MdsRadioSize.SMALL,
                    enabled = showRightButton
                ) {
                    rightButtonType = MdsTopNavigationButtonType.ACTION
                }
            }
        }
    }
}

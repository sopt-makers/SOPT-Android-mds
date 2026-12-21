package org.sopt.official.storybook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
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
import org.sopt.official.mds.components.control.radio.MdsRadio
import org.sopt.official.mds.components.control.radio.MdsRadioSize
import org.sopt.official.mds.components.control.toggle.MdsToggle
import org.sopt.official.mds.components.control.toggle.MdsToggleSize
import org.sopt.official.mds.components.tab.MdsTab
import org.sopt.official.mds.components.tab.MdsTabItem
import org.sopt.official.mds.components.tab.MdsTabSize
import org.sopt.official.mds.components.tab.MdsTabVariant
import org.sopt.official.mds.theme.SoptTheme

class TabActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SoptTheme {
                MdsTabCatalogScreen()
            }
        }
    }
}

@Composable
fun MdsTabCatalogScreen(
    modifier: Modifier = Modifier,
) {
    var selectedSize by remember {
        mutableStateOf(MdsTabSize.MEDIUM)
    }
    var showIndicator by remember {
        mutableStateOf(true)
    }

    var hugSelectedIndex by remember {
        mutableIntStateOf(0)
    }
    var fillSelectedIndex by remember {
        mutableIntStateOf(0)
    }

    val hugItems = remember {
        listOf(
            MdsTabItem(
                text = "홈",
                tag = "NEW",
                enabled = true,
            ),
            MdsTabItem(
                text = "전체 모임",
                enabled = true,
            ),
            MdsTabItem(
                text = "내 모임",
                enabled = true,
            ),
            MdsTabItem(
                text = "금지 모임",
                enabled = false,
            ),
            MdsTabItem(
                text = "그냥 모임",
                enabled = true,
            ),
            MdsTabItem(
                text = "이런 모임",
                enabled = true,
            ),
            MdsTabItem(
                text = "저런 모임",
                enabled = true,
            ),
            MdsTabItem(
                text = "무슨 모임",
                enabled = true,
            ),
        )
    }


    val fillItems = remember {
        listOf(
            MdsTabItem(
                text = "홈",
                tag = "NEW",
                enabled = true,
            ),
            MdsTabItem(
                text = "전체 모임",
                enabled = true,
            ),
            MdsTabItem(
                text = "내 모임",
                enabled = false,
            )
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(SoptTheme.colors.bg.layer.basement)
            .verticalScroll(rememberScrollState())
            .padding(vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        // Size selector
        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "Tabs",
                style = SoptTheme.typography.title1,
                color = SoptTheme.colors.fg.neutral.bold,
                modifier = Modifier
                    .padding(vertical = 20.dp)
            )

            Text(
                text = "Size",
                style = SoptTheme.typography.title4,
                color = SoptTheme.colors.fg.neutral.bold,
            )

            MdsTabSize.entries.forEach { size ->
                MdsRadio(
                    text = size.name,
                    selected = selectedSize == size,
                    size = MdsRadioSize.SMALL,
                    onClick = {
                        selectedSize = size
                    },
                )
            }

            HorizontalDivider()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Divider",
                    style = SoptTheme.typography.title4,
                    color = SoptTheme.colors.fg.neutral.bold,
                )

                MdsToggle(
                    selected = showIndicator,
                    size = MdsToggleSize.SMALL,
                    onClick = { selected ->
                        showIndicator = selected
                    },
                )
            }
        }

        // HUG / Scrollable
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "Hug · Scrollable",
                style = SoptTheme.typography.body1,
                color = SoptTheme.colors.fg.neutral.bold,
                modifier = Modifier.padding(horizontal = 20.dp),
            )

            MdsTab(
                items = hugItems,
                selectedIndex = hugSelectedIndex,
                variant = MdsTabVariant.HUG,
                size = selectedSize,
                onTabSelected = { index ->
                    hugSelectedIndex = index
                },
                showDivider = showIndicator,
            )
        }

        // FILL / Fixed
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "Fill · Fixed",
                style = SoptTheme.typography.body1,
                color = SoptTheme.colors.fg.neutral.bold,
                modifier = Modifier.padding(horizontal = 20.dp),
            )

            MdsTab(
                items = fillItems,
                selectedIndex = fillSelectedIndex,
                variant = MdsTabVariant.FILL,
                size = selectedSize,
                onTabSelected = { index ->
                    fillSelectedIndex = index
                },
                showDivider = showIndicator,
            )
        }
    }
}

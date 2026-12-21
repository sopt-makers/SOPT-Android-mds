package org.sopt.official.mds.components.tab

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import org.sopt.official.mds.components.tag.MdsTag
import org.sopt.official.mds.components.tag.MdsTagEmphasis
import org.sopt.official.mds.components.tag.MdsTagShape
import org.sopt.official.mds.components.tag.MdsTagSize
import org.sopt.official.mds.components.tag.MdsTagType

@Composable
fun MdsTab(
    items: List<MdsTabItem>,
    selectedIndex: Int,
    variant: MdsTabVariant,
    size: MdsTabSize,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    showDivider: Boolean = true,
) {
    require(items.isNotEmpty()) { "Tab 항목은 비어 있을 수 없습니다." }
    require(selectedIndex in items.indices) { "selectedIndex는 items의 유효한 인덱스 범위 내에 있어야 합니다." }

    val colors = MdsTabDefaults.colors()
    val typography = MdsTabDefaults.typography(size)

    Box(
        contentAlignment = Alignment.BottomStart,
        modifier = modifier.fillMaxWidth()
    ) {
        if (showDivider) {
            HorizontalDivider(
                thickness = 2.dp,
                color = colors.divider
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .selectableGroup()
                .then(
                    if (variant == MdsTabVariant.HUG) {
                        Modifier.horizontalScroll(rememberScrollState())
                    } else {
                        Modifier
                    }
                ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            items.forEachIndexed { index, item ->
                MdsTabItemCell(
                    item = item,
                    selected = index == selectedIndex,
                    colors = colors,
                    typography = typography,
                    onClick = { onTabSelected(index) },
                    modifier = Modifier.then(
                        if (variant == MdsTabVariant.HUG) {
                            Modifier.width(IntrinsicSize.Max)
                        } else {
                            Modifier.weight(1f)
                        }
                    )
                )
            }
        }
    }
}

@Composable
private fun MdsTabItemCell(
    item: MdsTabItem,
    selected: Boolean,
    colors: MdsTabColors,
    typography: TextStyle,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .selectable(
                selected = selected,
                enabled = item.enabled,
                role = Role.Tab,
                onClick = onClick
            )
            .padding(horizontal = 10.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 6.dp)
        ) {
            Text(
                text = item.text,
                color = when {
                    !item.enabled -> colors.disabled
                    selected -> colors.selected
                    else -> colors.unselected
                },
                style = typography,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            item.tag?.let {
                MdsTag(
                    text = it,
                    type = MdsTagType.PRIMARY,
                    size = MdsTagSize.SMALL,
                    shape = MdsTagShape.PILL,
                    emphasis = MdsTagEmphasis.SUBTLE
                )
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp)
                .background(if (selected) colors.indicator else Color.Transparent)
        )
    }
}

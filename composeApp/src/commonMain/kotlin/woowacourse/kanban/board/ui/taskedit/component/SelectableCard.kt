package woowacourse.kanban.board.ui.taskedit.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import woowacourse.kanban.board.ui.shared.SelectedCardBackground
import woowacourse.kanban.board.ui.shared.SelectedCardBorder
import woowacourse.kanban.board.ui.shared.UnselectedCardBackground
import woowacourse.kanban.board.ui.shared.UnselectedCardBorder

@Composable
fun SelectableCard(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(size = 10.dp),
    content: @Composable () -> Unit,
) {
    val borderColor = if(selected) Color.SelectedCardBorder else Color.UnselectedCardBorder
    val backGroundColor = if(selected) Color.SelectedCardBackground else Color.UnselectedCardBackground

    Box(
        modifier = modifier
            .clip(shape)
            .background(backGroundColor)
            .border(
                width = 2.dp,
                color = borderColor,
                shape = shape
            )
            .selectable(
                selected = selected,
                onClick = onClick,
            ),
        ) {
        content()
    }
}

@Preview(showBackground = true)
@Composable
private fun SelectableCardPreview() {
    var isSelected by remember { mutableStateOf(true) }
    Row (
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SelectableCard(
            selected = isSelected,
            onClick = { isSelected = !isSelected },
        ) {
            Text(
                text = if (isSelected) "선택된 카드" else "미선택 카드 ",
                modifier = Modifier.padding(16.dp)
            )
        }

        SelectableCard(
            selected = false,
            onClick = {},
        ) {
            Text(
                text = "미선택 상태 카드",
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

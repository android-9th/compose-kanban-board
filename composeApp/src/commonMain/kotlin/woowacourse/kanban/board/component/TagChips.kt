package woowacourse.kanban.board.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun TagChips(
    tags: List<String>,
    modifier: Modifier = Modifier,
    maxTagCount: Int = 5,
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        tags.take(maxTagCount)
            .forEach { tag ->
                TagChip(tag = tag)
            }
    }
}

@Preview(widthDp = 200)
@Composable
private fun TagChipsPreview() {
    TagChips(
        tags = listOf("첫번째", "두번재", "세번째", "네번째", "다섯번째"),
    )
}

@Preview(widthDp = 200)
@Composable
private fun MaxCountOverTagChipsPreview() {
    TagChips(
        tags = listOf("첫번째", "두번재", "세번째", "네번째", "다섯번째", "여섯번째"),
        maxTagCount = 3,
    )
}

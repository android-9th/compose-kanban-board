package woowacourse.kanban.board.ui.shared

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class KanbanButtonStyle {
    Filled,
    OnlyText,
}

private val KanbanButtonShape = RoundedCornerShape(10.dp)

@Composable
fun KanbanButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: KanbanButtonStyle = KanbanButtonStyle.Filled,
    enabled: Boolean = true,
) {
    val backgroundColor = when (style) {
        KanbanButtonStyle.Filled -> if (enabled) Color.KanbanButtonActive else Color.KanbanButtonInactive
        KanbanButtonStyle.OnlyText -> Color.Transparent
    }
    val contentColor = when (style) {
        KanbanButtonStyle.Filled -> Color.White
        KanbanButtonStyle.OnlyText -> Color.TextSecondary
    }

    Box(
        modifier = modifier
            .height(44.dp)
            .clip(KanbanButtonShape)
            .background(backgroundColor)
            .clickable(
                enabled = enabled,
                onClick = onClick,
            )
            .padding(horizontal = 20.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            color = contentColor,
            fontSize = 16.sp,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun KanbanButtonPreview() {
    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        KanbanButton(
            text = "취소",
            onClick = {},
            style = KanbanButtonStyle.OnlyText,
        )
        KanbanButton(
            text = "생성",
            onClick = {},
        )
        KanbanButton(
            text = "생성",
            onClick = {},
            enabled = false,
        )
    }
}
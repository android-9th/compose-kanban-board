package woowacourse.kanban.board.ui.component.card

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AssigneeInfo(
    assignee: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Default.AccountCircle,
            contentDescription = "담당자 프로필 이미지",
            tint = Color(0xFF838383),
        )

        Text(
            text = assignee,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            color = Color(0xFF364153),
        )
    }
}

@Preview
@Composable
private fun AssigneeInfoPreview() {
    AssigneeInfo(assignee = "정찬")
}

@Preview(widthDp = 100)
@Composable
private fun OverflowAssigneeInfoPreview() {
    AssigneeInfo(assignee = "정찬정찬정찬정찬정찬정찬정찬정찬정찬정찬정찬정찬정찬정찬정찬정찬")
}

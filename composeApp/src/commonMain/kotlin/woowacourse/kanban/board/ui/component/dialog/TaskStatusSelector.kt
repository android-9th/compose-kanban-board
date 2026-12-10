package woowacourse.kanban.board.ui.component.dialog

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import woowacourse.kanban.board.model.TaskStatus
import woowacourse.kanban.board.model.TaskStatus.TODO

@Composable
fun TaskStatusSelector(
    selectedStatus: TaskStatus,
    onClick: (TaskStatus) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        TaskStatus.entries.forEach { status ->
            TaskStatusOption(
                text = status.toUiString(),
                selected = selectedStatus == status,
                onClick = { onClick(status) },
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun TaskStatusOption(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(if (selected) Color(0xFFEFF6FF) else Color.White)
            .clickable(onClick = onClick)
            .border(
                width = 2.dp,
                shape = RoundedCornerShape(10.dp),
                color = if (selected) Color(0xFF1447E6) else Color(0xFFE5E7EB),
            ),
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = if (selected) Color(0xFF1447E6) else Color.Black,
            modifier = Modifier
                .padding(vertical = 14.dp)
                .align(Alignment.Center),
        )
    }
}

private fun TaskStatus.toUiString(): String =
    when (this) {
        TODO -> return "To Do"
        TaskStatus.IN_PROGRESS -> "In Progress"
        TaskStatus.DONE -> "Done"
    }

@Preview
@Composable
private fun TaskStatusOptionPreview() {
    Row {
        TaskStatusOption(
            text = TODO.toUiString(),
            selected = true,
            onClick = { },
            modifier = Modifier.width(200.dp),
        )

        Spacer(modifier = Modifier.width(10.dp))

        TaskStatusOption(
            text = TODO.toUiString(),
            selected = false,
            onClick = { },
            modifier = Modifier.width(200.dp),
        )
    }
}

@Preview(widthDp = 700)
@Composable
private fun TaskStatusSelectorPreview() {
    var selectedStatus by remember { mutableStateOf(TODO) }

    TaskStatusSelector(
        selectedStatus = selectedStatus,
        onClick = { selectedStatus = it },
    )
}

package woowacourse.kanban.board.ui.taskedit.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import woowacourse.kanban.board.domain.TaskStatus
import woowacourse.kanban.board.ui.shared.SelectedCardText
import woowacourse.kanban.board.ui.shared.UnSelectedCardText

@Composable
fun TaskStatusSelector(
    label: String,
    value: TaskStatus,
    onValueChange: (TaskStatus) -> Unit,
    required: Boolean,
    helperText: String?,
    modifier: Modifier = Modifier,
) {
    CommonField(
        label = label,
        required = required,
        helperText = helperText,
        modifier = modifier,
        errorText = null
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .selectableGroup(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            TaskStatus.entries.forEach { status ->
                val isSelected = status == value
                SelectableCard(
                    selected = isSelected,
                    onClick = { onValueChange(status) },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = status.label,
                            color = if (isSelected) Color.SelectedCardText else Color.UnSelectedCardText,
                        )
                    }
                }
            }
        }
    }
}

private val TaskStatus.label: String
    get() = when (this) {
        TaskStatus.TODO -> "To Do"
        TaskStatus.IN_PROGRESS -> "In Progress"
        TaskStatus.DONE -> "Done"
    }

@Preview
@Composable
private fun TaskStatusSelectorPreview() {
    TaskStatusSelector(
        label = "상태",
        value = TaskStatus.TODO,
        onValueChange = {},
        required = true,
        helperText = null,
    )
}

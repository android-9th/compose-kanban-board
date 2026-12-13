package woowacourse.kanban.board.ui.taskedit.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import woowacourse.kanban.board.domain.TaskAssignee
import woowacourse.kanban.board.ui.shared.ProfileIcon
import woowacourse.kanban.board.ui.shared.SelectedCardText
import woowacourse.kanban.board.ui.shared.TextPrimary
import woowacourse.kanban.board.ui.shared.UnSelectedCardText

private const val COLUMN_COUNT = 3

@Composable
fun TaskAssigneeSelector(
    label: String,
    options: List<TaskAssignee>,
    value: TaskAssignee?,
    onValueChange: (TaskAssignee) -> Unit,
    required: Boolean ,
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
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .selectableGroup(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            options.chunked(COLUMN_COUNT).forEach { options ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    options.forEach { assignee ->
                        AssigneeCard(
                            assignee = assignee,
                            selected = assignee == value,
                            onClick = { onValueChange(assignee) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                    repeat(COLUMN_COUNT - options.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun AssigneeCard(
    assignee: TaskAssignee,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SelectableCard(
        selected = selected,
        onClick = onClick,
        modifier = modifier.height(52.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            ProfileIcon(modifier = Modifier.size(24.dp))
            Text(
                text = assignee.value,
                color = Color.TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Preview
@Composable
private fun TaskAssigneeSelectorPreview() {

    TaskAssigneeSelector(
        label = "담당자",
        options = listOf(
            TaskAssignee("티원1"),
            TaskAssignee("티원2"),
            TaskAssignee("티원3"),
            TaskAssignee("티원4"),
            TaskAssignee("티원5"),
            ),
        value = TaskAssignee("티원1"),
        onValueChange = {},
        helperText = null,
        required = true,
    )
}

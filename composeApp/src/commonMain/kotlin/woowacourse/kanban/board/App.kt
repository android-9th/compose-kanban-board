package woowacourse.kanban.board

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.retain.retain
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import woowacourse.kanban.board.domain.TaskAssignee
import woowacourse.kanban.board.ui.taskedit.TaskEditDialogStateHolder
import woowacourse.kanban.board.ui.taskedit.TaskEditDialog

@Composable
@Preview
fun App() {
    MaterialTheme {
        val stateHolder = retain {
            TaskEditDialogStateHolder(
                assigneeOptions = listOf(TaskAssignee("다이노"), TaskAssignee("티원"), TaskAssignee("젠지")),
            )
        }

        TaskEditDialog(
            uiState = stateHolder.uiState,
            onTitleChange = stateHolder::updateTitle,
            onDescriptionChange = stateHolder::updateDescription,
            onTagsChange = stateHolder::updateTags,
            onStatusChange = stateHolder::updateStatus,
            onAssigneeChange = stateHolder::updateAssignee,
            onDismiss = {},
            onConfirm = { stateHolder.submit() },
            modifier = Modifier
                .height(818.dp)
                .width(672.dp),
        )
    }
}

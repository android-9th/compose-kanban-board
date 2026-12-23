package woowacourse.kanban.board.ui.taskedit.component

import woowacourse.kanban.board.domain.TaskAssignee
import woowacourse.kanban.board.domain.TaskStatus
import woowacourse.kanban.board.ui.taskedit.TaskEditErrorMessage

data class TaskEditUiState(
    val title: String,
    val description: String,
    val tags: String,
    val status: TaskStatus,
    val assignee: TaskAssignee?,
    val assigneeOptions: List<TaskAssignee>,
    val titleErrorMessage: TaskEditErrorMessage?,
    val tagsErrorMessage: TaskEditErrorMessage?,
) {
    val isSubmitEnabled: Boolean
        get() = titleErrorMessage == null && tagsErrorMessage == null
}
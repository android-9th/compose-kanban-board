package woowacourse.kanban.board.ui.taskedit

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import woowacourse.kanban.board.domain.Tag
import woowacourse.kanban.board.domain.TagException
import woowacourse.kanban.board.domain.Task
import woowacourse.kanban.board.domain.TaskAssignee
import woowacourse.kanban.board.domain.TaskDescription
import woowacourse.kanban.board.domain.TaskStatus
import woowacourse.kanban.board.domain.TaskTitle
import woowacourse.kanban.board.domain.TaskTitleException
import woowacourse.kanban.board.ui.taskedit.component.TaskEditUiState

class TaskEditDialogStateHolder(
    assigneeOptions: List<TaskAssignee>,
) {
    var uiState by mutableStateOf(
        TaskEditUiState(
            title = "",
            description = "",
            tags = "",
            status = TaskStatus.TODO,
            assignee = assigneeOptions.firstOrNull(),
            assigneeOptions = assigneeOptions,
            titleErrorMessage = null,
            tagsErrorMessage = null,
        ),
    )
        private set

    fun updateTitle(title: String) {
        uiState = uiState.copy(title = title, titleErrorMessage = title.toTitleErrorMessage())
    }

    fun updateDescription(description: String) {
        uiState = uiState.copy(description = description)
    }

    fun updateTags(tags: String) {
        uiState = uiState.copy(tags = tags, tagsErrorMessage = tags.toTagsErrorMessage())
    }

    fun updateStatus(status: TaskStatus) {
        uiState = uiState.copy(status = status)
    }

    fun updateAssignee(assignee: TaskAssignee) {
        uiState = uiState.copy(assignee = assignee)
    }

    fun submit(): Task? {
        val titleErrorMessage = uiState.title.toTitleErrorMessage()
        val tagsErrorMessage = uiState.tags.toTagsErrorMessage()
        uiState = uiState.copy(titleErrorMessage = titleErrorMessage, tagsErrorMessage = tagsErrorMessage)

        if (titleErrorMessage != null || tagsErrorMessage != null) return null
        val assignee = uiState.assignee ?: return null

        return Task(
            title = TaskTitle(uiState.title),
            description = uiState.description.toTaskDescription(),
            tags = uiState.tags.toTagItems().map(::Tag),
            assignee = assignee,
        )
    }

    private fun String.toTaskDescription(): TaskDescription? =
        if (isBlank()) null else TaskDescription(this)

    private fun String.toTagItems(): List<String> =
        if (isBlank()) emptyList() else split(",")

    private fun String.toTitleErrorMessage(): TaskEditErrorMessage? =
        try {
            TaskTitle(this)
            null
        } catch (e: TaskTitleException) {
            e.toTaskEditErrorMessage()
        }

    private fun String.toTagsErrorMessage(): TaskEditErrorMessage? =
        try {
            Task.validateTagCount(toTagItems().map(::Tag).size)
            null
        } catch (e: TagException) {
            e.toTaskEditErrorMessage()
        }
}
package woowacourse.kanban.board.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import woowacourse.kanban.board.TaskStatus

class NewTaskStateHolder(
    title: String,
    description: String,
    rawTags: String,
    taskStatus: TaskStatus,
    val usernames: List<String>,
    username: String,
) {
    var title by mutableStateOf(title)
        private set
    var description by mutableStateOf(description)
        private set
    var rawTags by mutableStateOf(rawTags)
        private set
    var taskStatus by mutableStateOf(taskStatus)
        private set
    var username by mutableStateOf(username)
        private set

    var titleError: String? = null
    var tagError: String? = null

    val canCreate: Boolean
        get() = titleError == null && tagError == null

    fun onTitleChange(title: String) {
        titleError = if (title != this.title && title.isBlank()) {
            "제목을 입력해주세요."
        } else {
            null
        }
        this.title = title
    }

    fun onDescriptionChange(description: String) {
        this.description = description
    }

    fun onTagsChange(rawTags: String) {
        val parsedTags = rawTags.split(",").map { it.trim() }
        tagError = when {
            rawTags == this.rawTags -> null
            rawTags.isEmpty() -> null
            parsedTags.any { it.isBlank() } -> "태그 형식이 올바르지 않습니다."
            parsedTags.distinct().size > 5 || parsedTags.any { it.length > 5 } -> "태그는 5자 이내로 5개까지만 등록할 수 있습니다."
            else -> null
        }
        this.rawTags = rawTags
    }

    fun onTaskStatusChange(taskStatus: TaskStatus) {
        this.taskStatus = taskStatus
    }

    fun onUsernameChange(username: String) {
        if (!usernames.contains(username)) return
        this.username = username
    }

    fun onCreateTask() {
        TODO("다음 미션에서 구현")
    }

    fun onCancel() {
        TODO("다음 미션에서 구현")
    }
}

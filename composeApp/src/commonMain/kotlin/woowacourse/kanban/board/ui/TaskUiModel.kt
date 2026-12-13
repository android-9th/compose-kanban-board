package woowacourse.kanban.board.ui

import woowacourse.kanban.board.Task

data class TaskUiModel(val title: String, val description: String?, val tags: List<String>, val username: String)

fun Task.toUiModel(): TaskUiModel {
    return TaskUiModel(
        title = title,
        description = description,
        tags = tags.take(MAX_TAG_COUNT).map {
            it.take(MAX_TAG_LENGTH)
        },
        username = username,
    )
}

private const val MAX_TAG_COUNT = 5
private const val MAX_TAG_LENGTH = 5

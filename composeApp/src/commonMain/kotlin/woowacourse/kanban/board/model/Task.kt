package woowacourse.kanban.board.model

data class Task(
    val title: Title,
    val description: String?,
    val assignee: Assignee,
    val tags: Tags,
)

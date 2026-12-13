package woowacourse.kanban.board

enum class TaskStatus {
    TODO,
    IN_PROGRESS,
    DONE,
}

fun TaskStatus.toUiText(): String {
    return when (this) {
        TaskStatus.TODO -> "To Do"
        TaskStatus.IN_PROGRESS -> "In Progress"
        TaskStatus.DONE -> "Done"
    }
}

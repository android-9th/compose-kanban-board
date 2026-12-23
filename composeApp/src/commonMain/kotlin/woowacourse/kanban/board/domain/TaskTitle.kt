package woowacourse.kanban.board.domain

@JvmInline
value class TaskTitle(val value: String) {
    init {
        if (value.isBlank()) throw TaskTitleException.Blank()
    }
}

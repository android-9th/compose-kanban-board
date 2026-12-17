package woowacourse.kanban.board.domain

class Task(
    val title: TaskTitle,
    val description: TaskDescription?,
    val tags: List<Tag>,
    val assignee: TaskAssignee,
) {
    init {
        validateTagCount(tags.size)
    }

    companion object {
        const val MAX_TAG_COUNT = 5

        fun validateTagCount(count: Int) {
            if (count > MAX_TAG_COUNT) throw TagException.TooMany()
        }
    }
}
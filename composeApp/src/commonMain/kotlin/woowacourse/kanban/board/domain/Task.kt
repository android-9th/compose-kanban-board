package woowacourse.kanban.board.domain

class Task(
    val title: TaskTitle,
    val description: TaskDescription? = null,
    val tags: List<Tag> = emptyList(),
    val assignee: TaskAssignee,
) {
    init {
        require(tags.size <= MAX_TAG_COUNT) { "업무 태그는 최대 ${MAX_TAG_COUNT}개 까지입니다." }
    }
    companion object {
        const val MAX_TAG_COUNT = 5
    }
}
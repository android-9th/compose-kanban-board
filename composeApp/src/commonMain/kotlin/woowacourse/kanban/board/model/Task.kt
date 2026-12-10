package woowacourse.kanban.board.model

data class Task(
    val title: String,
    val description: String?,
    val assignee: String,
    val tags: List<String> = emptyList(),
) {
    init {
        require(title.isNotBlank()) { "제목은 비어있을 수 없습니다." }
        require(assignee.isNotBlank()) { "담당자의 이름은 비어있을 수 없습니다." }
        require(tags.all { it.isNotBlank() }) { "태그는 공백이거나 비어있을 수 없습니다." }
        require(tags.all { it.length <= MAX_TAG_LENGTH }) { "태그는 $MAX_TAG_LENGTH 자 이하여야 합니다." }
        require(tags.size <= MAX_TAG_SIZE) { "태그는 최대 ${MAX_TAG_SIZE}개까지 지정할 수 있습니다." }
    }

    companion object {
        const val MAX_TAG_LENGTH = 5
        const val MAX_TAG_SIZE = 5

        fun isValidTitle(title: String): Boolean = title.isNotBlank()

        fun isValidTags(tags: List<String>): Boolean = tags.size <= MAX_TAG_SIZE

        fun isValidTag(tag: String): Boolean = tag.isNotBlank() && tag.length <= MAX_TAG_LENGTH
    }
}

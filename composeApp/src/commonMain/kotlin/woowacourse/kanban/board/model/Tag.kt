package woowacourse.kanban.board.model

@JvmInline
value class Tag(val value: String) {
    init {
        require(value.isNotBlank()) { "태그는 공백이거나 비어있을 수 없습니다." }
        require(value.length <= MAX_LENGTH) { "태그는 $$MAX_LENGTH 자 이하여야 합니다." }
    }

    companion object {
        const val MAX_LENGTH = 5
    }
}

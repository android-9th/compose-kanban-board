package woowacourse.kanban.board.model

@JvmInline
value class Tags(val value: List<Tag> = emptyList()) {
    init {
        require(value.size <= MAX_SIZE) { "태그는 최대 ${MAX_SIZE}개까지 지정할 수 있습니다." }
    }

    companion object {
        const val MAX_SIZE = 5
    }
}

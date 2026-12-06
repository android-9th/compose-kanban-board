package woowacourse.kanban.board.model

@JvmInline
value class Title(val value: String) {
    init {
        require(value.isNotBlank()) { "제목은 비어있을 수 없습니다." }
    }
}

package woowacourse.kanban.board.domain

@JvmInline
value class TaskTitle(val value: String) {
    init {
        require(value.isNotBlank()) { "업무 제목은 빈 문자열이나 공백으로 생성될 수 없습니다." }
    }
}

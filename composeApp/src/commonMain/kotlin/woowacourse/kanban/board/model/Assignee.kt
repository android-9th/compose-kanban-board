package woowacourse.kanban.board.model

@JvmInline
value class Assignee(val name: String) {
    init {
        require(name.isNotBlank()) { "담당자의 이름은 비어있을 수 없습니니다." }
    }
}

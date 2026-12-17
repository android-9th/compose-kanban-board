package woowacourse.kanban.board.domain

sealed class TaskTitleException(message: String) : IllegalArgumentException(message) {
    class Blank : TaskTitleException("업무 제목은 빈 문자열이나 공백으로 생성될 수 없습니다.")
}

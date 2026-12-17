package woowacourse.kanban.board.domain

sealed class TagException(message: String) : IllegalArgumentException(message) {
    class Blank : TagException("태그는 빈 문자열이나 공백일 수 없습니다.")
    class TooLong : TagException("태그는 ${Tag.MAX_LENGTH}자 이하여야 합니다.")
    class TooMany : TagException("태그는 최대 ${Task.MAX_TAG_COUNT}개까지입니다.")
}

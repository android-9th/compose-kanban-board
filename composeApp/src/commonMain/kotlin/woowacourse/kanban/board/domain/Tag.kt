package woowacourse.kanban.board.domain

@JvmInline
value class Tag(val value: String) {
    init {
        require(value.isNotBlank()) { "태그는 빈 문자열이나 공백으로 생성될 수 없습니다."}
        require(value.length in MIN_LENGTH ..  MAX_LENGTH) { "태그는 {$MIN_LENGTH}자 이상, {$MAX_LENGTH}자 이하여야 합니다." }
    }
    companion object {
        const val MIN_LENGTH = 1
        const val MAX_LENGTH = 5
    }
}

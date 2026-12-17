package woowacourse.kanban.board.domain

class Tag(value: String) {

    val value: String = value.trim()
    init {
        if (this.value.isBlank()) throw TagException.Blank()
        if (this.value.length > MAX_LENGTH) throw TagException.TooLong()
    }

    companion object {
        const val MIN_LENGTH = 1
        const val MAX_LENGTH = 5

        fun hasValidLength(value: String): Boolean = value.length in MIN_LENGTH..MAX_LENGTH
    }
}

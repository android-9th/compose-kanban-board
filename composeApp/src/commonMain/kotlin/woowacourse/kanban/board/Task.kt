package woowacourse.kanban.board

data class Task(val title: String, val description: String?, val tags: List<String>, val username: String) {
    init {
        require(title.isNotBlank()) { "제목은 빈 문자열일 수 없습니다." }
        require(tags.all { it.isNotBlank() }) { "태그는 빈 값일 수 없습니다" }
        require(tags.distinct().size == tags.size) { "태그는 중복될 수 없습니다" }
    }
}

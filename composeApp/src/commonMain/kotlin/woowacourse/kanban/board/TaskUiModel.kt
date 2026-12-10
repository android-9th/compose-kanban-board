package woowacourse.kanban.board

data class TaskUiModel(val title: String, val description: String?, private val tags: List<String>, val username: String) {
    val visibleTags: List<String>
        get() = tags.take(5).map {
            it.take(5)
        }
}

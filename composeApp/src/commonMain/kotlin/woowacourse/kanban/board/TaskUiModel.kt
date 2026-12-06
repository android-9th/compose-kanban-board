package woowacourse.kanban.board

import kotlin.math.min

data class TaskUiModel(val title: String, val description: String?, private val tags: List<String>, val username: String) {
    val visibleTags: List<String>
        get() = tags.take(5).map {
            it.substring(0, min(it.length, 5))
        }
}

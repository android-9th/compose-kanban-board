package woowacourse.kanban.board.ui.taskedit

import woowacourse.kanban.board.domain.TagException
import woowacourse.kanban.board.domain.TaskTitleException

enum class TaskEditErrorMessage(val text: String) {
    TITLE_EMPTY("제목을 입력해 주세요."),
    TAGS_INVALID_FORMAT("태그 형식이 올바르지 않습니다."),
    TAGS_LIMIT_EXCEEDED("태그는 5자 이내로 5개까지만 등록할 수 있습니다."),
}

fun TagException.toTaskEditErrorMessage(): TaskEditErrorMessage = when (this) {
    is TagException.Blank -> TaskEditErrorMessage.TAGS_INVALID_FORMAT
    is TagException.TooLong, is TagException.TooMany -> TaskEditErrorMessage.TAGS_LIMIT_EXCEEDED
}

fun TaskTitleException.toTaskEditErrorMessage(): TaskEditErrorMessage = when (this) {
    is TaskTitleException.Blank -> TaskEditErrorMessage.TITLE_EMPTY
}

package woowacourse.kanban.board.ui.taskedit

import io.kotest.matchers.nulls.shouldBeNull
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import kotlin.test.Test
import woowacourse.kanban.board.domain.TaskAssignee
import woowacourse.kanban.board.domain.TaskTitle

class TaskEditDialogStateHolderTest {
    private val assignee = TaskAssignee("티원")
    private val stateHolder = TaskEditDialogStateHolder(assigneeOptions = listOf(assignee))

    @Test
    fun `처음에는 오류가 없고 생성 버튼이 활성화된다`() {
        stateHolder.uiState.titleErrorMessage.shouldBeNull()
        stateHolder.uiState.tagsErrorMessage.shouldBeNull()
        stateHolder.uiState.isSubmitEnabled shouldBe true
    }

    @Test
    fun `제목을 입력했다가 지우면 제목 오류가 생기고 생성 버튼이 비활성화된다`() {
        stateHolder.updateTitle("제목")
        stateHolder.updateTitle("")

        stateHolder.uiState.titleErrorMessage shouldBe TaskEditErrorMessage.TITLE_EMPTY
        stateHolder.uiState.isSubmitEnabled shouldBe false
    }

    @Test
    fun `제목을 다시 입력하면 제목 오류가 사라진다`() {
        stateHolder.updateTitle("")
        stateHolder.updateTitle("제목")

        stateHolder.uiState.titleErrorMessage.shouldBeNull()
        stateHolder.uiState.isSubmitEnabled shouldBe true
    }

    @Test
    fun `태그를 비워 두면 오류가 없다`() {
        stateHolder.updateTags("")

        stateHolder.uiState.tagsErrorMessage.shouldBeNull()
    }

    @Test
    fun `태그 사이에 빈 항목이 있으면 형식 오류가 발생한다`() {
        stateHolder.updateTags("버그,,긴급")

        stateHolder.uiState.tagsErrorMessage shouldBe TaskEditErrorMessage.TAGS_INVALID_FORMAT
        stateHolder.uiState.isSubmitEnabled shouldBe false
    }

    @Test
    fun `태그가 쉼표로 끝나면 형식 오류가 발생한다`() {
        stateHolder.updateTags("버그,")

        stateHolder.uiState.tagsErrorMessage shouldBe TaskEditErrorMessage.TAGS_INVALID_FORMAT
    }

    @Test
    fun `5자를 넘는 태그가 있으면 제한 초과 오류가 발생한다`() {
        stateHolder.updateTags("버그,여섯글자태그")

        stateHolder.uiState.tagsErrorMessage shouldBe TaskEditErrorMessage.TAGS_LIMIT_EXCEEDED
    }

    @Test
    fun `태그가 6개 이상이면 제한 초과 오류가 발생한다`() {
        stateHolder.updateTags("티원,젠지,티,원,젠,지")

        stateHolder.uiState.tagsErrorMessage shouldBe TaskEditErrorMessage.TAGS_LIMIT_EXCEEDED
    }

    @Test
    fun `제목 없이 생성하면 태스크가 만들어지지 않고 제목 오류가 표시된다`() {
        stateHolder.updateAssignee(assignee)

        stateHolder.submit().shouldBeNull()
        stateHolder.uiState.titleErrorMessage shouldBe TaskEditErrorMessage.TITLE_EMPTY
        stateHolder.uiState.isSubmitEnabled shouldBe false
    }

    @Test
    fun `처음에는 첫 번째 담당자가 선택되어 있다`() {
        val stateHolder = TaskEditDialogStateHolder(assigneeOptions = listOf(assignee, TaskAssignee("젠지")))

        stateHolder.uiState.assignee shouldBe assignee
    }

    @Test
    fun `담당자 목록이 비어 있으면 태스크가 만들어지지 않는다`() {
        val stateHolder = TaskEditDialogStateHolder(assigneeOptions = emptyList())
        stateHolder.updateTitle("제목")

        stateHolder.submit().shouldBeNull()
    }

    @Test
    fun `올바르게 입력하고 생성하면 태스크가 만들어진다`() {
        stateHolder.updateTitle("LazyColumn 구현")
        stateHolder.updateDescription("   ")
        stateHolder.updateTags("버그, 긴급")
        stateHolder.updateAssignee(assignee)

        val task = stateHolder.submit().shouldNotBeNull()

        task.title shouldBe TaskTitle("LazyColumn 구현")
        task.description.shouldBeNull()
        task.tags.map { it.value } shouldBe listOf("버그", "긴급")
        task.assignee shouldBe assignee
    }
}

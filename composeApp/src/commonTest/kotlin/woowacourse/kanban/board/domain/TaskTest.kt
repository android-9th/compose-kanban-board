package woowacourse.kanban.board.domain

import io.kotest.assertions.throwables.shouldNotThrowAny
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.collections.shouldBeEmpty
import io.kotest.matchers.nulls.shouldBeNull
import io.kotest.matchers.shouldBe
import kotlin.test.Test

class TaskTest {
    private val title = TaskTitle("T1")
    private val assignee = TaskAssignee("아 예?")
    val description = TaskDescription("티 원")
    val tags = listOf(Tag("젠 지"))
    val fullTags = listOf(Tag("젠 지"), Tag("젠 지"), Tag("젠 지"), Tag("젠 지"), Tag("젠 지"))
    val errorTags = listOf(Tag("젠 지"), Tag("젠 지"), Tag("젠 지"), Tag("젠 지"), Tag("젠 지"), Tag("젠 지"))

    @Test
    fun `설명과 태그를 생략하고 제목과 담당자만으로 업무를 생성할 수 있다`() {
        val task = Task(
            title = title,
            assignee = assignee,
            description = null,
            tags = emptyList(),
        )

        task.title shouldBe title
        task.assignee shouldBe assignee
        task.description.shouldBeNull()
        task.tags.shouldBeEmpty()
    }

    @Test
    fun `설명과 태그를 포함해 업무를 생성할 수 있다`() {
        val task = Task(
            title = title,
            description = description,
            tags = listOf(Tag("젠 지")),
            assignee = assignee,
        )

        task.description shouldBe description
        task.tags.map { it.value } shouldBe listOf("젠 지")
    }

    @Test
    fun `태그는 5개까지 가질 수 있다`() {
        val task = Task(
            title = title,
            tags = fullTags,
            assignee = assignee,
            description = null,
        )

        task.tags.size shouldBe 5
    }

    @Test
    fun `태그가 6개 이상이면 예외가 발생한다`() {
        shouldThrow<TagException.TooMany> {
            Task(
                title = title,
                tags = errorTags,
                assignee = assignee,
                description = null,
            )
        }
    }

    @Test
    fun `태그 개수가 5개 이하이면 검증을 통과한다`() {
        shouldNotThrowAny {
            Task.validateTagCount(5)
        }
    }

    @Test
    fun `태그 개수가 6개 이상이면 검증에서 예외가 발생한다`() {
        shouldThrow<TagException.TooMany> {
            Task.validateTagCount(6)
        }
    }
}

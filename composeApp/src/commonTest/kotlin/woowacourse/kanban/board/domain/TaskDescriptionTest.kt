package woowacourse.kanban.board.domain

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import io.kotest.matchers.throwable.shouldHaveMessage
import kotlin.test.Test

class TaskDescriptionTest {
    @Test
    fun `업무 내용을 생성할 수 있다`() {
        TaskDescription("아뇨아뇨아뇨아뇨").value shouldBe "아뇨아뇨아뇨아뇨"
    }

    @Test
    fun `업무 내용이 빈 문자열이면 예외가 발생한다`() {
        shouldThrow<IllegalArgumentException> {
            TaskDescription("")
        } shouldHaveMessage "업무 내용은 빈 문자열이나 공백으로 생성될 수 없습니다."
    }

    @Test
    fun `업무 내용이 공백이면 예외가 발생한다`() {
        shouldThrow<IllegalArgumentException> {
            TaskDescription("   ")
        } shouldHaveMessage "업무 내용은 빈 문자열이나 공백으로 생성될 수 없습니다."
    }
}

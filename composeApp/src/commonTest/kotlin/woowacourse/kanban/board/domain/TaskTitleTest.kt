package woowacourse.kanban.board.domain

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import io.kotest.matchers.throwable.shouldHaveMessage
import kotlin.test.Test

class TaskTitleTest {
    @Test
    fun `업무 제목을 생성할 수 있다`() {
        TaskTitle("요이요이요이요이").value shouldBe "요이요이요이요이"
    }

    @Test
    fun `업무 제목이 빈 문자열이면 예외가 발생한다`() {
        shouldThrow<IllegalArgumentException> {
            TaskTitle("")
        } shouldHaveMessage "업무 제목은 빈 문자열이나 공백으로 생성될 수 없습니다."
    }

    @Test
    fun `업무 제목이 공백이면 예외가 발생한다`() {
        shouldThrow<IllegalArgumentException> {
            TaskTitle("   ")
        } shouldHaveMessage "업무 제목은 빈 문자열이나 공백으로 생성될 수 없습니다."
    }
}

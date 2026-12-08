package woowacourse.kanban.board.domain

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import io.kotest.matchers.throwable.shouldHaveMessage
import kotlin.test.Test

class TagTest {
    @Test
    fun `태그를 생성할 수 있다`() {
        Tag("롤하고싶다").value shouldBe "롤하고싶다"
    }

    @Test
    fun `태그가 빈 문자열이면 예외가 발생한다`() {
        shouldThrow<IllegalArgumentException> {
            Tag("")
        } shouldHaveMessage "태그는 빈 문자열이나 공백으로 생성될 수 없습니다."
    }

    @Test
    fun `태그가 공백이면 예외가 발생한다`() {
        shouldThrow<IllegalArgumentException> {
            Tag("   ")
        } shouldHaveMessage "태그는 빈 문자열이나 공백으로 생성될 수 없습니다."
    }

    @Test
    fun `태그가 6자 이상이면 예외가 발생한다`() {
        shouldThrow<IllegalArgumentException> {
            Tag("예엄줴줴이야")
        } shouldHaveMessage "태그는 1자 이상, 5자 이하여야 합니다."
    }
}

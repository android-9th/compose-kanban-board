package woowacourse.kanban.board.domain

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import kotlin.test.Test

class TagTest {
    @Test
    fun `태그를 생성할 수 있다`() {
        Tag("롤하고싶다").value shouldBe "롤하고싶다"
    }

    @Test
    fun `태그의 앞뒤 공백은 제거된다`() {
        Tag(" 버그 ").value shouldBe "버그"
    }

    @Test
    fun `앞뒤 공백을 빼고 5자이면 태그를 생성할 수 있다`() {
        Tag(" 다섯글자다 ").value shouldBe "다섯글자다"
    }

    @Test
    fun `태그가 빈 문자열이면 예외가 발생한다`() {
        shouldThrow<TagException.Blank> {
            Tag("")
        }
    }

    @Test
    fun `태그가 공백이면 예외가 발생한다`() {
        shouldThrow<TagException.Blank> {
            Tag("   ")
        }
    }

    @Test
    fun `태그가 6자 이상이면 예외가 발생한다`() {
        shouldThrow<TagException.TooLong> {
            Tag("예엄줴줴이야")
        }
    }
}

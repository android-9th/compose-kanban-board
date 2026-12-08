package woowacourse.kanban.board.model

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import kotlin.test.Test

class TagTest {
    @Test
    fun `태그가 5글자 이하라면 정상적으로 객체가 생성된다`() {
        val tagValue = "안녕하세요"

        val tag = Tag(tagValue)

        assertThat(tagValue).isEqualTo(tag.value)
    }

    @ParameterizedTest
    @ValueSource(strings = ["", " ", "   ", "\t", "\n", "\r\n", " \t\n "])
    fun `태그가 비어있다면 객체가 생성되지 않고 예외가 발생한다`(tagValue: String) {

        assertThatThrownBy {
            Tag(tagValue)
        }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage("태그는 공백이거나 비어있을 수 없습니다.")
    }

    @Test
    fun `태그가 공백만 있다면 객체가 생성되지 않고 예외가 발생한다`() {
        val tagValue = "  "

        assertThatThrownBy {
            Tag(tagValue)
        }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage("태그는 공백이거나 비어있을 수 없습니다.")
    }

    @Test
    fun `태그가 5 객체가 생성되지 않고 예외가 발생한다`() {
        val tagValue = "123456"

        assertThatThrownBy {
            Tag(tagValue)
        }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage("태그는 5 자 이하여야 합니다.")
    }
}

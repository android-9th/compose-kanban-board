package woowacourse.kanban.board.model

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import kotlin.test.Test

class TitleTest {
    @Test
    fun `제목 객체가 정상적으로 생성된다`() {
        val title = Title("LazyColumn 구현")

        assertThat(title.value).isEqualTo("LazyColumn 구현")
    }

    @Test
    fun `제목이 비어있다면 제목 객체가 생성되지 않고 예외가 발생한다`() {
        assertThatThrownBy {
            Title("")
        }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage("제목은 비어있을 수 없습니다.")
    }

    @Test
    fun `제목이 공백이라면 제목 객체가 생성되지 않고 예외가 발생한다`() {
        assertThatThrownBy {
            Title("   ")
        }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage("제목은 비어있을 수 없습니다.")
    }
}

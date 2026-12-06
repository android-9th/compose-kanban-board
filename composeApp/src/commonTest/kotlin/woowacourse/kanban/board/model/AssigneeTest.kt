package woowacourse.kanban.board.model

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import kotlin.test.Test

class AssigneeTest {
    @Test
    fun `담당자 객체가 정상적으로 생성된다`() {
        val assignee = Assignee("다이노")

        assertThat(assignee.name).isEqualTo("다이노")
    }

    @Test
    fun `담당자 이름이 비어있다면 담당자 객체가 생성되지 않고 예외가 발생한다`() {
        assertThatThrownBy {
            Assignee("")
        }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage("담당자의 이름은 비어있을 수 없습니다.")
    }

    @Test
    fun `담당자 이름이 공백이라면 담당자 객체가 생성되지 않고 예외가 발생한다`() {
        assertThatThrownBy {
            Assignee("   ")
        }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage("담당자의 이름은 비어있을 수 없습니다.")
    }
}

package woowacourse.kanban.board.model

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import kotlin.test.Test

class TaskTest {
    @Test
    fun `제목, 담당자, 내용이 있으면 Task 객체가 정상적으로 생성된다`() {
        val title = "제목"
        val assignee = "볼트"
        val description = "hello"

        val task = Task(title = title, description = description, assignee = assignee)

        assertThat(task.title).isEqualTo(title)
        assertThat(task.assignee).isEqualTo(assignee)
        assertThat(task.description).isEqualTo(description)
    }

    @ParameterizedTest
    @ValueSource(strings = ["", " ", "   ", "\t", "\n", "\r\n", " \t\n "])
    fun `제목이 비어있으면 Task가 생성되지 않고 예외가 발생한다`(title: String) {
        assertThatThrownBy {
            Task(title = title, description = null, assignee = "볼트")
        }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage("제목은 비어있을 수 없습니다.")
    }

    @ParameterizedTest
    @ValueSource(strings = ["", " ", "   ", "\t", "\n", "\r\n", " \t\n "])
    fun `담당자가 비어있으면 Task가 생성되지 않고 예외가 발생한다`(assignee: String) {
        assertThatThrownBy {
            Task(title = "제목제목", description = null, assignee = assignee)
        }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage("담당자의 이름은 비어있을 수 없습니다.")
    }

    @Test
    fun `태그가 5개가 넘어가면 Task가 생성되지 않고 예외가 발생한다`() {
        assertThatThrownBy {
            Task(
                title = "제목제목",
                description = null,
                assignee = "볼트",
                tags = listOf("1", "2", "3", "4", "5", "6"),
            )
        }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage("태그는 최대 5개까지 지정할 수 있습니다.")
    }

    @Test
    fun `태그가 5글자가 넘어가면 Task가 생성되지 않고 예외가 발생한다`() {
        assertThatThrownBy {
            Task(
                title = "제목제목",
                description = null,
                assignee = "볼트",
                tags = listOf("123456"),
            )
        }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage("태그는 5 자 이하여야 합니다.")
    }
}

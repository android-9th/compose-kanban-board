package woowacourse.kanban.board.model

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import kotlin.test.Test

class TagsTest {
    @Test
    fun `태그 목록 객체가 정상적으로 생성된다`() {
        val tag1 = Tag("1")
        val tag2 = Tag("1")

        val tags = Tags(listOf(tag1, tag2))

        assertThat(tags.value).isEqualTo(listOf(tag1, tag2))
    }

    @Test
    fun `태그가 5개 이상이라면 태그 목록 객체가 생성되지 않고 예외가 발생한다`() {
        val tag1 = Tag("1")
        val tag2 = Tag("1")
        val tag3 = Tag("1")
        val tag4 = Tag("1")
        val tag5 = Tag("1")
        val tag6 = Tag("1")

        assertThatThrownBy {
            Tags(listOf(tag1, tag2, tag3, tag4, tag5, tag6))
        }
            .isInstanceOf(IllegalArgumentException::class.java)
            .hasMessage("태그는 최대 5개까지 지정할 수 있습니다.")
    }
}

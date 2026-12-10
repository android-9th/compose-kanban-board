package woowacourse.kanban.board

import org.assertj.core.api.Assertions.assertThat
import org.junit.Test

class TaskUiModelTest {
    @Test
    fun `태그는 순서대로 5개까지만 노출됩니다`() {
        val taskUiModel = TaskUiModel(
            title = "제목",
            description = null,
            tags = listOf("태그1", "태그2", "태그3", "태그4", "태그5", "태그6", "태그7"),
            username = "작성자",
        )
        assertThat(taskUiModel.visibleTags).isEqualTo(listOf("태그1", "태그2", "태그3", "태그4", "태그5"))
    }

    @Test
    fun `태그 내용의 길이는 최대 5글자이며 넘어가는 글자는 잘립니다`() {
        val taskUiModel = TaskUiModel(
            title = "제목",
            description = null,
            tags = listOf("5글자제한입니다"),
            username = "작성자",
        )
        assertThat(taskUiModel.visibleTags).isEqualTo(listOf("5글자제한"))
    }
}

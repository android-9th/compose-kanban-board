package woowacourse.kanban.board.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import woowacourse.kanban.board.ui.component.card.KanbanCard
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class KanbanCardUiTest {
    @Test
    fun `모든 정보가 있으면 제목 설명 태그 담당자가 노출된다`() = runComposeUiTest {
        setContent {
            KanbanCard(
                title = "제목",
                description = "설명",
                assignee = "다이노",
                tags = listOf("컴포넌트", "성능"),
            )
        }

        onNodeWithText("제목").assertIsDisplayed()
        onNodeWithText("설명").assertIsDisplayed()
        onNodeWithText("컴포넌트").assertIsDisplayed()
        onNodeWithText("성능").assertIsDisplayed()
        onNodeWithText("다이노").assertIsDisplayed()
    }

    @Test
    fun `설명이 없으면 설명이 노출되지 않는다`() = runComposeUiTest {
        setContent {
            KanbanCard(title = "제목", assignee = "다이노", description = null)
        }

        onNodeWithText("제목").assertIsDisplayed()
        onNodeWithText("설명").assertDoesNotExist()
    }

    @Test
    fun `태그가 없으면 태그가 노출되지 않는다`() = runComposeUiTest {
        setContent {
            KanbanCard(title = "제목", assignee = "다이노", tags = emptyList())
        }

        onNodeWithText("컴포넌트").assertDoesNotExist()
    }

}

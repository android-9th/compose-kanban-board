package woowacourse.kanban.board

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import woowacourse.kanban.board.component.KanbanCard
import woowacourse.kanban.board.model.Assignee
import woowacourse.kanban.board.model.Tag
import woowacourse.kanban.board.model.Tags
import woowacourse.kanban.board.model.Task
import woowacourse.kanban.board.model.Title

@Composable
@Preview
fun App() {
    val tasks = listOf(
        Task(
            title = Title("LazyColumn 컴포넌트 구현"),
            description = "세로 스크롤 가능한 리스트 컴포넌트를 만들고 성능 최적화를 적용합니다.",
            assignee = Assignee("다이노"),
            tags = Tags(listOf(Tag("컴포넌트"), Tag("성능"))),
        ),
        Task(
            title = Title("LazyColumn 컴포넌트 구현"),
            description = null,
            assignee = Assignee("다이노"),
            tags = Tags(listOf(Tag("컴포넌트"), Tag("성능"))),
        ),
        Task(
            title = Title("LazyColumn 컴포넌트 구현"),
            description = "세로 스크롤 가능한 리스트 컴포넌트를 만들고 성능 최적화를 적용합니다.",
            assignee = Assignee("다이노"),
            tags = Tags(emptyList()),
        ),
        Task(
            title = Title("LazyColumn 컴포넌트 구현"),
            description = null,
            assignee = Assignee("다이노"),
            tags = Tags(emptyList()),
        ),
        Task(
            title = Title("너무너무 긴 제목은 한 줄까지만 노출 너무너무 긴 제목은 한 줄까지만 노출"),
            description = "너무너무너무 긴 설명은 두 줄까지만 노출하고 말줄임표로 처리합니다 두 줄까지만 노출하고 말줄임표로 처리합니다",
            assignee = Assignee("너무너무너무 긴 담당자도 한 줄 너무너무너무 긴 담당자도 한 줄"),
            tags = Tags(listOf(Tag("너무너무"), Tag("긴 태그"), Tag("최대로"), Tag("5자까지"), Tag("5개제한임"))),
        ),
    )

    FlowRow(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(50.dp),
        horizontalArrangement = Arrangement.spacedBy(52.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        tasks.forEach { task ->
            KanbanCard(
                title = task.title.value,
                assignee = task.assignee.name,
                description = task.description,
                tags = task.tags.value.map { it.value },
                modifier = Modifier.width(286.dp),
            )
        }
    }
}

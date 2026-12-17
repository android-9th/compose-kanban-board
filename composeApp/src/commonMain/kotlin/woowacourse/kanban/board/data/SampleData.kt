package woowacourse.kanban.board.data

import woowacourse.kanban.board.domain.Tag
import woowacourse.kanban.board.domain.Task
import woowacourse.kanban.board.domain.TaskAssignee
import woowacourse.kanban.board.domain.TaskDescription
import woowacourse.kanban.board.domain.TaskTitle

val sampleTasks: List<Task> =
    listOf(
        Task(
            title = TaskTitle("LazyColumn 컴포넌트 구현"),
            description = TaskDescription("세로 스크롤 가능한 리스트 컴포넌트를 만들고 성능 최적화를 적용합니다."),
            tags = listOf(Tag("컴포넌트"), Tag("성능")),
            assignee = TaskAssignee("다이노"),
        ),
        Task(
            title = TaskTitle("LazyColumn 컴포넌트 구현"),
            description = null,
            tags = listOf(Tag("컴포넌트"), Tag("성능")),
            assignee = TaskAssignee("다이노"),
        ),
        Task(
            title = TaskTitle("LazyColumn 컴포넌트 구현"),
            description = TaskDescription("세로 스크롤 가능한 리스트 컴포넌트를 만들고 성능 최적화를 적용합니다."),
            tags = emptyList(),
            assignee = TaskAssignee("다이노"),
        ),
        Task(
            title = TaskTitle("LazyColumn 컴포넌트 구현"),
            description = null,
            assignee = TaskAssignee("다이노"),
            tags = emptyList()
        ),
        Task(
            title = TaskTitle("너무너무 긴 제목은 한 줄 까지만 노출하고 말줄임표 처리합니다."),
            description = TaskDescription(
                "너무너무 긴 내용은 두 줄까지만 노출하고 말줄임표 처리합니다. 대하이햄 플레간다!대하이햄 플레간다!대하이햄 플레간다!대하이햄 플레간다! 대하이햄 플레간다!대하이햄 플레간다!대하이햄 플레간다!대하이햄 플레간다!",
            ),
            tags = listOf(
                Tag("너무너무"),
                Tag("긴 태그"),
                Tag("최대"),
                Tag("5글자까지"),
                Tag("5개제한임"),
            ),
            assignee = TaskAssignee("다이노"),
        ),
    )

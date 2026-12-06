package woowacourse.kanban.board

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import woowacourse.kanban.board.data.sampleTasks
import woowacourse.kanban.board.domain.Tag
import woowacourse.kanban.board.domain.Task
import woowacourse.kanban.board.domain.TaskAssignee
import woowacourse.kanban.board.domain.TaskDescription
import woowacourse.kanban.board.domain.TaskTitle
import woowacourse.kanban.board.ui.TaskCard

@Composable
@Preview
fun App() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White)
                .verticalScroll(state = rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            for (task in sampleTasks) {
                TaskCard(
                    modifier = Modifier.width(286.dp),
                    title = task.title.value,
                    description = task.description?.value,
                    tags = task.tags.map { it.value },
                    assignee = task.assignee.value,
                )
            }
        }
    }
}
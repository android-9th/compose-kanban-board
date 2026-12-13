package woowacourse.kanban.board

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import woowacourse.kanban.board.ui.NewTaskDialog

@Composable
@Preview
fun App() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .verticalScroll(state = rememberScrollState())
                .safeContentPadding()
                .fillMaxSize()
                .padding(16.dp),
        ) {
            NewTaskDialog()
        }
    }
}

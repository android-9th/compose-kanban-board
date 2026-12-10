package woowacourse.kanban.board

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import woowacourse.kanban.board.ui.component.dialog.NewTaskDialog

@Composable
@Preview
fun App() {
    NewTaskDialog(
        onDismiss = { },
        onCreate = { },
        modifier = Modifier
            .size(width = 672.dp, height = 818.dp)
            .background(Color.White),
    )
}

package woowacourse.kanban.board.ui.taskedit.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import woowacourse.kanban.board.ui.shared.Error
import woowacourse.kanban.board.ui.shared.HelperTextColor

@Composable
fun CommonField(
    label: String,
    required: Boolean,
    helperText: String?,
    errorText: String?,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
    ) {
        Text(text = if (required) "$label *" else label)

        Spacer(modifier = Modifier.height(8.dp))
        content()
        val bottomText = errorText ?: helperText
        if (bottomText != null) {
            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                text = bottomText,
                color = if(errorText != null) Color.Error else Color.HelperTextColor)
        }
    }
}

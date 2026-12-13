package woowacourse.kanban.board.ui.component

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kanbanboard.composeapp.generated.resources.Res
import kanbanboard.composeapp.generated.resources.outline_error_24
import org.jetbrains.compose.resources.painterResource
import woowacourse.kanban.board.ui.gray500
import woowacourse.kanban.board.ui.gray900
import woowacourse.kanban.board.ui.neutral500
import woowacourse.kanban.board.ui.red700

@Composable
fun KanbanTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = TextStyle(fontSize = 16.sp, lineHeight = 24.sp, color = gray900),
    placeholder: @Composable (() -> Unit)? = null,
    singleLine: Boolean = false,
    maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE,
    minLines: Int = 1,
    paddingValues: PaddingValues = PaddingValues(horizontal = 12.dp, vertical = 16.dp),
    isError: Boolean = false,
) {
    val borderColor = if (isError) {
        red700
    } else {
        neutral500
    }

    val placeholderColor = if (isError) {
        red700
    } else {
        gray500
    }

    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        textStyle = textStyle,
        singleLine = singleLine,
        maxLines = maxLines,
        minLines = minLines,
        decorationBox = { innerTextField ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth().border(1.dp, borderColor, RoundedCornerShape(4.dp)).padding(paddingValues),
            ) {
                Box(Modifier.weight(1f)) {
                    if (value.isEmpty()) {
                        CompositionLocalProvider(LocalTextStyle provides textStyle.copy(color = placeholderColor)) {
                            placeholder?.invoke()
                        }
                    }
                    innerTextField()
                }
                if (isError) {
                    Icon(
                        painter = painterResource(Res.drawable.outline_error_24),
                        contentDescription = "경고",
                        tint = red700,
                    )
                }
            }
        },
    )
}

@Preview
@Composable
fun KanbanTextField_ErrorPreview() {
    KanbanTextField(
        value = "dk",
        onValueChange = {},
        isError = true,
    )
}

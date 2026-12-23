package woowacourse.kanban.board.ui.taskedit.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kanbanboard.composeapp.generated.resources.Res
import kanbanboard.composeapp.generated.resources.ic_error_24
import org.jetbrains.compose.resources.painterResource
import woowacourse.kanban.board.ui.shared.Error
import woowacourse.kanban.board.ui.shared.TextFieldPlaceHolder


@Composable
fun InputTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    required: Boolean,
    placeholder: String?,
    helperText: String?,
    singleLine: Boolean,
    minLines: Int,
    errorText: String?,
    modifier: Modifier = Modifier,
) {
    val isError = errorText != null
    CommonField(
        label = label,
        required = required,
        helperText = helperText,
        errorText = errorText,
        modifier = modifier,
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth(),
            placeholder = if (placeholder != null) {
                {
                    Text(
                        text = placeholder,
                        color = Color.TextFieldPlaceHolder,
                    )
                }
            } else {
                null
            },
            isError = isError,
            colors = OutlinedTextFieldDefaults.colors(
                errorBorderColor = Color.Error,
                errorTrailingIconColor = Color.Error,
                errorCursorColor = Color.Error,
            ),
            trailingIcon = if (isError) {
                {
                    Icon(
                        painter = painterResource(Res.drawable.ic_error_24),
                        contentDescription = null,
                    )
                }
            } else {
                null
            },
            singleLine = singleLine,
            minLines = minLines,
            shape = RoundedCornerShape(4.dp),
        )
    }
}

@Preview
@Composable
private fun InputTextFieldPreview() {
    var inputState1 by remember { mutableStateOf("") }
    var inputState2 by remember { mutableStateOf("") }
    var inputState3 by remember { mutableStateOf("") }


    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        InputTextField(
            label = "필수 텍스트 필드 라벨 오른쪽에 아스타리스크가 붙습니다.",
            value = inputState1,
            onValueChange = { inputState1 = it },
            required = true,
            placeholder = "한 줄 짜리 텍스트 필드입니다.",
            helperText = null,
            singleLine = true,
            minLines = 1,
            errorText = null,
        )

        InputTextField(
            label = "필수 아닌 텍스트 필드 라벨",
            value = inputState2,
            onValueChange = { inputState2 = it },
            required = false,
            placeholder = "시작부터 여러 줄을 갖습니다.",
            helperText = null,
            singleLine = false,
            minLines = 5,
            errorText = null,
        )

        InputTextField(
            label = "헬퍼 텍스트가 있는 텍스트 필드",
            value = inputState3,
            onValueChange = { inputState2 = it },
            required = false,
            placeholder = "한 줄 짜리 텍스트 필드입니다.",
            helperText = "헬퍼 텍스트는 맨 아래에 표시됩니다.",
            singleLine = true,
            minLines = 1,
            errorText = "태그 형식이 올바르지 않습니다."
        )
    }
}

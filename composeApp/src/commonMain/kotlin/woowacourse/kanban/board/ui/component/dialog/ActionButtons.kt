package woowacourse.kanban.board.ui.component.dialog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ActionButtons(
    onCancel: () -> Unit,
    onCreate: () -> Unit,
    createEnabled: Boolean,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        TextButton(
            onClick = onCancel,
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = Color.Black,
            ),
            contentPadding = PaddingValues(horizontal = 19.dp, vertical = 10.dp),
        ) {
            Text(
                text = "취소",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
            )
        }

        Button(
            onClick = onCreate,
            enabled = createEnabled,
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4F39F6),
                disabledContainerColor = Color(0xFFA7A4BC),
                disabledContentColor = Color.White,
            ),
            contentPadding = PaddingValues(horizontal = 19.dp, vertical = 10.dp),
        ) {
            Text(
                text = "생성",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
            )
        }
    }
}


@Preview
@Composable
private fun ActionButtonsPreview() {
    Column {
        ActionButtons(
            onCancel = { },
            onCreate = { },
            createEnabled = true,
        )

        Spacer(modifier = Modifier.height(5.dp))

        ActionButtons(
            onCancel = { },
            onCreate = { },
            createEnabled = false,
        )
    }
}

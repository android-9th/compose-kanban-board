package woowacourse.kanban.board.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TagChip(
    tag: String,
    modifier: Modifier = Modifier,
    maxLength: Int = 5,
) {
    Box(
        modifier = modifier
            .clip(CircleShape)
            .background(Color(0xFFF3F4F6)),
    ) {
        Text(
            text = tag.take(maxLength),
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 5.dp),
        )
    }
}

@Preview(showBackground = false)
@Composable
private fun TagChipPreview() {
    TagChip(
        tag = "안녕",
    )
}

@Preview(showBackground = false)
@Composable
private fun LengthOverTagChipPreview() {
    TagChip(
        tag = "안녕하세요요요요요요요요요요요요요요",
        maxLength = 5,
    )
}

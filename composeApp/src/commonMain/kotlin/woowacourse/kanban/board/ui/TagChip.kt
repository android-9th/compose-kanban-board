package woowacourse.kanban.board.ui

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
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TagChip(
    tagName: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .clip(shape = CircleShape)
            .background(color = Color.ChipBackground)
            .padding(start = 8.dp, end = 8.dp, top = 5.dp, bottom = 3.dp),
    ) {
        Text(
            text = tagName,
            fontSize = 12.sp,
            color = Color.TextSecondary,
            fontWeight = FontWeight.W400,
        )
    }
}

@Preview
@Composable
private fun TagChipPreview(
    @PreviewParameter(TagParameterProvider::class) tagName: String,
) {
    TagChip(tagName = tagName)
}

class TagParameterProvider : PreviewParameterProvider<String> {
    override val values = sequenceOf(
        "너무너무",
        "긴 태그",
        "최대",
        "5글자까지",
    )
}
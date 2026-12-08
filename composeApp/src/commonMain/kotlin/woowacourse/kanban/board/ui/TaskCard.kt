package woowacourse.kanban.board.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kanbanboard.composeapp.generated.resources.Res
import kanbanboard.composeapp.generated.resources.ic_default_profile_circle_24
import org.jetbrains.compose.resources.painterResource

@Composable
fun TaskCard(
    title: String,
    description: String?,
    tags: List<String>,
    assignee: String,
    modifier: Modifier = Modifier,
) {
    val cardShape = RoundedCornerShape(10.dp)

    Column(
        modifier = modifier
            .clip(shape = cardShape)
            .border(
                width = 1.dp,
                color = Color.CardBorder,
                shape = cardShape
            ).padding(17.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = title,
            color = Color.TextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.W500,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )

        description?.let {
            Text(
                text = description,
                color = Color.TextTertiary,
                fontSize = 14.sp,
                fontWeight = FontWeight.W400,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }

        if (tags.isNotEmpty()) {
            FlowRow(
                modifier = Modifier,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                for (tag in tags) {
                    TagChip(tagName = tag)
                }
            }
        }

        Column {
            HorizontalDivider(thickness = Dp.Hairline, color = Color(0xFFF3F4F6))
            Row(
                modifier = Modifier.padding(vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    painter = painterResource(Res.drawable.ic_default_profile_circle_24),
                    tint = Color.DefaultProfileIcon,
                    contentDescription = null,
                )
                Text(
                    text = assignee,
                    color = Color.TextSecondary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.W500,
                )
            }
        }
    }
}

@Preview
@Composable
private fun TaskCardPreview() {
    TaskCard(
        modifier = Modifier.width(286.dp),
        title = "LazyColumn 컴포넌트 구현",
        description = "세로 스크롤 가능한 리스트 컴포넌트를 만들고 성능 최적화를 적용합니다.",
        tags = listOf(
            "너무너무",
            "긴 태그",
            "최대",
            "5글자까지",
        ),
        assignee = "다이노",
    )
}

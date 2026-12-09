package woowacourse.kanban.board.ui.component.card

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun KanbanCard(
    title: String,
    assignee: String,
    modifier: Modifier = Modifier,
    description: String? = null,
    tags: List<String> = emptyList(),
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .border(
                width = 1.dp,
                color = Color(0xFFE5E7EB),
                shape = RoundedCornerShape(10.dp),
            )
            .background(Color.White)
            .padding(17.dp),
    ) {
        Text(
            text = title,
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFF101828),
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (description != null) {
            Text(
                text = description,
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFF4A5565),
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )

            Spacer(modifier = Modifier.height(12.dp))
        }

        if (tags.isNotEmpty()) {
            TagChips(
                tags = tags,
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(modifier = Modifier.height(12.dp))
        }

        HorizontalDivider(modifier = Modifier.fillMaxWidth())

        AssigneeInfo(
            assignee = assignee,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, bottom = 12.dp, end = 28.dp),
        )
    }
}


private data class KanbanCardParameters(
    val title: String,
    val description: String? = null,
    val tags: List<String> = emptyList(),
    val assignee: String,
)

private class KanbanCardPreviewParameterProvider : PreviewParameterProvider<KanbanCardParameters> {
    override val values = sequenceOf(
        KanbanCardParameters(
            title = "LazyColumn 컴포넌트 구현",
            description = "세로 스크롤 가능한 리스트 컴포넌트를 만들고 성능 최적화를 적용합니다.",
            tags = listOf("컴포넌트", "성능"),
            assignee = "다이노",
        ),
        KanbanCardParameters(
            title = "LazyColumn 컴포넌트 구현",
            tags = listOf("컴포넌트", "성능"),
            assignee = "다이노",
        ),
        KanbanCardParameters(
            title = "LazyColumn 컴포넌트 구현",
            description = "세로 스크롤 가능한 리스트 컴포넌트를 만들고 성능 최적화를 적용합니다.",
            assignee = "다이노",
        ),
        KanbanCardParameters(
            title = "LazyColumn 컴포넌트 구현",
            assignee = "다이노",
        ),
        KanbanCardParameters(
            title = "너무너무 긴 제목은 한 줄까지만 노출 노출 노출 노출 노출",
            description = "너무너무너무 긴 설명은 두 줄까지만 노출하고 말줄임표로 처리합니다 두 줄까지만 노너무너무너무 긴 설명은 두 줄까지만 노출하고 말줄임표로 처리합니다",
            assignee = "너무너무너무 긴 담당자도 한 줄너무너무너무 긴 담당자도 한 줄...너무너무너무 긴 담당자도 한 줄...너무너무너무 긴 담당자도 한 줄...",
            tags = listOf("너무너무", "긴 태그", "최대로", "5자까지", "5개제한임", "나는6번"),
        ),
    )
}

@Preview(showBackground = true)
@Composable
private fun KanbanCardPreview(@PreviewParameter(KanbanCardPreviewParameterProvider::class) parameters: KanbanCardParameters) {
    KanbanCard(
        title = parameters.title,
        description = parameters.description,
        tags = parameters.tags,
        assignee = parameters.assignee,
        modifier = Modifier.width(286.dp),
    )
}

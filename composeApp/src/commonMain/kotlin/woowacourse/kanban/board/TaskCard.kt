package woowacourse.kanban.board

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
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
import kanbanboard.composeapp.generated.resources.Res
import kanbanboard.composeapp.generated.resources.round_account_circle
import org.jetbrains.compose.resources.painterResource

@Composable
fun TaskCard(taskUiModel: TaskUiModel, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
            .clip(shape = RoundedCornerShape(size = 10.dp))
            .background(Color.White)
            .border(width = 1.dp, color = gray200, shape = RoundedCornerShape(size = 10.dp))
            .padding(all = 16.dp),
    ) {
        Text(
            text = taskUiModel.title,
            color = gray900,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
        )
        if (taskUiModel.description != null) {
            Text(
                taskUiModel.description,
                color = gray600,
                fontSize = 14.sp,
                overflow = TextOverflow.Ellipsis,
                maxLines = 2,
            )
        }
        if (taskUiModel.visibleTags.isNotEmpty()) {
            FlowRow(
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                taskUiModel.visibleTags.forEach { content ->
                    Text(
                        text = content,
                        color = gray700,
                        fontSize = 12.sp,
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(gray100)
                            .padding(vertical = 4.dp, horizontal = 8.dp),
                    )
                }
            }
        }
        Box(modifier = Modifier.height(1.dp).fillMaxWidth().background(color = gray100))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.offset(y = (-6).dp)
        ) {
            Icon(
                painter = painterResource(Res.drawable.round_account_circle),
                contentDescription = "프로필 이미지",
                tint = gray500,
            )
            Text(
                taskUiModel.username,
                color = gray700,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1,
            )
        }
    }
}

class TaskUiModelPreviewParameterProvider : PreviewParameterProvider<TaskUiModel> {
    private val taskUiModel = TaskUiModel(
        title = "LazyColumn 컴포넌트 구현",
        description = "세로 스크롤 가능한 리스트 컴포넌트를 만들고 성능 최적화를 적용합니다.",
        tags = listOf("컴포넌트", "성능"),
        username = "다이노",
    )

    override val values = sequenceOf(
        taskUiModel,
        taskUiModel.copy(description = null),
        taskUiModel.copy(tags = emptyList()),
        taskUiModel.copy(description = null, tags = emptyList()),
        taskUiModel.copy(
            title = "너무너무너무 긴 설명은 두 줄까지만 노출하고 말줄임표로 처리합니다 두 줄까지만 노출합니다.",
            description = "너무너무 긴 제목은 한 줄까지만 노출하고 말줄입표로 처리합니다",
            tags = listOf("너무너무", "긴 태그", "최대로", "5자까지", "5개제한임"),
            username = "너무너무 긴 사용자 이름은 한 줄까지만 노출하고 말줄임표로 처리합니다",
        ),
    )

    override fun getDisplayName(index: Int): String {
        return listOf("기본", "설명 없음", "태그 없음", "설명/태그 없음", "MAX 기준")[index]
    }
}

@Preview
@Composable
private fun TaskCardPreview(@PreviewParameter(TaskUiModelPreviewParameterProvider::class) task: TaskUiModel) {
    TaskCard(
        taskUiModel = task,
        modifier = Modifier.width(286.dp),
    )
}

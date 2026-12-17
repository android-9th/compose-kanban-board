package woowacourse.kanban.board.ui.taskedit

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.retain.retain
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight.Companion.W600
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import kanbanboard.composeapp.generated.resources.Res
import kanbanboard.composeapp.generated.resources.ic_close_20
import org.jetbrains.compose.resources.painterResource
import woowacourse.kanban.board.domain.TaskAssignee
import woowacourse.kanban.board.domain.TaskStatus
import woowacourse.kanban.board.ui.shared.DialogHeaderText
import woowacourse.kanban.board.ui.shared.Divider
import woowacourse.kanban.board.ui.shared.KanbanButton
import woowacourse.kanban.board.ui.shared.KanbanButtonStyle
import woowacourse.kanban.board.ui.taskedit.component.InputTextField
import woowacourse.kanban.board.ui.taskedit.component.TaskAssigneeSelector
import woowacourse.kanban.board.ui.taskedit.component.TaskEditUiState
import woowacourse.kanban.board.ui.taskedit.component.TaskStatusSelector


@Composable
fun TaskEditDialog(
    uiState: TaskEditUiState,
    onTitleChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onTagsChange: (String) -> Unit,
    onStatusChange: (TaskStatus) -> Unit,
    onAssigneeChange: (TaskAssignee) -> Unit,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Dialog(onDismissRequest = onDismiss) {
        TaskEditDialogContent(
            uiState = uiState,
            onTitleChange = onTitleChange,
            onDescriptionChange = onDescriptionChange,
            onTagsChange = onTagsChange,
            onDismiss = onDismiss,
            onConfirm = onConfirm,
            modifier = modifier,
            onStatusChange = onStatusChange,
            onAssigneeChange = onAssigneeChange,
        )
    }
}

@Composable
private fun TaskEditDialogContent(
    uiState: TaskEditUiState,
    onTitleChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onTagsChange: (String) -> Unit,
    onDismiss: () -> Unit,
    onStatusChange: (TaskStatus) -> Unit,
    onAssigneeChange: (TaskAssignee) -> Unit,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val dialogShape = RoundedCornerShape(10.dp)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation = 8.dp, shape = dialogShape)
            .background(color = Color.White, shape = dialogShape)
            .verticalScroll(state = rememberScrollState()),
    ) {
        Column(
            modifier = Modifier.padding(top = 24.dp, start = 24.dp, end = 24.dp, bottom = 38.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "새 태스크 생성",
                    color = Color.DialogHeaderText,
                    fontSize = 20.sp,
                    fontWeight = W600,
                )
                Box(
                    modifier = Modifier.size(size = 36.dp).clickable(
                        onClick = onDismiss,
                    ),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        painter = painterResource(Res.drawable.ic_close_20),
                        contentDescription = null,
                        tint = Color.Unspecified,
                    )
                }
            }
        }

        HorizontalDivider(
            modifier = Modifier.fillMaxWidth(),
            thickness = 1.dp,
            color = Color.Divider,
        )

        Column(
            modifier = Modifier.padding(all = 24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {

            InputTextField(
                label = "제목",
                value = uiState.title,
                onValueChange = onTitleChange,
                required = true,
                placeholder = "태스크 제목을 입력하세요",
                helperText = null,
                singleLine = true,
                minLines = 1,
                errorText = uiState.titleErrorMessage?.text,
                modifier = Modifier.fillMaxWidth(),
            )

            InputTextField(
                label = "설명",
                value = uiState.description,
                onValueChange = onDescriptionChange,
                required = false,
                placeholder = "태스크에 대한 자세한 설명을 입력하세요",
                helperText = null,
                singleLine = false,
                minLines = 5,
                errorText = null,
                modifier = Modifier.fillMaxWidth(),
            )

            InputTextField(
                label = "태그",
                value = uiState.tags,
                onValueChange = onTagsChange,
                required = false,
                placeholder = "태그를 쉼표로 구분하여 입력하세요 (예: 버그, 긴급)",
                helperText = "5자 이내의 태그를 최대 5개까지 등록할 수 있습니다.",
                singleLine = true,
                minLines = 1,
                errorText = uiState.tagsErrorMessage?.text,
                modifier = Modifier.fillMaxWidth(),
            )

            TaskStatusSelector(
                label = "상태",
                value = uiState.status,
                onValueChange = onStatusChange,
                required = true,
                helperText = null,
                modifier = Modifier.fillMaxWidth(),
            )

            TaskAssigneeSelector(
                label = "담당자",
                options = uiState.assigneeOptions,
                value = uiState.assignee,
                onValueChange = onAssigneeChange,
                required = true,
                helperText = null,
                modifier = Modifier.fillMaxWidth(),
            )
        }

        Column(
            modifier = Modifier.padding(horizontal = 24.dp),
        ) {
            HorizontalDivider(
                modifier = Modifier.fillMaxWidth(),
                thickness = 1.dp,
                color = Color.Divider,
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.End),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                KanbanButton(
                    text = "취소",
                    onClick = onDismiss,
                    style = KanbanButtonStyle.OnlyText,
                )
                KanbanButton(
                    text = "생성",
                    onClick = onConfirm,
                    enabled = uiState.isSubmitEnabled,
                )
            }
        }
    }
}

@Preview(
    widthDp = 672,
    heightDp = 818,
)
@Composable
private fun TaskEditDialogPreview() {
    val stateHolder = retain {
        TaskEditDialogStateHolder(assigneeOptions = listOf(TaskAssignee("티원"), TaskAssignee("젠지")))
    }

    TaskEditDialogContent(
        uiState = stateHolder.uiState,
        onTitleChange = stateHolder::updateTitle,
        onDescriptionChange = stateHolder::updateDescription,
        onTagsChange = stateHolder::updateTags,
        onStatusChange = stateHolder::updateStatus,
        onAssigneeChange = stateHolder::updateAssignee,
        onConfirm = { stateHolder.submit() },
        onDismiss = {},
    )
}


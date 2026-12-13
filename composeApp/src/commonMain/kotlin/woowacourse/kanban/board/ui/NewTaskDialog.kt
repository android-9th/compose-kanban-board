package woowacourse.kanban.board.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kanbanboard.composeapp.generated.resources.Res
import kanbanboard.composeapp.generated.resources.close
import kanbanboard.composeapp.generated.resources.round_account_circle
import org.jetbrains.compose.resources.painterResource
import woowacourse.kanban.board.TaskStatus
import woowacourse.kanban.board.toUiText
import woowacourse.kanban.board.ui.component.KanbanTextField

@Composable
fun NewTaskDialog() {
    val newTaskStateHolder = remember {
        NewTaskStateHolder(
            title = "",
            description = "",
            rawTags = "",
            taskStatus = TaskStatus.TODO,
            usernames = listOf("다이노", "페임스"),
            username = "다이노",
        )
    }
    NewTaskContent(
        title = newTaskStateHolder.title,
        description = newTaskStateHolder.description,
        tags = newTaskStateHolder.rawTags,
        taskStatus = newTaskStateHolder.taskStatus,
        usernames = newTaskStateHolder.usernames,
        username = newTaskStateHolder.username,
        canCreate = newTaskStateHolder.canCreate,
        titleError = newTaskStateHolder.titleError,
        tagsError = newTaskStateHolder.tagError,
        onTitleChange = newTaskStateHolder::onTitleChange,
        onDescriptionChange = newTaskStateHolder::onDescriptionChange,
        onTagsChange = newTaskStateHolder::onTagsChange,
        onTaskStatusChange = newTaskStateHolder::onTaskStatusChange,
        onUsernameChange = newTaskStateHolder::onUsernameChange,
        onCreateTask = newTaskStateHolder::onCreateTask,
        onCancel = newTaskStateHolder::onCancel,
    )
}

@Composable
fun NewTaskContent(
    title: String,
    description: String,
    tags: String,
    taskStatus: TaskStatus,
    usernames: List<String>,
    username: String,
    canCreate: Boolean,
    onTitleChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onTagsChange: (String) -> Unit,
    onTaskStatusChange: (TaskStatus) -> Unit,
    onUsernameChange: (String) -> Unit,
    onCreateTask: () -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier,
    titleError: String? = null,
    tagsError: String? = null,
) {
    Column(modifier = modifier.background(Color.White)) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 28.dp),
        ) {
            Text(
                text = "새 태스크 생성",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = gray900,
            )
            Icon(
                painterResource(Res.drawable.close),
                contentDescription = "닫기",
                tint = gray500,
            )
        }
        HorizontalDivider(thickness = Dp.Hairline, color = gray200)
        Column(
            verticalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier.padding(24.dp),
        ) {
            NewTaskFormField("제목 *") {
                KanbanTextField(
                    value = title,
                    onValueChange = onTitleChange,
                    placeholder = { Text(text = "태스크 제목을 입력하세요") },
                    isError = titleError != null,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            NewTaskFormField("설명") {
                KanbanTextField(
                    value = description,
                    onValueChange = onDescriptionChange,
                    placeholder = { Text(text = "태스크에 대한 자세한 설명을 입력하세요") },
                    singleLine = false,
                    minLines = 5,
                    maxLines = 5,
                    paddingValues = PaddingValues(start = 12.dp, top = 4.dp, end = 12.dp, bottom = 16.dp),
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            NewTaskFormField("태그") {
                KanbanTextField(
                    value = tags,
                    onValueChange = onTagsChange,
                    placeholder = { Text(text = "태그를 쉼표로 구분하여 입력하세요 (예: 버그, 긴급)") },
                    isError = tagsError != null,
                    modifier = Modifier.fillMaxWidth(),
                )
                Text(
                    tagsError ?: "5자 이내의 태그를 최대 5개까지 등록할 수 있습니다.",
                    fontSize = 12.sp,
                    color = if (tagsError != null) red700 else gray700,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp),
                )
            }
            NewTaskFormField("상태 *") {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth().selectableGroup(),
                ) {
                    TaskStatus.entries.forEach {
                        TaskStatusSelectButton(
                            taskStatus = it,
                            isSelected = taskStatus == it,
                            onTaskStatusChange = onTaskStatusChange,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
            NewTaskFormField("담당자 *") {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth().selectableGroup(),
                ) {
                    usernames.forEach {
                        UsernameSelectButton(
                            username = it,
                            isSelected = username == it,
                            onUsernameChange = onUsernameChange,
                            modifier = Modifier.weight(1f),
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
            Row(
                horizontalArrangement = Arrangement.End,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = "취소",
                    modifier = Modifier
                        .semantics { role = Role.Button }
                        .clickable(onClick = onCancel)
                        .background(Color.White, RoundedCornerShape(10.dp))
                        .padding(horizontal = 19.dp, vertical = 10.dp),
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "생성",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White,
                    modifier = Modifier
                        .semantics { role = Role.Button }
                        .clickable(onClick = onCreateTask)
                        .background(if (canCreate) indigo600 else zinc400, RoundedCornerShape(10.dp))
                        .padding(horizontal = 19.dp, vertical = 10.dp),
                )
            }
        }
    }
}

@Composable
private fun NewTaskFormField(label: String, modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(modifier) {
        Text(
            text = label,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = gray700,
            modifier = Modifier.padding(bottom = 8.dp),
        )
        content()
    }
}

@Composable
private fun TaskStatusSelectButton(
    taskStatus: TaskStatus,
    isSelected: Boolean,
    onTaskStatusChange: (TaskStatus) -> Unit,
    modifier: Modifier = Modifier,
) {
    val isSelected = isSelected
    val borderColor = if (isSelected) blue700 else gray200
    val fontColor = if (isSelected) blue700 else gray700
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .border(2.dp, borderColor, RoundedCornerShape(10.dp))
            .selectable(
                selected = isSelected,
                onClick = { onTaskStatusChange(taskStatus) },
                interactionSource = null,
                indication = null,
                role = Role.RadioButton,
            )
            .padding(horizontal = 16.dp, vertical = 14.dp),
    ) {
        Text(text = taskStatus.toUiText(), fontSize = 16.sp, fontWeight = FontWeight.Medium, color = fontColor)
    }
}

@Composable
private fun UsernameSelectButton(username: String, isSelected: Boolean, onUsernameChange: (String) -> Unit, modifier: Modifier = Modifier) {
    val isSelected = isSelected
    val backgroundColor = if (isSelected) indigo50 else Color.White
    val borderColor = if (isSelected) indigo500 else gray200
    Box(
        modifier = modifier
            .background(backgroundColor, RoundedCornerShape(10.dp))
            .border(2.dp, borderColor, RoundedCornerShape(10.dp))
            .selectable(
                selected = isSelected,
                onClick = { onUsernameChange(username) },
                interactionSource = null,
                indication = null,
                role = Role.RadioButton,
            )
            .padding(horizontal = 16.dp, vertical = 14.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(11.dp),
        ) {
            Icon(
                painter = painterResource(Res.drawable.round_account_circle),
                contentDescription = "프로필 이미지",
                tint = neutral500,
            )
            Text(
                text = username,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = gray900,
            )
        }
    }
}

@Preview(widthDp = 672)
@Composable
private fun NewTaskContentPreview() {
    NewTaskContent(
        title = "새로운 작업",
        description = "안녕하세요!",
        tags = "컴포즈, 코틀린",
        taskStatus = TaskStatus.TODO,
        usernames = listOf("다이노", "페임스"),
        username = "다이노",
        canCreate = false,
        onTitleChange = {},
        onDescriptionChange = {},
        onTagsChange = {},
        onTaskStatusChange = {},
        onUsernameChange = {},
        onCreateTask = {},
        onCancel = {},
    )
}

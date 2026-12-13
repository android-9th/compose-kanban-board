package woowacourse.kanban.board.ui.component.dialog

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import woowacourse.kanban.board.model.Task
import woowacourse.kanban.board.model.TaskStatus

@Composable
fun NewTaskDialog(
    onDismiss: () -> Unit,
    onCreate: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val assignees = remember { listOf("다이노", "페임스") }

    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var tagString by remember { mutableStateOf("") }

    var selectedStatus by remember { mutableStateOf(TaskStatus.entries.first()) }
    var selectedAssignee by remember { mutableStateOf(assignees.first()) }

    var isTitleDirty by remember { mutableStateOf(false) }
    val isTitleError by remember {
        derivedStateOf {
            isTitleDirty && !Task.isValidTitle(title)
        }
    }

    val hasTagError by remember {
        derivedStateOf {
            val tags = if (tagString.isBlank()) emptyList() else tagString.split(",").map { it.trim() }

            tags.any { !Task.isValidTag(it) }
        }
    }
    val isTagsError by remember {
        derivedStateOf {
            val tags = if (tagString.isBlank()) emptyList() else tagString.split(",").map { it.trim() }

            !Task.isValidTags(tags) || hasTagError
        }
    }

    val createEnabled by remember {
        derivedStateOf {
            isTitleDirty && !isTitleError && !isTagsError
        }
    }

    NewDialogContent(
        onDismiss = onDismiss,
        onCreate = onCreate,
        title = title,
        onTitleValueChange = {
            isTitleDirty = true
            title = it
        },
        isTitleError = isTitleError,
        description = description,
        tagString = tagString,
        onTagStringChange = { tagString = it },
        onDescriptionChange = { description = it },
        isTagsError = isTagsError,
        hasTagError = hasTagError,
        selectedStatus = selectedStatus,
        onChangeStatue = { selectedStatus = it },
        assignees = assignees,
        selectedAssignee = selectedAssignee,
        onAssigneeChange = { selectedAssignee = it },
        createEnabled = createEnabled,
        modifier = modifier,
    )
}

@Composable
private fun NewDialogContent(
    onDismiss: () -> Unit,
    onCreate: () -> Unit,
    title: String,
    onTitleValueChange: (String) -> Unit,
    isTitleError: Boolean,
    description: String,
    tagString: String,
    onTagStringChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    isTagsError: Boolean,
    hasTagError: Boolean,
    selectedStatus: TaskStatus,
    onChangeStatue: (TaskStatus) -> Unit,
    assignees: List<String>,
    selectedAssignee: String,
    onAssigneeChange: (String) -> Unit,
    createEnabled: Boolean,
    modifier: Modifier = Modifier,
) {
    val tagsErrorMessage =
        if (hasTagError) "태그 형식이 올바르지 않습니다."
        else "태그는 ${Task.MAX_TAG_LENGTH}자 이내로 ${Task.MAX_TAG_SIZE}개까지만 등록할 수 있습니다."

    Dialog(
        onDismissRequest = onDismiss,
    ) {
        Column(
            modifier = modifier
                .clip(RoundedCornerShape(10.dp))
                .background(Color.White),
        ) {
            NewTaskDialogTitle(
                onDismiss = onDismiss,
                modifier = Modifier.fillMaxWidth(),
            )

            HorizontalDivider(modifier = Modifier.fillMaxWidth(), color = Color(0xFFE5E7EB))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
            ) {
                LabelText(
                    text = "제목",
                    isRequired = true,
                )

                Spacer(modifier = Modifier.height(8.dp))

                InputTextFiled(
                    value = title,
                    onValueChange = {
                        onTitleValueChange(it)
                    },
                    maxLines = 1,
                    placeholder = "태스크 제목을 입력하세요",
                    isError = isTitleError,
                    modifier = Modifier.fillMaxWidth(),
                )

                if (isTitleError) {
                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "제목을 입력해 주세요.",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.Red,
                    )
                }

                Spacer(modifier = Modifier.height(26.dp))

                LabelText(text = "설명")

                Spacer(modifier = Modifier.height(8.dp))

                InputTextFiled(
                    value = description,
                    onValueChange = { onDescriptionChange(it) },
                    maxLines = 5,
                    placeholder = "태스크에 대한 자세한 설명을 입력하세요",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(108.dp),
                )

                Spacer(modifier = Modifier.height(24.dp))

                LabelText(text = "태그")

                Spacer(modifier = Modifier.height(8.dp))

                InputTextFiled(
                    value = tagString,
                    onValueChange = { onTagStringChange(it) },
                    maxLines = 1,
                    placeholder = "태그를 쉼표로 구분하여 입력하세요 (예 : 버그, 긴급)",
                    isError = isTagsError,
                    modifier = Modifier.fillMaxWidth(),
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = if (isTagsError) tagsErrorMessage
                    else "${Task.MAX_TAG_LENGTH}자 이내의 태그를 최대 ${Task.MAX_TAG_SIZE}개까지 등록할 수 있습니다.",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    color = if (isTagsError) Color.Red else Color.Black,
                )

                Spacer(modifier = Modifier.height(24.dp))

                LabelText(
                    text = "상태",
                    isRequired = true,
                )

                Spacer(modifier = Modifier.height(8.dp))

                TaskStatusSelector(
                    selectedStatus = selectedStatus,
                    onClick = { onChangeStatue(it) },
                    modifier = Modifier.fillMaxWidth(),
                )

                Spacer(modifier = Modifier.height(24.dp))

                LabelText(
                    text = "담당자",
                    isRequired = true,
                )

                Spacer(modifier = Modifier.height(8.dp))

                AssigneeSelector(
                    assignees = assignees,
                    selectedAssignee = selectedAssignee,
                    onClick = { onAssigneeChange(it) },
                    modifier = Modifier.fillMaxWidth(),
                )

                Spacer(modifier = Modifier.height(24.dp))

                HorizontalDivider(modifier = Modifier.fillMaxWidth(), color = Color(0xFFE5E7EB))

                Spacer(modifier = Modifier.height(8.dp))

                ActionButtons(
                    onCancel = onDismiss,
                    onCreate = onCreate,
                    createEnabled = createEnabled,
                    modifier = Modifier
                        .align(Alignment.End),
                )
            }
        }
    }
}

@Composable
private fun LabelText(
    text: String,
    modifier: Modifier = Modifier,
    isRequired: Boolean = false,
) {
    Text(
        text = text + if (isRequired) "*" else "",
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        modifier = modifier,
    )
}

@Composable
private fun InputTextFiled(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String? = null,
    maxLines: Int = Int.MAX_VALUE,
    isError: Boolean = false,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        maxLines = maxLines,
        shape = RoundedCornerShape(10.dp),
        modifier = modifier,
        placeholder = {
            if (!placeholder.isNullOrBlank()) {
                Text(
                    text = placeholder,
                    fontSize = 16.sp,
                )
            }
        },
        colors = TextFieldDefaults.colors(
            cursorColor = Color.Black,
            unfocusedContainerColor = Color.White,
            focusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Black,
            unfocusedIndicatorColor = Color.DarkGray,
            errorContainerColor = Color.White,
            errorIndicatorColor = Color.Red,
            errorTextColor = Color.Red,
        ),
        isError = isError,
        trailingIcon = {
            if (isError) {
                Icon(
                    imageVector = Icons.Default.Warning,
                    tint = Color.Red,
                    contentDescription = "입력 값 에러",
                )
            }
        },
    )
}

@Composable
private fun NewTaskDialogTitle(
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .padding(vertical = 28.dp, horizontal = 24.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = "새 태스크 생성",
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
        )

        Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "다이얼로그 닫기",
            modifier = Modifier
                .size(20.dp)
                .clickable(onClick = onDismiss),
        )
    }
}

@Preview(widthDp = 700, heightDp = 900)
@Composable
private fun NewDialogContentPreview() {
    val assignees = listOf("다이노", "페임스")

    NewDialogContent(
        onDismiss = { },
        onCreate = { },
        title = "로그인 화면 구현",
        onTitleValueChange = { },
        isTitleError = false,
        description = "이메일과 비밀번호로 로그인하는 화면을 만든다.",
        tagString = "기능, 긴급",
        onTagStringChange = { },
        onDescriptionChange = { },
        isTagsError = false,
        hasTagError = false,
        selectedStatus = TaskStatus.IN_PROGRESS,
        onChangeStatue = { },
        assignees = assignees,
        selectedAssignee = assignees.first(),
        onAssigneeChange = { },
        createEnabled = true,
        modifier = Modifier.background(Color.White),
    )
}

@Preview(widthDp = 700, heightDp = 900)
@Composable
private fun NewDialogContentErrorPreview() {
    val assignees = listOf("다이노", "페임스")

    NewDialogContent(
        onDismiss = { },
        onCreate = { },
        title = "",
        onTitleValueChange = { },
        isTitleError = true,
        description = "",
        tagString = ",,,,,",
        onTagStringChange = { },
        onDescriptionChange = { },
        isTagsError = true,
        hasTagError = true,
        selectedStatus = TaskStatus.TODO,
        onChangeStatue = { },
        assignees = assignees,
        selectedAssignee = assignees.last(),
        onAssigneeChange = { },
        createEnabled = false,
        modifier = Modifier.background(Color.White),
    )
}

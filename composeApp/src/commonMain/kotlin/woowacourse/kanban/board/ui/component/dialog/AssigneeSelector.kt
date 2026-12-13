package woowacourse.kanban.board.ui.component.dialog

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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

@Composable
fun AssigneeSelector(
    assignees: List<String>,
    selectedAssignee: String,
    onClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        assignees.forEach { assignee ->
            AssigneeOption(
                assignee = assignee,
                selected = selectedAssignee == assignee,
                onClick = { onClick(assignee) },
                modifier = Modifier.width(200.dp)
            )
        }
    }
}

@Composable
private fun AssigneeOption(
    assignee: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(if (selected) Color(0xFFEFF6FF) else Color.White)
            .clickable(onClick = onClick)
            .border(
                width = 2.dp,
                shape = RoundedCornerShape(10.dp),
                color = if (selected) Color(0xFF1447E6) else Color(0xFFE5E7EB),
            )
            .padding(start = 16.dp, top = 22.dp, bottom = 22.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Icon(
            imageVector = Icons.Default.AccountCircle,
            contentDescription = "담당자 프로필 이미지",
            tint = Color(0xFF838383),
            modifier = Modifier.size(24.dp)
        )

        Text(
            text = assignee,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
        )
    }
}

@Preview
@Composable
private fun AssigneeOptionPreview() {
    Row {
        AssigneeOption(
            assignee = "원태인",
            selected = true,
            onClick = { },
            modifier = Modifier.width(150.dp),
        )

        Spacer(modifier = Modifier.width(5.dp))

        AssigneeOption(
            assignee = "구자욱",
            selected = false,
            onClick = { },
            modifier = Modifier.width(150.dp),
        )
    }
}

@Preview(widthDp = 700)
@Composable
private fun AssigneeSelectorPreview() {
    val assignees = listOf("원태인", "구자욱", "볼트")
    var selectedAssignee by remember { mutableStateOf(assignees.first()) }

    AssigneeSelector(
        assignees = assignees,
        selectedAssignee = selectedAssignee,
        onClick = { selectedAssignee = it },
    )
}

package woowacourse.kanban.board.ui.shared

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import kanbanboard.composeapp.generated.resources.Res
import kanbanboard.composeapp.generated.resources.ic_default_profile_circle_24
import org.jetbrains.compose.resources.painterResource

@Composable
fun ProfileIcon(
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
) {
    Icon(
        painter = defaultProfileIconPainter(),
        tint = Color.DefaultProfileIcon,
        contentDescription = null,
        modifier = modifier.size(size),
    )
}

@Composable
fun ProfileIcon(
    imageUrl: String,
    modifier: Modifier = Modifier,
) {
    AsyncImage(
        model = imageUrl,
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = modifier
            .clip(CircleShape),
        error = defaultProfileIconPainter(),
        placeholder = defaultProfileIconPainter(),
    )
}

@Composable
private fun defaultProfileIconPainter(): Painter =
    painterResource(Res.drawable.ic_default_profile_circle_24)

@Preview
@Composable
fun ProfileIconPreview_Default() {
    ProfileIcon(modifier = Modifier.size(24.dp))
}

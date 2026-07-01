package com.thirfir.core.designsystem.component.loading

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.thirfir.core.designsystem.theme.QDealTheme

@Composable
fun SkeletonItem(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(8.dp),
    baseColor: Color = QDealTheme.colors.gray100,
    highlightColor: Color = QDealTheme.colors.gray200,
) {

    val transition = rememberInfiniteTransition(label = "skeletonTransition")
    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1_200,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "skeletonProgress"
    )

    Spacer(
        modifier = modifier
            .clip(shape)
            .drawWithCache {
                val shimmerWidth = size.width * .75f
                val startX = (size.width + shimmerWidth * 2f) * progress - shimmerWidth
                val brush = Brush.linearGradient(
                    colors = listOf(
                        baseColor,
                        highlightColor,
                        baseColor
                    ),
                    start = Offset(startX, 0f),
                    end = Offset(startX + shimmerWidth, size.height)
                )

                onDrawBehind {
                    drawRect(brush)
                }
            }
    )
}

@Composable
@Preview(showBackground = true)
private fun SkeletonItemPreview() {
    QDealTheme {
        SkeletonItem(
            modifier = Modifier.size(
                width = 240.dp,
                height = 24.dp
            )
        )
    }
}

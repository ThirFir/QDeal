package com.thirfir.core.designsystem.component.button

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonElevation
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.thirfir.core.designsystem.theme.QDealTheme

@Composable
fun QDealFilledButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = RoundedCornerShape(10.dp),
    colors: ButtonColors = ButtonColors(
        contentColor = QDealTheme.colors.white,
        containerColor = QDealTheme.colors.blue500,
        disabledContentColor = QDealTheme.colors.white,
        disabledContainerColor = QDealTheme.colors.blue400
    ),
    elevation: ButtonElevation? = ButtonDefaults.buttonElevation(),
    border: BorderStroke? = null,
    contentPadding: PaddingValues = PaddingValues(vertical = 12.dp, horizontal = 16.dp),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable (RowScope.() -> Unit)
) {

    Button(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        shape = shape,
        colors = colors,
        elevation = elevation,
        border = border,
        contentPadding = contentPadding,
        interactionSource = interactionSource,
        content = content
    )
}

@Composable
fun QDealFilledButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = QDealTheme.typography.bodyMedium.copy(
        fontWeight = FontWeight.SemiBold
    ),
    enabled: Boolean = true,
    shape: Shape = RoundedCornerShape(10.dp),
    colors: ButtonColors = ButtonColors(
        contentColor = QDealTheme.colors.white,
        containerColor = QDealTheme.colors.blue500,
        disabledContentColor = QDealTheme.colors.white,
        disabledContainerColor = QDealTheme.colors.blue300
    ),
    elevation: ButtonElevation? = ButtonDefaults.buttonElevation(),
    border: BorderStroke? = null,
    contentPadding: PaddingValues = PaddingValues(vertical = 14.dp, horizontal = 16.dp),
    interactionSource: MutableInteractionSource? = null,
) {

    Button(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        shape = shape,
        colors = colors,
        elevation = elevation,
        border = border,
        contentPadding = contentPadding,
        interactionSource = interactionSource,
    ) {
        Text(
            text = text,
            style = textStyle
        )
    }
}

@Composable
@Preview(name = "일반")
private fun QDealFilledButtonPreview() {
    QDealFilledButton(
        text = "구매 링크",
        onClick = {},
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
@Preview(name = "비활성화")
private fun QDealFilledDisabledButtonPreview() {
    QDealFilledButton(
        text = "구매 링크",
        onClick = {},
        enabled = false,
        modifier = Modifier.fillMaxWidth()
    )
}
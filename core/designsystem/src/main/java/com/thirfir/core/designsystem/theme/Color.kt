package com.thirfir.core.designsystem.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val LocalQDealColor = staticCompositionLocalOf {
    QDealColor()
}

data class QDealColor(
    val blue50: Color = Color(0xFFEAF4FF),
    val blue100: Color = Color(0xFFD8EAFF),
    val blue200: Color = Color(0xFFB6D6FF),
    val blue300: Color = Color(0xFF84BAFF),
    val blue400: Color = Color(0xFF4C99FF),
    val blue500: Color = Color(0xFF0A7AFF),
    val blue600: Color = Color(0xFF006BE6),
    val blue700: Color = Color(0xFF0057BF),
    val blue800: Color = Color(0xFF064999),
    val blue900: Color = Color(0xFF0A3E7A),

    val red50: Color = Color(0xFFFFF1F3),
    val red100: Color = Color(0xFFFFDDE4),
    val red200: Color = Color(0xFFFFBBC8),
    val red300: Color = Color(0xFFFF8AA1),
    val red400: Color = Color(0xFFFF4F72),
    val red500: Color = Color(0xFFFF2D55),
    val red600: Color = Color(0xFFE9163F),
    val red700: Color = Color(0xFFC70C32),
    val red800: Color = Color(0xFFA20D2D),
    val red900: Color = Color(0xFF86122B),
    
    val orange50: Color = Color(0xFFFFF3E8),
    val orange100: Color = Color(0xFFFFE2C2),
    val orange200: Color = Color(0xFFFFC58A),
    val orange300: Color = Color(0xFFFFA047),
    val orange400: Color = Color(0xFFFF861F),
    val orange500: Color = Color(0xFFFF6A00),
    val orange600: Color = Color(0xFFE85D00),
    val orange700: Color = Color(0xFFC24C00),
    val orange800: Color = Color(0xFF9B3F05),
    val orange900: Color = Color(0xFF7D3509),

    val green50: Color = Color(0xFFEAFBF5),
    val green100: Color = Color(0xFFD2F6E8),
    val green200: Color = Color(0xFFA8EBD4),
    val green300: Color = Color(0xFF73D9BA),
    val green400: Color = Color(0xFF3DC39C),
    val green500: Color = Color(0xFF12A77F),
    val green600: Color = Color(0xFF078866),
    val green700: Color = Color(0xFF086D55),
    val green800: Color = Color(0xFF0B5747),
    val green900: Color = Color(0xFF0C493D),

    val purple50: Color = Color(0xFFF5F0FF),
    val purple100: Color = Color(0xFFEBDDFF),
    val purple200: Color = Color(0xFFD8BEFF),
    val purple300: Color = Color(0xFFBD90FF),
    val purple400: Color = Color(0xFF9F5CFF),
    val purple500: Color = Color(0xFF853BFF),
    val purple600: Color = Color(0xFF7225E8),
    val purple700: Color = Color(0xFF5F18C8),
    val purple800: Color = Color(0xFF4F17A2),
    val purple900: Color = Color(0xFF421782),

    val gray50: Color = Color(0xFFF8FAFC),
    val gray100: Color = Color(0xFFF1F5F9),
    val gray200: Color = Color(0xFFE5EAF0),
    val gray300: Color = Color(0xFFD3DAE3),
    val gray400: Color = Color(0xFFAEB8C4),
    val gray500: Color = Color(0xFF8A95A3),
    val gray600: Color = Color(0xFF687382),
    val gray700: Color = Color(0xFF4A5564),
    val gray800: Color = Color(0xFF2F3845),
    val gray900: Color = Color(0xFF171C24),

    val white: Color = Color(0xFFFFFFFF),
    val black: Color = Color(0xFF000000),
)

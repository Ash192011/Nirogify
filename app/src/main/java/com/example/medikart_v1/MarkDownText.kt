package com.example.medikart_v1

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.TextUnit

@Composable
fun MarkdownText(text: String, modifier: Modifier = Modifier, fontSize: TextUnit, color: Color) {
    val parts = text.split("**")
    Text(
        modifier = modifier,
        fontSize = fontSize,
        color = color,
        text = buildAnnotatedString {
            parts.forEachIndexed { index, part ->
                if (index % 2 == 1) { // Odd parts are bold
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                        append(part)
                    }
                } else { // Even parts are regular
                    append(part)
                }
            }
        }
    )
}
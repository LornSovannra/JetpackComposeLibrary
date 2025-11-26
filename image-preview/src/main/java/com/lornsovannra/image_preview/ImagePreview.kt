package com.lornsovannra.image_preview

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text
import androidx.compose.ui.text.style.TextAlign

@Composable
fun ImagePreview(
    greetingText: String,
    textModifier: Modifier = Modifier,
    containerModifier: Modifier = Modifier,
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = containerModifier,
    ) {
        Text(
            text = greetingText,
            textAlign = TextAlign.Center,
            modifier = textModifier
        )
    }
}
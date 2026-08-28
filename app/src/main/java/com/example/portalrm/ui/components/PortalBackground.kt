package com.example.portalrm.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.portalrm.ui.theme.PortalGreen
import com.example.portalrm.ui.theme.SpaceBlack
import com.example.portalrm.ui.theme.ToxicGreen

@Composable
fun PortalBackground(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.radialGradient(
                    colors = listOf(
                        ToxicGreen.copy(alpha = 0.3f),
                        PortalGreen.copy(alpha = 0.1f),
                        SpaceBlack
                    )
                )
            )
    ) {
        content()
    }
}

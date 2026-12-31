package io.github.thelacspace.lucide

import androidx.compose.foundation.Image
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.unit.Density
import io.github.thelacspace.lucide.all.Minus
import kotlin.test.Test
import kotlin.test.assertEquals

class IconColorTest {

    @Test
    fun iconUsesTheConfiguredColor() {
        var config by mutableStateOf(LucideIconConfig())
        val scene = ImageComposeScene(24, 24, Density(1f)) {
            CompositionLocalProvider(LocalLucideIconConfig provides config) {
                Image(LucideIcons.All.Minus, contentDescription = null)
            }
        }
        // The middle of the icon is on the line of the minus sign.
        fun middle(frame: Long) = scene.render(frame).toComposeImageBitmap().toPixelMap()[12, 12]

        try {
            assertEquals(Color.Black, middle(0))
            // A changed color must rebuild the remembered vector.
            config = LucideIconConfig(color = Color.Red)
            assertEquals(Color.Red, middle(1_000_000_000))
        } finally {
            scene.close()
        }
    }
}

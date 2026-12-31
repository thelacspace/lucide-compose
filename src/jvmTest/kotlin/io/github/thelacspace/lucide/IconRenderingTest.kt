package io.github.thelacspace.lucide

import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.PaintingStyle
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.VectorPath
import androidx.compose.ui.graphics.vector.toPath
import androidx.compose.ui.unit.dp
import org.jetbrains.skia.Data
import org.jetbrains.skia.Surface
import org.jetbrains.skia.svg.SVGDOM
import java.io.File
import kotlin.math.abs
import kotlin.test.Test
import kotlin.test.assertTrue

/** Pixels per SVG unit. */
private const val SCALE = 4
private const val SIZE = 24 * SCALE

/** A pixel differs when its opacity is off by more than this, which ignores antialiasing. */
private const val ALPHA_TOLERANCE = 96

/**
 * Skia's SVG reader leaves a pinhole (12 pixels) in a dot smaller than the stroke, so allow a few.
 * Any missing or misplaced shape differs by far more.
 */
private const val MAX_DIFFERENT_PIXELS = 16

/**
 * Draws every icon twice, from Lucide's SVG file with Skia's own SVG reader and from the generated
 * Kotlin with Compose, and compares the two. Run it with `-PlucideIconsDir=<lucide>/icons`.
 */
class IconRenderingTest {

    @Test
    fun generatedIconsLookLikeTheirSvg() {
        val directory = System.getProperty("lucideIconsDir")
        if (directory == null) {
            println("Skipped: pass -PlucideIconsDir to compare the icons with Lucide's SVG files.")
            return
        }
        val svgFiles = File(directory).listFiles { file -> file.extension == "svg" }.orEmpty().sorted()
        assertTrue(svgFiles.isNotEmpty(), "No SVG files in $directory")

        val icons = LucideMetadata.allIcons.associateBy { it.name }
        val failures = svgFiles.mapNotNull { file ->
            val name = file.nameWithoutExtension.split("-")
                .joinToString("") { part -> part.replaceFirstChar { it.uppercase() } }
            val icon = icons[name] ?: return@mapNotNull "$name: not generated"

            val expected = renderSvg(file)
            val actual = renderIcon(icon.definition)
            val different = expected.indices.count { abs(expected[it] - actual[it]) > ALPHA_TOLERANCE }
            if (different > MAX_DIFFERENT_PIXELS) "$name: $different pixels differ" else null
        }

        println("Compared ${svgFiles.size} icons, ${failures.size} differ.")
        assertTrue(failures.isEmpty(), "${failures.size} icons differ:\n" + failures.joinToString("\n"))
    }

    private fun renderSvg(file: File): IntArray {
        val svg = file.readText().replace("currentColor", "#000000")
        val surface = Surface.makeRasterN32Premul(SIZE, SIZE)
        surface.canvas.scale(SCALE.toFloat(), SCALE.toFloat())
        SVGDOM(Data.makeFromBytes(svg.toByteArray())).render(surface.canvas)
        return alphaOf(surface.makeImageSnapshot().toComposeImageBitmap())
    }

    private fun renderIcon(definition: LucideIconDefinition): IntArray {
        val vector = ImageVector.Builder(definition.name, 24.dp, 24.dp, 24f, 24f)
            .apply { definition.paths(this, 2f) }
            .build()
        val bitmap = ImageBitmap(SIZE, SIZE)
        val canvas = Canvas(bitmap)
        canvas.scale(SCALE.toFloat(), SCALE.toFloat())

        vector.root.forEach { node ->
            node as VectorPath
            val paint = Paint().apply {
                style = PaintingStyle.Stroke
                color = Color.Black
                strokeWidth = node.strokeLineWidth
                strokeCap = node.strokeLineCap
                strokeJoin = node.strokeLineJoin
            }
            canvas.drawPath(node.pathData.toPath(), paint)
        }
        return alphaOf(bitmap)
    }

    private fun alphaOf(bitmap: ImageBitmap): IntArray {
        val pixels = IntArray(SIZE * SIZE)
        bitmap.readPixels(pixels)
        return IntArray(pixels.size) { pixels[it] ushr 24 }
    }
}

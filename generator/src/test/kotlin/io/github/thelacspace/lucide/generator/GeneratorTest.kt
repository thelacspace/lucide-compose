package io.github.thelacspace.lucide.generator

import java.io.File
import java.nio.file.Files
import java.time.LocalDate
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class GeneratorTest {

    private val testDataDir = File("../generator/test-data")
    private val templateDir = File("../generator/templates")
    private lateinit var tempOutputDir: File
    private lateinit var generator: LucideGenerator

    @BeforeTest
    fun setup() {
        tempOutputDir = Files.createTempDirectory("lucide-gen-test").toFile()
        generator = LucideGenerator(testDataDir, tempOutputDir, templateDir, "1.16.0")
    }

    @AfterTest
    fun teardown() {
        tempOutputDir.deleteRecursively()
    }

    @Test
    fun testToPascalCase() {
        with(generator) {
            assertEquals("Trophy", "trophy".toPascalCase())
            assertEquals("TriangleAlert", "triangle-alert".toPascalCase())
            assertEquals("TriangleDashed", "triangle_dashed".toPascalCase())
            assertEquals("MultiWordName", "multi word name".toPascalCase())
        }
    }

    @Test
    fun testParseIconMetadata() {
        val json = """
            {
              "tags": ["prize", "sports"],
              "categories": ["sports", "gaming"]
            }
        """.trimIndent()
        val metadata = generator.parseIconMetadata(json)
        assertEquals(listOf("prize", "sports"), metadata.tags)
        assertEquals(listOf("sports", "gaming"), metadata.categories)
    }

    @Test
    fun testConvertPathDataToCompose() {
        val d = "M 2,2 L 10,10 Z"
        val expected = """
            moveTo(2f, 2f)
            lineTo(10f, 10f)
            close()
        """.trimIndent()
        assertEquals(expected, generator.convertPathDataToCompose(d))
    }

    @Test
    fun testParseSvg() {
        // Test with trophy.svg which should exist in test-data
        val trophySvg = File(testDataDir, "svg/trophy.svg")
        assertTrue(trophySvg.exists(), "trophy.svg should exist in test-data")

        val paths = generator.parseSvg(trophySvg)
        assertTrue(paths.isNotEmpty(), "Should parse at least one path from trophy.svg")
    }

    @Test
    fun testRectWithOnlyRxHasRoundCorners() {
        val path = generator.parseSvg(svg("""<rect width="18" height="18" x="3" y="3" rx="2" />""")).single()
        assertTrue(path.contains("a 2.0,2.0"), path)
    }

    @Test
    fun testEllipseIsNotDropped() {
        val path = generator.parseSvg(svg("""<ellipse cx="12" cy="5" rx="9" ry="3" />""")).single()
        assertTrue(path.startsWith("M 3.0,5.0 a 9.0,3.0"), path)
    }

    @Test
    fun testUnsupportedElementFails() {
        assertFailsWith<IllegalStateException> { generator.parseSvg(svg("<g />")) }
    }

    @Test
    fun testNamesDifferingOnlyByCaseKeepBothFiles() {
        val source = File(tempOutputDir, "source").apply { mkdirs() }
        val shape = """<svg><path d="M 1 1 L 2 2" /></svg>"""
        File(source, "letter-s.svg").writeText(shape)
        File(source, "letters.svg").writeText(shape)
        File(source, "letter-s.json").writeText("{}")
        File(source, "letters.json").writeText("{}")

        LucideGenerator(source, tempOutputDir, templateDir, "1.0.0").generate()

        assertEquals(2, File(tempOutputDir, "all").listFiles()?.size)
    }

    @Test
    fun testEmptySourceKeepsExistingOutput() {
        val existing = File(tempOutputDir, "all/Keep.kt").apply { parentFile.mkdirs(); writeText("") }
        val source = File(tempOutputDir, "empty").apply { mkdirs() }

        assertFailsWith<IllegalArgumentException> {
            LucideGenerator(source, tempOutputDir, templateDir, "1.0.0").generate()
        }
        assertTrue(existing.exists())
    }

    @Test
    fun testExtendsAndGroupMarkersAreResolved() {
        val source = File(tempOutputDir, "upstream/icons").apply { mkdirs() }
        val groups = File(tempOutputDir, "upstream/groups").apply { mkdirs() }
        File(groups, "plus.json").writeText("""{"tags": ["add"]}""")
        val shape = """<svg><path d="M 1 1 L 2 2" /></svg>"""
        File(source, "clock.svg").writeText(shape)
        File(source, "clock.json").writeText("""{"tags": ["time"], "categories": ["devices"]}""")
        File(source, "clock-plus.svg").writeText(shape)
        File(source, "clock-plus.json").writeText(
            """{"tags": ["${'$'}extends:clock", "${'$'}group:plus"], "categories": ["${'$'}extends:clock"]}"""
        )

        LucideGenerator(source, tempOutputDir, templateDir, "1.0.0").generate()

        val metadata = File(tempOutputDir, "metadata/LucideMetadata0.kt").readText()
        assertTrue(metadata.contains(""""ClockPlus", listOf("time", "add"), listOf("devices")"""), metadata)
    }

    @Test
    fun testAliasesKeepOldNames() {
        val source = File(tempOutputDir, "aliased").apply { mkdirs() }
        val shape = """<svg><path d="M 1 1 L 2 2" /></svg>"""
        File(source, "house.svg").writeText(shape)
        File(source, "house.json").writeText(
            """{"categories": ["home"], "aliases": [
                {"name": "home", "deprecated": true},
                {"name": "dwelling"},
                {"name": "hut", "deprecated": true}
            ]}"""
        )
        File(source, "hut.svg").writeText(shape)
        File(source, "hut.json").writeText("{}")

        LucideGenerator(source, tempOutputDir, templateDir, "1.0.0").generate()

        val icon = File(tempOutputDir, "all/House.kt").readText()
        assertTrue(icon.contains("LucideIcons.All.Home: ImageVector"), icon)
        assertTrue(icon.contains("@Composable get() = House\n"), icon)
        assertTrue(icon.contains("LucideIcons.All.Dwelling: ImageVector"), "Unflagged aliases count too")
        assertTrue("LucideIcons.All.Hut" !in icon, "A current icon wins over an alias")
        assertTrue(File(tempOutputDir, "categories/Home.kt").readText().contains("val Home: ImageVector"))
    }

    @Test
    fun testOldNameWarnsThenFailsThenIsRemoved() {
        val source = File(tempOutputDir, "renamed").apply { mkdirs() }
        File(source, "house.svg").writeText("""<svg><path d="M 1 1 L 2 2" /></svg>""")
        val metadata = File(source, "house.json")
        val aliasFile = File(tempOutputDir, "aliases.json")

        fun generateOn(date: String): String {
            LucideGenerator(source, tempOutputDir, templateDir, "1.0.0", aliasFile, LocalDate.parse(date))
                .generate()
            return File(tempOutputDir, "all/House.kt").readText()
        }

        metadata.writeText("""{"aliases": [{"name": "home"}]}""")
        val first = generateOn("2026-01-01")
        assertTrue(first.contains("DeprecationLevel.WARNING"), first)
        assertTrue(first.contains("Compile error from 2026-07-01, removed from 2026-10-01."), first)

        // Lucide dropping the alias does not shorten the schedule.
        metadata.writeText("{}")
        val later = generateOn("2026-07-01")
        assertTrue(later.contains("DeprecationLevel.ERROR"), later)
        assertTrue(later.contains("LucideIcons.All.Home:"), later)

        metadata.writeText("""{"aliases": [{"name": "home"}]}""")
        val expired = generateOn("2026-10-01")
        assertTrue("LucideIcons.All.Home" !in expired, expired)
    }

    @Test
    fun testUnknownPathDataFails() {
        listOf(
            "M 1 1 B 2 2",        // unknown command
            "M 1e-5 1",           // exponent
            "M 1 1 L 2",          // missing number
            "M 1 1 Z 2 2",        // numbers after close
            "M 1 1 a 2 2 0 012 2 2", // flags written together
            "M 1 1 # L 2 2"       // stray text
        ).forEach { d ->
            assertFailsWith<IllegalStateException>(d) { generator.convertPathDataToCompose(d) }
        }
    }

    @Test
    fun testRepeatedArgumentsAreKept() {
        assertEquals(
            "moveTo(1f, 1f)\nlineTo(2f, 2f)\nlineToRelative(-.5f, .5f)\nlineToRelative(1f, 0f)",
            generator.convertPathDataToCompose("M1 1 2 2l-.5.5 1 0")
        )
    }

    @Test
    fun testUnknownSvgAttributeFails() {
        listOf(
            """<path d="M 1 1" transform="rotate(45)" />""",
            """<circle cx="12" cy="12" r="9" fill="currentColor" />""",
            """<path d="M 1 1"><animate /></path>"""
        ).forEach { body ->
            assertFailsWith<IllegalStateException>(body) { generator.parseSvg(svg(body)) }
        }
        val scaled = File(tempOutputDir, "scaled.svg").apply { writeText("""<svg viewBox="0 0 48 48" />""") }
        assertFailsWith<IllegalStateException> { generator.parseSvg(scaled) }
    }

    @Test
    fun testBrokenOrMissingMetadataKeepsExistingOutput() {
        val existing = File(tempOutputDir, "all/Keep.kt").apply { parentFile.mkdirs(); writeText("") }
        val source = File(tempOutputDir, "broken").apply { mkdirs() }
        File(source, "house.svg").writeText("""<svg><path d="M 1 1 L 2 2" /></svg>""")

        fun generate() = LucideGenerator(source, tempOutputDir, templateDir, "1.0.0").generate()

        assertFailsWith<IllegalArgumentException> { generate() }
        File(source, "house.json").writeText("{ not json")
        assertFailsWith<IllegalStateException> { generate() }
        assertTrue(existing.exists())
    }

    private fun svg(body: String) =
        File(tempOutputDir, "shape.svg").apply { writeText("<svg>$body</svg>") }

    @Test
    fun testFullGenerationFlow() {
        // We need to merge svg and JSON into one directory for the generator to pick them up
        val combinedDir = Files.createTempDirectory("lucide-combined").toFile()
        try {
            File(testDataDir, "svg").listFiles()?.forEach { it.copyTo(File(combinedDir, it.name)) }
            File(testDataDir, "json").listFiles()?.forEach { it.copyTo(File(combinedDir, it.name)) }

            val gen = LucideGenerator(combinedDir, tempOutputDir, templateDir, "1.16.0")
            gen.generate()

            // Verify some files exist
            assertTrue(File(tempOutputDir, "all/Trophy.kt").exists())
            assertTrue(File(tempOutputDir, "all/Triangle.kt").exists())
            assertTrue(File(tempOutputDir, "all/TriangleAlert.kt").exists())
            assertTrue(File(tempOutputDir, "all/TriangleDashed.kt").exists())

            assertTrue(File(tempOutputDir, "categories/Sports.kt").exists())
            assertTrue(File(tempOutputDir, "categories/Gaming.kt").exists())

            assertTrue(File(tempOutputDir, "LucideIcons.kt").exists())
            assertTrue(File(tempOutputDir, "LucideMetadata.kt").exists())
            assertTrue(
                File(tempOutputDir, "metadata/LucideMetadata0.kt").exists(),
                "Should generate chunk file in metadata dir"
            )

            // Verify content of one file
            val trophyContent = File(tempOutputDir, "all/Trophy.kt").readText()
            assertTrue(
                trophyContent.contains("public val LucideIcons.All.Trophy: ImageVector"),
                "Should contain ImageVector declaration"
            )
            assertTrue(trophyContent.contains("lucidePath"), "Should contain lucidePath calls")

            val metadataContent = File(tempOutputDir, "LucideMetadata.kt").readText()
            assertTrue(
                metadataContent.contains("import io.github.thelacspace.lucide.metadata.*"),
                "Main metadata should import chunks"
            )
            assertTrue(
                metadataContent.contains("lucideMetadata0"),
                "Main metadata should reference chunk0"
            )
        } finally {
            combinedDir.deleteRecursively()
        }
    }
}

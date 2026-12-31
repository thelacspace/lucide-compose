package io.github.thelacspace.lucide.generator

import com.github.jknack.handlebars.Handlebars
import com.github.jknack.handlebars.io.FileTemplateLoader
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.w3c.dom.Element
import java.io.File
import java.time.LocalDate
import javax.xml.parsers.DocumentBuilderFactory

data class IconMetadata(
    val tags: List<String> = emptyList(),
    val categories: List<String> = emptyList(),
    val aliases: List<String> = emptyList()
)

class LucideGenerator(
    private val sourceDir: File,
    private val outputDir: File,
    private val templateDir: File,
    private val version: String,
    private val aliasFile: File = File(outputDir, "aliases.json"),
    private val today: LocalDate = LocalDate.now()
) {
    private val handlebars = Handlebars(FileTemplateLoader(templateDir, ".hbs"))

    private companion object {
        val MARKER = Regex("^\\$[a-zA-Z]+:")

        // Anything not listed here stops the generator, so a change in Lucide's files
        // cannot quietly produce a wrong icon.
        val ROOT_ATTRIBUTES = mapOf(
            "width" to "24",
            "height" to "24",
            "viewBox" to "0 0 24 24",
            "fill" to "none",
            "stroke" to "currentColor",
            "stroke-width" to "2",
            "stroke-linecap" to "round",
            "stroke-linejoin" to "round"
        )
        val SHAPE_ATTRIBUTES = mapOf(
            "path" to setOf("d"),
            "circle" to setOf("cx", "cy", "r", "fill"),
            "ellipse" to setOf("cx", "cy", "rx", "ry"),
            "rect" to setOf("x", "y", "width", "height", "rx", "ry"),
            "line" to setOf("x1", "y1", "x2", "y2"),
            "polyline" to setOf("points"),
            "polygon" to setOf("points")
        )

        val PATH_TOKEN = Regex("([a-zA-Z])|([-+]?\\d*\\.?\\d+)")

        /** SVG path command to the PathBuilder function and its number of arguments. */
        val PATH_COMMANDS = mapOf(
            "M" to ("moveTo" to 2), "m" to ("moveToRelative" to 2),
            "L" to ("lineTo" to 2), "l" to ("lineToRelative" to 2),
            "H" to ("horizontalLineTo" to 1), "h" to ("horizontalLineToRelative" to 1),
            "V" to ("verticalLineTo" to 1), "v" to ("verticalLineToRelative" to 1),
            "C" to ("curveTo" to 6), "c" to ("curveToRelative" to 6),
            "S" to ("reflectiveCurveTo" to 4), "s" to ("reflectiveCurveToRelative" to 4),
            "Q" to ("quadTo" to 4), "q" to ("quadToRelative" to 4),
            "T" to ("reflectiveQuadTo" to 2), "t" to ("reflectiveQuadToRelative" to 2),
            "A" to ("arcTo" to 7), "a" to ("arcToRelative" to 7),
            "Z" to ("close" to 0), "z" to ("close" to 0)
        )
    }

    fun generate() {
        val svgFiles = sourceDir.listFiles { file -> file.extension == "svg" } ?: emptyArray()
        // Check the input before deleting anything, so a wrong path cannot wipe the library.
        require(svgFiles.isNotEmpty()) { "No SVG files found in ${sourceDir.absolutePath}" }

        val jsonFiles = sourceDir.listFiles { file -> file.extension == "json" }
            ?.associateBy { it.nameWithoutExtension } ?: emptyMap()

        println("Found ${svgFiles.size} icons.")

        val withoutMetadata = svgFiles.map { it.nameWithoutExtension }.filter { it !in jsonFiles }
        require(withoutMetadata.isEmpty()) {
            "No metadata file for ${withoutMetadata.size} icons, such as ${withoutMetadata.first()}"
        }

        val rawMetadata = jsonFiles.mapValues { readMetadata(it.value) }
        // Lucide keeps tag groups in a folder next to the icons folder.
        val groups = File(sourceDir.absoluteFile.parentFile, "groups")
            .listFiles { file -> file.extension == "json" }
            ?.associate { it.nameWithoutExtension to readMetadata(it).tags }
            ?: emptyMap()

        prepareOutputDirectories()

        val categoryMap = mutableMapOf<String, MutableList<String>>()
        val allIconsMetadata = mutableListOf<Map<String, Any>>()
        val usedFileNames = mutableSetOf<String>()
        val categoryAliases = mutableMapOf<String, MutableList<Map<String, String>>>()
        val iconNames = svgFiles.map { it.nameWithoutExtension.toPascalCase() }.toSet()
        val upstreamRenames = mutableMapOf<String, String>()
        rawMetadata.toSortedMap().forEach { (name, metadata) ->
            val newName = name.toPascalCase()
            if (newName in iconNames) {
                metadata.aliases.forEach { upstreamRenames.putIfAbsent(it.toPascalCase(), newName) }
            }
        }
        val oldNames = AliasSchedule(aliasFile, today).update(upstreamRenames, iconNames)
            .groupBy { it.newName }

        svgFiles.sortedBy { it.name }.forEach { svgFile ->
            val originalName = svgFile.nameWithoutExtension
            val iconName = originalName.toPascalCase()

            val metadata = IconMetadata(
                tags = expand(originalName, rawMetadata, groups) { it.tags },
                categories = expand(originalName, rawMetadata, groups) { it.categories }
            )

            metadata.categories.forEach { category ->
                categoryMap.getOrPut(category) { mutableListOf() }.add(iconName)
            }

            val aliases = oldNames[iconName].orEmpty().map { it.toTemplateData() }
            metadata.categories.forEach { category ->
                categoryAliases.getOrPut(category) { mutableListOf() }.addAll(aliases)
            }

            allIconsMetadata.add(
                mapOf(
                "name" to iconName,
                "tags" to metadata.tags.joinToString(", ") { it.toKotlinLiteral() },
                "categories" to metadata.categories.joinToString(", ") { it.toKotlinLiteral() }
            ))

            // Names such as LetterS and Letters differ only by case, which would overwrite one
            // file (and its JVM class) on macOS and Windows.
            var fileName = iconName
            while (!usedFileNames.add(fileName.lowercase())) fileName += "Icon"

            generateIconFile(svgFile, iconName, fileName, aliases)
        }

        generateCategories(categoryMap, categoryAliases)
        generateMainObject(categoryMap.keys.sorted())
        generateMetadata(allIconsMetadata)

        println("Generation complete.")
    }

    /** Expands `$extends:<icon>` and `$group:<name>` markers used by Lucide metadata. */
    private fun expand(
        iconName: String,
        metadata: Map<String, IconMetadata>,
        groups: Map<String, List<String>>,
        seen: Set<String> = emptySet(),
        field: (IconMetadata) -> List<String>
    ): List<String> {
        require(iconName !in seen) { "Circular \$extends at $iconName" }
        val own = requireNotNull(metadata[iconName]) { "\$extends points to unknown icon $iconName" }

        return field(own).flatMap { entry ->
            when {
                entry.startsWith("\$extends:") ->
                    expand(entry.substringAfter(':'), metadata, groups, seen + iconName, field)

                entry.startsWith("\$group:") ->
                    requireNotNull(groups[entry.substringAfter(':')]) { "Unknown group $entry in $iconName" }

                MARKER.containsMatchIn(entry) -> error("Unsupported marker $entry in $iconName")
                else -> listOf(entry)
            }
        }.distinct()
    }

    private fun prepareOutputDirectories() {
        // Clean up old generated files but preserve manually created ones
        File(outputDir, "all").deleteRecursively()
        File(outputDir, "categories").deleteRecursively()
        File(outputDir, "metadata").deleteRecursively()
        File(outputDir, "LucideIcons.kt").delete()
        File(outputDir, "LucideMetadata.kt").delete()

        File(outputDir, "all").mkdirs()
        File(outputDir, "categories").mkdirs()
        File(outputDir, "metadata").mkdirs()
    }

    private fun readMetadata(file: File): IconMetadata =
        try {
            parseIconMetadata(file.readText())
        } catch (e: Exception) {
            throw IllegalStateException("Cannot read ${file.name}: ${e.message}", e)
        }

    fun parseIconMetadata(jsonContent: String): IconMetadata {
        val element = Json.parseToJsonElement(jsonContent).jsonObject
        val tags = element["tags"]?.jsonArray?.map { it.jsonPrimitive.content } ?: emptyList()
        val categories =
            element["categories"]?.jsonArray?.map { it.jsonPrimitive.content } ?: emptyList()
        // Aliases are former names. Recent renames are not flagged as deprecated yet, so take all.
        val aliases = element["aliases"]?.jsonArray.orEmpty().mapNotNull { alias ->
            val name = if (alias is JsonObject) alias["name"] else alias
            name?.jsonPrimitive?.content
        }
        return IconMetadata(tags, categories, aliases)
    }

    private fun OldName.toTemplateData() = mapOf(
        "oldName" to oldName,
        "newName" to newName,
        "level" to level,
        "message" to if (level == "WARNING") {
            "Renamed to $newName. Compile error from $errorFrom, removed from $removeFrom."
        } else {
            "Renamed to $newName. Removed from $removeFrom."
        }
    )

    private fun generateIconFile(
        svgFile: File,
        iconName: String,
        fileName: String,
        aliases: List<Map<String, String>>
    ) {
        val pathsData = try {
            parseSvg(svgFile).map(::convertPathDataToCompose)
        } catch (e: Exception) {
            throw IllegalStateException("${svgFile.name}: ${e.message}", e)
        }
        val pathsCode = pathsData.joinToString("\n            ") { path ->
            val indentedPath = path.lines().joinToString("\n                ")
            """lucidePath(strokeWidth) {
                $indentedPath
            }"""
        }

        val template = handlebars.compile("icon")
        val content = template.apply(
            mapOf(
                "name" to iconName,
                "paths" to pathsCode,
                "aliases" to aliases
            )
        )

        File(outputDir, "all/$fileName.kt").writeText(content.trim() + "\n")
    }

    fun parseSvg(file: File): List<String> {
        val dbf = DocumentBuilderFactory.newInstance()
        val db = dbf.newDocumentBuilder()
        val doc = db.parse(file)
        val svgElement = doc.documentElement
        val rootAttributes = svgElement.attributes
        for (i in 0 until rootAttributes.length) {
            val (name, value) = rootAttributes.item(i).let { it.nodeName to it.nodeValue }
            check(name == "xmlns" || ROOT_ATTRIBUTES[name] == value) {
                "Unsupported <svg> attribute $name=\"$value\""
            }
        }

        val paths = mutableListOf<String>()
        val nodes = svgElement.childNodes
        for (i in 0 until nodes.length) {
            val node = nodes.item(i)
            if (node is Element) {
                checkShape(node)
                when (node.tagName) {
                    "path" -> paths.add(node.getAttribute("d"))
                    "circle" -> {
                        val cx = node.getAttribute("cx").toFloat()
                        val cy = node.getAttribute("cy").toFloat()
                        val r = node.getAttribute("r").toFloat()
                        paths.add("M ${cx - r},$cy a $r,$r 0 1,0 ${r * 2},0 a $r,$r 0 1,0 -${r * 2},0")
                    }

                    "rect" -> {
                        val x =
                            node.getAttribute("x").let { if (it.isEmpty()) 0f else it.toFloat() }
                        val y =
                            node.getAttribute("y").let { if (it.isEmpty()) 0f else it.toFloat() }
                        val w = node.getAttribute("width").toFloat()
                        val h = node.getAttribute("height").toFloat()
                        // Per the SVG spec, a missing radius takes the value of the other one.
                        val rxAttr = node.getAttribute("rx").toFloatOrNull()
                        val ryAttr = node.getAttribute("ry").toFloatOrNull()
                        val rx = rxAttr ?: ryAttr ?: 0f
                        val ry = ryAttr ?: rxAttr ?: 0f
                        if (rx > 0 || ry > 0) {
                            paths.add("M ${x + rx},$y h ${w - rx * 2} a $rx,$ry 0 0,1 $rx,$ry v ${h - ry * 2} a $rx,$ry 0 0,1 -$rx,$ry h -${w - rx * 2} a $rx,$ry 0 0,1 -$rx,-$ry v -${h - ry * 2} a $rx,$ry 0 0,1 $rx,-$ry Z")
                        } else {
                            paths.add("M $x,$y h $w v $h h -$w Z")
                        }
                    }

                    "ellipse" -> {
                        val cx = node.getAttribute("cx").toFloat()
                        val cy = node.getAttribute("cy").toFloat()
                        val rx = node.getAttribute("rx").toFloat()
                        val ry = node.getAttribute("ry").toFloat()
                        paths.add("M ${cx - rx},$cy a $rx,$ry 0 1,0 ${rx * 2},0 a $rx,$ry 0 1,0 -${rx * 2},0")
                    }

                    "line" -> {
                        val x1 = node.getAttribute("x1")
                        val y1 = node.getAttribute("y1")
                        val x2 = node.getAttribute("x2")
                        val y2 = node.getAttribute("y2")
                        paths.add("M $x1,$y1 L $x2,$y2")
                    }

                    "polyline", "polygon" -> {
                        val pointsAttr = node.getAttribute("points").trim()
                        if (pointsAttr.isNotEmpty()) {
                            val points = pointsAttr.split(Regex("[\\s,]+"))
                            check(points.size >= 4 && points.size % 2 == 0) {
                                "Unsupported points: $pointsAttr"
                            }
                            var d = "M ${points[0]},${points[1]}"
                            for (j in 2 until points.size step 2) {
                                d += " L ${points[j]},${points[j + 1]}"
                            }
                            if (node.tagName == "polygon") d += " Z"
                            paths.add(d)
                        }
                    }
                }
            }
        }
        return paths
    }

    private fun checkShape(shape: Element) {
        val tag = shape.tagName
        val allowed = SHAPE_ATTRIBUTES[tag] ?: error("Unsupported SVG element <$tag>")

        val attributes = shape.attributes
        for (i in 0 until attributes.length) {
            val name = attributes.item(i).nodeName
            check(name in allowed) { "Unsupported attribute $name on <$tag>" }
        }
        // Icons are only stroked. A filled dot looks right because the stroke covers it,
        // a larger filled shape would come out as an outline.
        if (shape.hasAttribute("fill")) {
            check(shape.getAttribute("fill") == "currentColor" && shape.getAttribute("r").toFloat() <= 1f) {
                "Unsupported fill on <$tag>"
            }
        }
        val children = shape.childNodes
        check((0 until children.length).none { children.item(it) is Element }) {
            "Unsupported elements inside <$tag>"
        }
    }

    fun convertPathDataToCompose(d: String): String {
        val tokens = PATH_TOKEN.findAll(d).map { it.value }.toList()
        // Text that is not a token would be dropped without a trace.
        check(tokens.isNotEmpty() && d.replace(PATH_TOKEN, "").all { it.isWhitespace() || it == ',' }) {
            "Unsupported path data: $d"
        }

        val lines = mutableListOf<String>()
        var i = 0
        var command = ""
        while (i < tokens.size) {
            if (tokens[i][0].isLetter()) command = tokens[i++]
            val (function, arity) = PATH_COMMANDS[command]
                ?: error("Unsupported path command '$command' in: $d")

            val args = tokens.drop(i).take(arity)
            check(args.size == arity && args.none { it[0].isLetter() }) {
                "Command $command needs $arity numbers in: $d"
            }
            i += arity

            val values = args.mapIndexed { index, value ->
                // The 4th and 5th arguments of an arc are flags.
                if (arity == 7 && (index == 3 || index == 4)) {
                    check(value == "0" || value == "1") { "Unsupported arc flag $value in: $d" }
                    (value == "1").toString()
                } else {
                    "${value}f"
                }
            }
            lines.add("$function(${values.joinToString(", ")})")

            // Numbers that follow without a letter repeat the command; a move repeats as a line.
            command = when (command) {
                "M" -> "L"
                "m" -> "l"
                "Z", "z" -> ""
                else -> command
            }
        }
        return lines.joinToString("\n")
    }

    private fun generateCategories(
        categoryMap: Map<String, List<String>>,
        categoryAliases: Map<String, List<Map<String, String>>>
    ) {
        val template = handlebars.compile("category")
        categoryMap.forEach { (category, icons) ->
            val className = category.toPascalCase()
            val content = template.apply(
                mapOf(
                    "className" to className,
                    "icons" to icons.sorted(),
                    "aliases" to categoryAliases[category].orEmpty().sortedBy { it["oldName"] }
                )
            )
            File(outputDir, "categories/$className.kt").writeText(content.trim() + "\n")
        }
    }

    private fun generateMainObject(categoryNames: List<String>) {
        val template = handlebars.compile("lucide_icons")
        val categories = categoryNames.map {
            mapOf(
                "name" to it.toPascalCase(),
                "className" to it.toPascalCase()
            )
        }
        val content = template.apply(mapOf("categories" to categories))
        File(outputDir, "LucideIcons.kt").writeText(content.trim() + "\n")
    }

    private fun generateMetadata(icons: List<Map<String, Any>>) {
        val chunks = icons.chunked(100)
        val metadataDir = File(outputDir, "metadata")

        val chunkTemplate = handlebars.compile("metadata_chunk")
        chunks.forEachIndexed { index, chunk ->
            val content = chunkTemplate.apply(
                mapOf(
                    "index" to index,
                    "icons" to chunk
                )
            )
            File(metadataDir, "LucideMetadata$index.kt").writeText(content.trim() + "\n")
        }

        val mainTemplate = handlebars.compile("metadata")
        val content = mainTemplate.apply(
            mapOf(
                "chunkIndexes" to chunks.indices.toList(),
                "version" to version
            )
        )
        File(outputDir, "LucideMetadata.kt").writeText(content.trim() + "\n")
    }

    private fun String.toKotlinLiteral(): String =
        "\"" + replace("\\", "\\\\").replace("\"", "\\\"").replace("$", "\\$") + "\""

    fun String.toPascalCase(): String {
        return this.split("-", "_", " ")
            .filter { it.isNotEmpty() }
            .joinToString("") { it.lowercase().replaceFirstChar { char -> char.uppercase() } }
    }
}

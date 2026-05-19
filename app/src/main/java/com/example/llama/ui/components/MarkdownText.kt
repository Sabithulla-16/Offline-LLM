package com.example.llama.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp

private sealed interface MarkdownBlock {
    data class Heading(val level: Int, val text: String) : MarkdownBlock
    data class Paragraph(val text: String) : MarkdownBlock
    data class Bullet(val text: String) : MarkdownBlock
    data class Code(val language: String?, val code: String) : MarkdownBlock
}

@Composable
fun MarkdownText(
    text: String,
    modifier: Modifier = Modifier,
    textColor: Color = Color.Unspecified,
) {
    val resolvedTextColor = if (textColor == Color.Unspecified) {
        MaterialTheme.colorScheme.onSurface
    } else {
        textColor
    }
    val isDarkTheme = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val blocks = parseMarkdown(text)
    Column(modifier = modifier.fillMaxWidth()) {
        blocks.forEachIndexed { index, block ->
            when (block) {
                is MarkdownBlock.Heading -> {
                    val style = when (block.level) {
                        1 -> MaterialTheme.typography.titleLarge
                        2 -> MaterialTheme.typography.titleMedium
                        else -> MaterialTheme.typography.titleSmall
                    }
                    Text(text = block.text, style = style, color = resolvedTextColor)
                }
                is MarkdownBlock.Paragraph -> {
                    Text(
                        text = renderInlineMarkdown(block.text, resolvedTextColor),
                        style = MaterialTheme.typography.bodyLarge,
                        color = resolvedTextColor,
                    )
                }
                is MarkdownBlock.Bullet -> {
                    Text(
                        text = buildAnnotatedString {
                            withStyle(SpanStyle(fontWeight = FontWeight.SemiBold, color = resolvedTextColor)) {
                                append("• ")
                            }
                            append(block.text)
                        },
                        style = MaterialTheme.typography.bodyLarge,
                        color = resolvedTextColor,
                    )
                }
                is MarkdownBlock.Code -> {
                    val codeBg = if (isDarkTheme) Color(0xFF1E1E1E) else Color(0xFFF5F7FA)
                    val border = if (isDarkTheme) Color(0xFF2D2D2D) else Color(0xFFD0D7DE)
                    androidx.compose.foundation.layout.Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(border, RoundedCornerShape(12.dp))
                            .padding(1.dp)
                            .background(codeBg, RoundedCornerShape(11.dp))
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                    ) {
                        Text(
                            text = highlightCodeVscode(block.code, isDarkTheme),
                            fontFamily = FontFamily.Monospace,
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (isDarkTheme) Color(0xFFD4D4D4) else Color(0xFF1F2328),
                        )
                    }
                }
            }
            if (index < blocks.lastIndex) {
                Spacer(Modifier.height(6.dp))
            }
        }
    }
}

private fun parseMarkdown(input: String): List<MarkdownBlock> {
    if (input.isBlank()) return listOf(MarkdownBlock.Paragraph(""))
    val lines = input.lines()
    val blocks = mutableListOf<MarkdownBlock>()
    val paragraph = mutableListOf<String>()
    var inCode = false
    var codeLang: String? = null
    val codeLines = mutableListOf<String>()

    fun flushParagraph() {
        if (paragraph.isNotEmpty()) {
            blocks += MarkdownBlock.Paragraph(paragraph.joinToString("\n").trim())
            paragraph.clear()
        }
    }

    fun flushCode() {
        blocks += MarkdownBlock.Code(codeLang, codeLines.joinToString("\n"))
        codeLines.clear()
        codeLang = null
    }

    for (line in lines) {
        val trimmed = line.trim()
        if (trimmed.startsWith("```")) {
            flushParagraph()
            if (!inCode) {
                inCode = true
                codeLang = trimmed.removePrefix("```").trim().ifBlank { null }
            } else {
                inCode = false
                flushCode()
            }
            continue
        }
        if (inCode) {
            codeLines += line
            continue
        }
        when {
            trimmed.startsWith("#") -> {
                flushParagraph()
                val hashes = trimmed.takeWhile { it == '#' }.length.coerceIn(1, 3)
                val text = trimmed.drop(hashes).trim()
                blocks += MarkdownBlock.Heading(hashes, text)
            }
            trimmed.startsWith("- ") || trimmed.startsWith("* ") -> {
                flushParagraph()
                blocks += MarkdownBlock.Bullet(trimmed.drop(2).trim())
            }
            trimmed.isBlank() -> flushParagraph()
            else -> paragraph += line
        }
    }
    if (inCode && codeLines.isNotEmpty()) flushCode()
    flushParagraph()
    return blocks.ifEmpty { listOf(MarkdownBlock.Paragraph(input)) }
}

private fun renderInlineMarkdown(text: String, textColor: Color): AnnotatedString {
    val inlineCode = Color(0xFFCE9178)
    return buildAnnotatedString {
        var i = 0
        while (i < text.length) {
            when {
                i + 1 < text.length && text[i] == '*' && text[i + 1] == '*' -> {
                    val end = text.indexOf("**", i + 2)
                    if (end > i) {
                        withStyle(SpanStyle(fontWeight = FontWeight.SemiBold, color = textColor)) {
                            append(text.substring(i + 2, end))
                        }
                        i = end + 2
                    } else {
                        append(text[i]); i++
                    }
                }
                text[i] == '`' -> {
                    val end = text.indexOf('`', i + 1)
                    if (end > i) {
                        withStyle(
                            SpanStyle(
                                color = inlineCode,
                                fontFamily = FontFamily.Monospace,
                                background = Color(0x22CE9178),
                            )
                        ) {
                            append(text.substring(i + 1, end))
                        }
                        i = end + 1
                    } else {
                        append(text[i]); i++
                    }
                }
                else -> {
                    append(text[i]); i++
                }
            }
        }
    }
}

private fun highlightCodeVscode(code: String, isDarkTheme: Boolean): AnnotatedString {
    val keywordColor = if (isDarkTheme) Color(0xFF569CD6) else Color(0xFF0550AE)
    val stringColor = if (isDarkTheme) Color(0xFFCE9178) else Color(0xFF0A3069)
    val numberColor = if (isDarkTheme) Color(0xFFB5CEA8) else Color(0xFF116329)
    val commentColor = if (isDarkTheme) Color(0xFF6A9955) else Color(0xFF6E7781)
    val defaultColor = if (isDarkTheme) Color(0xFFD4D4D4) else Color(0xFF1F2328)
    val keywords = setOf(
        "fun", "val", "var", "class", "object", "if", "else", "when", "for", "while", "return",
        "const", "private", "public", "internal", "suspend", "override", "try", "catch", "finally",
        "def", "import", "from", "as", "let", "const", "function", "async", "await", "true", "false", "null",
        "int", "float", "double", "char", "void", "static", "new"
    )
    val tokenRegex = Regex("""(//.*$|#.*$|"(?:\\.|[^"\\])*"|'(?:\\.|[^'\\])*'|\b\d+(?:\.\d+)?\b|\b[A-Za-z_][A-Za-z0-9_]*\b)""", RegexOption.MULTILINE)

    return buildAnnotatedString {
        var cursor = 0
        tokenRegex.findAll(code).forEach { match ->
            if (match.range.first > cursor) {
                withStyle(SpanStyle(color = defaultColor)) {
                    append(code.substring(cursor, match.range.first))
                }
            }
            val token = match.value
            val color = when {
                token.startsWith("//") || token.startsWith("#") -> commentColor
                token.startsWith("\"") || token.startsWith("'") -> stringColor
                token.firstOrNull()?.isDigit() == true -> numberColor
                token in keywords -> keywordColor
                else -> defaultColor
            }
            withStyle(SpanStyle(color = color)) { append(token) }
            cursor = match.range.last + 1
        }
        if (cursor < code.length) {
            withStyle(SpanStyle(color = defaultColor)) {
                append(code.substring(cursor))
            }
        }
    }
}

package com.example.llama.ui

import io.noties.prism4j.annotations.PrismBundle

@PrismBundle(
    include = arrayOf(
        "c",
        "clike",
        "cpp",
        "csharp",
        "css",
        "dart",
        "go",
        "java",
        "javascript",
        "json",
        "kotlin",
        "markdown",
        "markup",
        "python",
        "sql",
        "swift",
        "yaml",
    ),
    grammarLocatorClassName = ".AppGrammarLocator",
)
class Prism4jBundle

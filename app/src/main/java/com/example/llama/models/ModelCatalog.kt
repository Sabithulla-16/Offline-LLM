package com.example.llama.models

data class ModelSpec(
    val id: String,
    val displayName: String,
    val subtitle: String,
    val description: String,
    val capabilities: List<String>,
    val useCases: List<String>,
    val sizeLabel: String,
    val sizeBytes: Long,
    val requiredRamGb: Int,
    val fileName: String,
    val downloadUrl: String,
    val isRecommended: Boolean,
)

object ModelCatalog {

    val all = listOf(

        // ── LIGHTWEIGHT ──────────────────────────────────────────────────────────

        ModelSpec(
            id = "qwen25_05",
            displayName = "Qwen2.5 0.5B",
            subtitle = "Ultra light · Great for low RAM",
            description = "Tiny Qwen model for quick replies on very low RAM devices.",
            capabilities = listOf(
                "Basic chat",
                "Simple Q&A",
                "Short summaries",
            ),
            useCases = listOf(
                "Offline quick replies",
                "Notes and to-do help",
                "Lightweight testing",
            ),
            sizeLabel = "430 MB",
            sizeBytes = 430L * 1024L * 1024L,
            requiredRamGb = 1,
            fileName = "qwen2.5-0.5b-instruct-q4_k_m.gguf",
            downloadUrl = "https://huggingface.co/Qwen/Qwen2.5-0.5B-Instruct-GGUF/resolve/main/qwen2.5-0.5b-instruct-q4_k_m.gguf?download=true",
            isRecommended = false,
        ),

        ModelSpec(
            id = "qwen3_06b",
            displayName = "Qwen3 0.6B",
            subtitle = "Newest Qwen · Ultra small",
            description = "Newest tiny Qwen with improved instruction following.",
            capabilities = listOf(
                "Instruction following",
                "Short reasoning",
                "Multilingual basics",
            ),
            useCases = listOf(
                "Quick assistant",
                "Small phones",
                "Low power tasks",
            ),
            sizeLabel = "~400 MB",
            sizeBytes = 400L * 1024L * 1024L,
            requiredRamGb = 1,
            fileName = "Qwen_Qwen3-0.6B-Q4_K_M.gguf",
            downloadUrl = "https://huggingface.co/bartowski/Qwen_Qwen3-0.6B-GGUF/resolve/main/Qwen_Qwen3-0.6B-Q4_K_M.gguf?download=true",
            isRecommended = false,
        ),

        ModelSpec(
            id = "falcon3_1b",
            displayName = "Falcon3 1B",
            subtitle = "TII · Multilingual instruction",
            description = "Compact Falcon model tuned for multilingual instruction.",
            capabilities = listOf(
                "Multilingual chat",
                "Short answers",
                "General assistant",
            ),
            useCases = listOf(
                "Everyday chat",
                "Travel language help",
                "Light summaries",
            ),
            sizeLabel = "~650 MB",
            sizeBytes = 650L * 1024L * 1024L,
            requiredRamGb = 2,
            fileName = "Falcon3-1B-Instruct-Q4_K_M.gguf",
            downloadUrl = "https://huggingface.co/bartowski/Falcon3-1B-Instruct-GGUF/resolve/main/Falcon3-1B-Instruct-Q4_K_M.gguf?download=true",
            isRecommended = false,
        ),

        ModelSpec(
            id = "qwen3_17b",
            displayName = "Qwen3 1.7B",
            subtitle = "Newest Qwen · Great reasoning",
            description = "Small but stronger Qwen with better reasoning.",
            capabilities = listOf(
                "Reasoning",
                "Structured answers",
                "Multilingual chat",
            ),
            useCases = listOf(
                "Study help",
                "Planning tasks",
                "Quick research notes",
            ),
            sizeLabel = "~1.1 GB",
            sizeBytes = 1100L * 1024L * 1024L,
            requiredRamGb = 2,
            fileName = "Qwen_Qwen3-1.7B-Q4_K_M.gguf",
            downloadUrl = "https://huggingface.co/bartowski/Qwen_Qwen3-1.7B-GGUF/resolve/main/Qwen_Qwen3-1.7B-Q4_K_M.gguf?download=true",
            isRecommended = false,
        ),

        ModelSpec(
            id = "tinyllama",
            displayName = "TinyLlama 1.1B",
            subtitle = "Fast · Lightweight",
            description = "Fast tiny chat model with strong speed and low cost.",
            capabilities = listOf(
                "Fast responses",
                "Simple dialogs",
                "Basic summarization",
            ),
            useCases = listOf(
                "Chat on low-end devices",
                "Draft quick replies",
                "Tiny test bot",
            ),
            sizeLabel = "650 MB",
            sizeBytes = 650L * 1024L * 1024L,
            requiredRamGb = 2,
            fileName = "tinyllama-1.1b-chat-v1.0.Q4_K_M.gguf",
            downloadUrl = "https://huggingface.co/TheBloke/TinyLlama-1.1B-Chat-v1.0-GGUF/resolve/main/tinyllama-1.1b-chat-v1.0.Q4_K_M.gguf?download=true",
            isRecommended = false,
        ),

        ModelSpec(
            id = "smollm2_17b",
            displayName = "SmolLM2 1.7B",
            subtitle = "Balanced lightweight AI",
            description = "Balanced small model for everyday assistant tasks.",
            capabilities = listOf(
                "General chat",
                "Light reasoning",
                "Summaries",
            ),
            useCases = listOf(
                "Daily assistant",
                "Email drafts",
                "Small device use",
            ),
            sizeLabel = "1.0 GB",
            sizeBytes = 1000L * 1024L * 1024L,
            requiredRamGb = 2,
            fileName = "smollm2-1.7b-instruct-q4_k_m.gguf",
            downloadUrl = "https://huggingface.co/HuggingFaceTB/SmolLM2-1.7B-Instruct-GGUF/resolve/main/smollm2-1.7b-instruct-q4_k_m.gguf?download=true",
            isRecommended = false,
        ),

        // ── GENERAL ASSISTANT ────────────────────────────────────────────────────

        ModelSpec(
            id = "llama32_1b",
            displayName = "Llama 3.2 1B",
            subtitle = "General chat · Compact",
            description = "Compact Llama for general chat and quick help.",
            capabilities = listOf(
                "General chat",
                "Short summaries",
                "Instruction following",
            ),
            useCases = listOf(
                "Daily questions",
                "Offline help",
                "Small phones",
            ),
            sizeLabel = "900 MB",
            sizeBytes = 900L * 1024L * 1024L,
            requiredRamGb = 2,
            fileName = "Llama-3.2-1B-Instruct-Q4_K_M.gguf",
            downloadUrl = "https://huggingface.co/bartowski/Llama-3.2-1B-Instruct-GGUF/resolve/main/Llama-3.2-1B-Instruct-Q4_K_M.gguf?download=true",
            isRecommended = false,
        ),

        ModelSpec(
            id = "qwen25_15",
            displayName = "Qwen2.5 1.5B",
            subtitle = "Smart reasoning assistant",
            description = "Strong small Qwen with better reasoning than tiny models.",
            capabilities = listOf(
                "Reasoning",
                "Longer replies",
                "Multilingual chat",
            ),
            useCases = listOf(
                "Study help",
                "Work notes",
                "Planning",
            ),
            sizeLabel = "1.1 GB",
            sizeBytes = 1100L * 1024L * 1024L,
            requiredRamGb = 3,
            fileName = "qwen2.5-1.5b-instruct-q4_k_m.gguf",
            downloadUrl = "https://huggingface.co/Qwen/Qwen2.5-1.5B-Instruct-GGUF/resolve/main/qwen2.5-1.5b-instruct-q4_k_m.gguf?download=true",
            isRecommended = false,
        ),

        // NEW — Phi-2 2.7B: compact but punches above its weight on reasoning
        ModelSpec(
            id = "phi2",
            displayName = "Phi-2 2.7B",
            subtitle = "Strong reasoning · Small size",
            description = "Small model known for strong reasoning for its size.",
            capabilities = listOf(
                "Reasoning",
                "Math basics",
                "Structured output",
            ),
            useCases = listOf(
                "Problem solving",
                "Learning aids",
                "Analytic notes",
            ),
            sizeLabel = "1.6 GB",
            sizeBytes = 1600L * 1024L * 1024L,
            requiredRamGb = 4,
            fileName = "phi-2.Q4_K_M.gguf",
            downloadUrl = "https://huggingface.co/TheBloke/phi-2-GGUF/resolve/main/phi-2.Q4_K_M.gguf?download=true",
            isRecommended = false,
        ),

        // NEW — Llama 3.2 3B: best general-purpose model under 2 GB
        ModelSpec(
            id = "llama32_3b",
            displayName = "Llama 3.2 3B",
            subtitle = "Best general assistant under 2 GB",
            description = "Best general-purpose Llama in the small size range.",
            capabilities = listOf(
                "General chat",
                "Better reasoning",
                "Longer responses",
            ),
            useCases = listOf(
                "Primary assistant",
                "Drafting",
                "Offline Q&A",
            ),
            sizeLabel = "1.9 GB",
            sizeBytes = 1950L * 1024L * 1024L,
            requiredRamGb = 4,
            fileName = "Llama-3.2-3B-Instruct-Q4_K_M.gguf",
            downloadUrl = "https://huggingface.co/bartowski/Llama-3.2-3B-Instruct-GGUF/resolve/main/Llama-3.2-3B-Instruct-Q4_K_M.gguf?download=true",
            isRecommended = false,
        ),

        // NEW — Qwen2.5 3B: strong multilingual + reasoning
        ModelSpec(
            id = "qwen25_3b",
            displayName = "Qwen2.5 3B",
            subtitle = "Strong multilingual assistant",
            description = "Strong multilingual assistant with good reasoning.",
            capabilities = listOf(
                "Multilingual chat",
                "Reasoning",
                "Summaries",
            ),
            useCases = listOf(
                "Translation help",
                "Study",
                "General assistant",
            ),
            sizeLabel = "1.9 GB",
            sizeBytes = 1950L * 1024L * 1024L,
            requiredRamGb = 4,
            fileName = "qwen2.5-3b-instruct-q4_k_m.gguf",
            downloadUrl = "https://huggingface.co/Qwen/Qwen2.5-3B-Instruct-GGUF/resolve/main/qwen2.5-3b-instruct-q4_k_m.gguf?download=true",
            isRecommended = false,
        ),

        // NEW — InternLM 2.5 1.8B: strong general + tool-use assistant
        ModelSpec(
            id = "internlm25_18b",
            displayName = "InternLM2.5 1.8B",
            subtitle = "Strong general + tool-use",
            description = "Compact model tuned for general use and tool-like outputs.",
            capabilities = listOf(
                "Tool-like formatting",
                "General chat",
                "Short reasoning",
            ),
            useCases = listOf(
                "Task planning",
                "Productivity notes",
                "General assistant",
            ),
            sizeLabel = "1.1 GB",
            sizeBytes = 1100L * 1024L * 1024L,
            requiredRamGb = 3,
            fileName = "internlm2_5-1_8b-chat-Q4_K_M.gguf",
            downloadUrl = "https://huggingface.co/bartowski/internlm2_5-1_8b-chat-GGUF/resolve/main/internlm2_5-1_8b-chat-Q4_K_M.gguf?download=true",
            isRecommended = false,
        ),

        // ── CODING ───────────────────────────────────────────────────────────────

        ModelSpec(
            id = "qwen25_coder_05",
            displayName = "Qwen2.5 Coder 0.5B",
            subtitle = "Lightweight coding assistant",
            description = "Tiny coding assistant for simple code tasks.",
            capabilities = listOf(
                "Code completion",
                "Basic debugging",
                "Short snippets",
            ),
            useCases = listOf(
                "Quick code hints",
                "Learning syntax",
                "Small devices",
            ),
            sizeLabel = "470 MB",
            sizeBytes = 470L * 1024L * 1024L,
            requiredRamGb = 2,
            fileName = "qwen2.5-coder-0.5b-instruct-q4_k_m.gguf",
            downloadUrl = "https://huggingface.co/Qwen/Qwen2.5-Coder-0.5B-Instruct-GGUF/resolve/main/qwen2.5-coder-0.5b-instruct-q4_k_m.gguf?download=true",
            isRecommended = false,
        ),

        ModelSpec(
            id = "qwen25_coder_15",
            displayName = "Qwen2.5 Coder 1.5B",
            subtitle = "Coding focused assistant",
            description = "Small coding-focused assistant for real projects.",
            capabilities = listOf(
                "Code explanations",
                "Refactor hints",
                "Bug spotting",
            ),
            useCases = listOf(
                "Pair programming",
                "Script drafting",
                "Code review basics",
            ),
            sizeLabel = "1.2 GB",
            sizeBytes = 1200L * 1024L * 1024L,
            requiredRamGb = 3,
            fileName = "qwen2.5-coder-1.5b-instruct-q4_k_m.gguf",
            downloadUrl = "https://huggingface.co/Qwen/Qwen2.5-Coder-1.5B-Instruct-GGUF/resolve/main/qwen2.5-coder-1.5b-instruct-q4_k_m.gguf?download=true",
            isRecommended = false,
        ),

        // NEW — Qwen2.5 Coder 3B: best coding model under 2 GB
        ModelSpec(
            id = "qwen25_coder_3b",
            displayName = "Qwen2.5 Coder 3B",
            subtitle = "Best coding model under 2 GB",
            description = "Best coding model under 2 GB with stronger reasoning.",
            capabilities = listOf(
                "Code generation",
                "Reasoning about code",
                "Multi-language support",
            ),
            useCases = listOf(
                "Serious coding tasks",
                "Refactors",
                "Prototype features",
            ),
            sizeLabel = "1.9 GB",
            sizeBytes = 1950L * 1024L * 1024L,
            requiredRamGb = 4,
            fileName = "qwen2.5-coder-3b-instruct-q4_k_m.gguf",
            downloadUrl = "https://huggingface.co/Qwen/Qwen2.5-Coder-3B-Instruct-GGUF/resolve/main/qwen2.5-coder-3b-instruct-q4_k_m.gguf?download=true",
            isRecommended = false,
        ),

        // ── REASONING ────────────────────────────────────────────────────────────

        // NOTE: Phi-3 Mini is 3.8B params → Q4_K_M ≈ 2.2 GB (slightly over 2 GB)
        ModelSpec(
            id = "phi3_mini",
            displayName = "Phi-3 Mini 3.8B",
            subtitle = "Reasoning + coding balanced",
            description = "Balanced reasoning and coding with a larger context.",
            capabilities = listOf(
                "Reasoning",
                "Coding",
                "Structured outputs",
            ),
            useCases = listOf(
                "Tech Q&A",
                "Algorithm help",
                "Coding assistant",
            ),
            sizeLabel = "2.2 GB",
            sizeBytes = 2200L * 1024L * 1024L,
            requiredRamGb = 4,
            fileName = "Phi-3-mini-4k-instruct-Q4_K_M.gguf",
            downloadUrl = "https://huggingface.co/bartowski/Phi-3-mini-4k-instruct-GGUF/resolve/main/Phi-3-mini-4k-instruct-Q4_K_M.gguf?download=true",
            isRecommended = false,
        ),

        // FIXED — moved to unsloth repo (official deepseek-ai GGUF repo had wrong path)
        ModelSpec(
            id = "deepseek_r1_15b",
            displayName = "DeepSeek R1 Distill 1.5B",
            subtitle = "Reasoning optimised",
            description = "Reasoning-focused model for step-by-step answers.",
            capabilities = listOf(
                "Step-by-step reasoning",
                "Math",
                "Logic",
            ),
            useCases = listOf(
                "Harder problems",
                "Analysis tasks",
                "Study support",
            ),
            sizeLabel = "1.1 GB",
            sizeBytes = 1100L * 1024L * 1024L,
            requiredRamGb = 3,
            fileName = "DeepSeek-R1-Distill-Qwen-1.5B-Q4_K_M.gguf",
            downloadUrl = "https://huggingface.co/unsloth/DeepSeek-R1-Distill-Qwen-1.5B-GGUF/resolve/main/DeepSeek-R1-Distill-Qwen-1.5B-Q4_K_M.gguf?download=true",
            isRecommended = false,
        ),

        ModelSpec(
            id = "falcon3_3b",
            displayName = "Falcon3 3B",
            subtitle = "TII · Capable multilingual",
            description = "Larger Falcon with better multilingual performance.",
            capabilities = listOf(
                "Multilingual chat",
                "Longer replies",
                "General reasoning",
            ),
            useCases = listOf(
                "General assistant",
                "Language help",
                "Summaries",
            ),
            sizeLabel = "~1.9 GB",
            sizeBytes = 1900L * 1024L * 1024L,
            requiredRamGb = 4,
            fileName = "Falcon3-3B-Instruct-Q4_K_M.gguf",
            downloadUrl = "https://huggingface.co/bartowski/Falcon3-3B-Instruct-GGUF/resolve/main/Falcon3-3B-Instruct-Q4_K_M.gguf?download=true",
            isRecommended = false,
        ),

        ModelSpec(
            id = "granite31_2b",
            displayName = "Granite 3.1 2B",
            subtitle = "IBM · Enterprise assistant",
            description = "Enterprise-tuned model with a more formal tone.",
            capabilities = listOf(
                "Formal tone",
                "Summaries",
                "Instruction following",
            ),
            useCases = listOf(
                "Business writing",
                "Reports",
                "Enterprise Q&A",
            ),
            sizeLabel = "1.5 GB",
            sizeBytes = 1500L * 1024L * 1024L,
            requiredRamGb = 4,
            fileName = "granite-3.1-2b-instruct-Q4_K_M.gguf",
            downloadUrl = "https://huggingface.co/bartowski/granite-3.1-2b-instruct-GGUF/resolve/main/granite-3.1-2b-instruct-Q4_K_M.gguf?download=true",
            isRecommended = false,
        ),

        ModelSpec(
            id = "granite32_2b",
            displayName = "Granite 3.2 2B",
            subtitle = "IBM · Improved enterprise model",
            description = "Improved enterprise model with stronger alignment.",
            capabilities = listOf(
                "Safer responses",
                "Structured output",
                "Summaries",
            ),
            useCases = listOf(
                "Business assistant",
                "Compliance-friendly notes",
                "Internal docs",
            ),
            sizeLabel = "1.5 GB",
            sizeBytes = 1500L * 1024L * 1024L,
            requiredRamGb = 4,
            fileName = "ibm-granite_granite-3.2-2b-instruct-Q4_K_M.gguf",
            downloadUrl = "https://huggingface.co/bartowski/ibm-granite_granite-3.2-2b-instruct-GGUF/resolve/main/ibm-granite_granite-3.2-2b-instruct-Q4_K_M.gguf?download=true",
            isRecommended = false,
        ),

        ModelSpec(
            id = "granite33_2b",
            displayName = "Granite 3.3 2B",
            subtitle = "IBM · Latest enterprise model",
            description = "Latest Granite with stronger enterprise focus.",
            capabilities = listOf(
                "Formal writing",
                "Consistency",
                "Instruction following",
            ),
            useCases = listOf(
                "Enterprise workflows",
                "Policy drafts",
                "Business messaging",
            ),
            sizeLabel = "1.5 GB",
            sizeBytes = 1500L * 1024L * 1024L,
            requiredRamGb = 4,
            fileName = "ibm-granite_granite-3.3-2b-instruct-Q4_K_M.gguf",
            downloadUrl = "https://huggingface.co/bartowski/ibm-granite_granite-3.3-2b-instruct-GGUF/resolve/main/ibm-granite_granite-3.3-2b-instruct-Q4_K_M.gguf?download=true",
            isRecommended = false,
        ),

        )

    fun byId(id: String): ModelSpec? = all.firstOrNull { it.id == id }
}

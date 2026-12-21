package dev.wearstral.chat

// A selectable chat model. [id] is the API wire name

data class AiModel(
    val id: String,
    val name: String,
    val tagline: String
)

object ModelCatalog {
    val all = listOf(
        AiModel("mistral-5-nano", "Mistral 5 Nano", "Fast and cheap"),
        AiModel("mistral-5-flash", "Mistral 5 Flash", "Frontier reasoning"),
        AiModel("mistral-large-latest", "Mistral Large 4", "Most capable")
    )

    // Out-of-the-box default, also used when the stored id is missing or unknown
    val default: AiModel = all.first()

    fun byId(id: String): AiModel? = all.firstOrNull { it.id == id }
}

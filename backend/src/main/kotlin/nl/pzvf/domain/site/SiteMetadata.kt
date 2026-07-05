package nl.pzvf.domain.site

import io.quarkus.runtime.annotations.RegisterForReflection

@RegisterForReflection
data class SiteMetadata(
    val title: String,
    val description: String = "",
    val keywords: List<String> = emptyList()
)

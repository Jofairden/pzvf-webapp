package nl.pzvf.domain

data class Stamp(
    val id: Int,
    val title: String,
    val country: String,
    val year: Int,
    val price: Double,
    val image: String
)
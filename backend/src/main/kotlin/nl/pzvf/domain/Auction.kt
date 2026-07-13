package nl.pzvf.domain

data class Auction(
    val id: Int,
    val title: String,
    val endsAt: Long,
    val currentBid: Double,
    val image: String
)
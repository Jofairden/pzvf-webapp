package nl.pzvf.domain

import jakarta.enterprise.context.ApplicationScoped

@ApplicationScoped
class FakeProductRepository {
    fun getStamps(): List<Stamp> {
        return listOf(
            Stamp(1, "Example Stamp 1", "Netherlands", 1950, 100.0, "image1.jpg"),
            Stamp(2, "Example Stamp 2", "Germany", 1960, 200.0, "image2.jpg")
        )
    }

    fun getAuctions(): List<Auction> {
        return listOf(
            Auction(1, "Sample Auction 1", 1625145600000, 500.0, "auction1.jpg"),
            Auction(2, "Sample Auction 2", 1625145600000, 750.0, "auction2.jpg")
        )
    }
}
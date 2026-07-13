package nl.pzvf.domain

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "stamps")
class Stamp {
    @get:GeneratedValue(strategy = GenerationType.IDENTITY)
    @get:Id
    var id: Long? = null
    var title: String? = null
    var category: String? = null
    var price: String? = null
    var issuedYear: String? = null

    companion object {
        fun generateDummyData(): MutableList<Stamp?> {
            return mutableListOf(
                create("Penny Black", "Rare", "$250.00", "1840"),
                create("Inverted Jenny", "Rare", "$1,200.00", "1918"),
                create("British Guiana 1c Magenta", "Rare", "$8,500.00", "1856"),
                create("Washington-Franklin Head", "Historical", "$15.00", "1908"),
                create("Declaration of Independence", "Historical", "$45.00", "1926"),
                create("Apollo 11 Moon Landing", "Historical", "$8.50", "1969"),
                create("Graf Zeppelin", "International", "$180.00", "1930"),
                create("Swiss Cantonals", "International", "$320.00", "1843"),
                create("Cape of Good Hope Triangular", "International", "$450.00", "1853")
            )
        }

        private fun create(title: String?, category: String?, price: String?, issuedYear: String?): Stamp {
            val s = Stamp()
            s.title = title
            s.category = category
            s.price = price
            s.issuedYear = issuedYear
            return s
        }
    }
}
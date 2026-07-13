package nl.pzvf.domain

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import io.quarkus.runtime.annotations.RegisterForReflection
import java.io.Serializable
import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@RegisterForReflection
class Cart : Serializable {
    var totalItems: Int = 0
    var totalPrice: Double = 0.0

    fun addItem(priceString: String) {
        totalItems += 1
        // Strip out the '$' sign and add to total price tracking
        val parsedPrice = priceString.replace("$", "").replace(",", "").toDoubleOrNull() ?: 0.0
        totalPrice += parsedPrice
    }

    companion object {
        private val mapper = jacksonObjectMapper()

        /**
         * Decodes the browser cookie string back into a [Cart] object
         */
        fun fromCookie(cookieValue: String?): Cart {
            if (cookieValue.isNullOrBlank()) return Cart()
            return try {
                val decodedJson = URLDecoder.decode(cookieValue, StandardCharsets.UTF_8.name())
                mapper.readValue<Cart>(decodedJson)
            } catch (e: Exception) {
                Cart() // Fallback if data is corrupted or empty
            }
        }

        fun toCookie(cart: Cart): String {
            val json = mapper.writeValueAsString(cart)
            return URLEncoder.encode(json, StandardCharsets.UTF_8.name())
        }
    }
}
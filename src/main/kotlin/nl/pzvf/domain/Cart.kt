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
    var items: MutableList<CartItem> = mutableListOf()

    val totalItems: Int get() = items.sumOf { it.quantity }
    val totalPrice: Double get() = items.sumOf { it.totalPrice }

    fun hasItems(): Boolean = items.isNotEmpty()

    fun addItem(item: CartItem) {
        val existing = items.find { it.name == item.name && it.price == item.price }
        if (existing != null) {
            existing.quantity++
        } else {
            items.add(item)
        }
    }

    companion object {
        private val mapper = jacksonObjectMapper().apply {
            // Ensure computed vals (totalPrice, totalItems) are not expected during deserialization
            configure(com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
        }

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
            val json = mapper.writerFor(Cart::class.java).writeValueAsString(cart)
            return URLEncoder.encode(json, StandardCharsets.UTF_8.name())
        }
    }
}
package nl.pzvf.domain

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonProperty
import io.quarkus.runtime.annotations.RegisterForReflection

@RegisterForReflection
@JsonIgnoreProperties(ignoreUnknown = true)
data class CartItem(
    @JsonProperty val name: String,
    @JsonProperty val price: Double,
    @JsonProperty var quantity: Int = 1
) {
    @get:JsonProperty("totalPrice")
    val totalPrice: Double get() = price * quantity
}
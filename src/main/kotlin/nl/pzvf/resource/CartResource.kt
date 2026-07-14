package nl.pzvf.resource

import io.quarkus.qute.Location
import io.quarkus.qute.Template
import io.quarkus.qute.TemplateInstance
import jakarta.inject.Inject
import jakarta.ws.rs.*
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.NewCookie
import jakarta.ws.rs.core.Response
import nl.pzvf.domain.Cart
import nl.pzvf.domain.CartItem

@Path("/cart")
class CartResource {
    @Inject
    @Location("base")
    lateinit var basePage: Template

    @Inject
    @Location("cart")
    lateinit var cartPage: Template

    @Inject
    lateinit var cart: Cart

    @GET
    @Path("/")
    @Produces(MediaType.TEXT_HTML)
    fun viewCart(): TemplateInstance {
        return cartPage.data("cart", cart)
    }

    @POST
    @Path("/add")
    @Produces(MediaType.TEXT_HTML)
    fun addToCart(
        @QueryParam("name") name: String,
        @QueryParam("price") price: String
    ): Response {
        val parsedPrice = price.replace("$", "").replace(",", "").toDoubleOrNull() ?: 0.0
        cart.addItem(CartItem(name = name, price = parsedPrice))

        val responseCookie = NewCookie.Builder("shopping_cart")
            .value(Cart.toCookie(cart))
            .path("/")
            .maxAge(86400)
            .build()

        val htmlFragment = basePage.getFragment("cartHeader").data("cart", cart).render()

        return Response.ok(htmlFragment)
            .cookie(responseCookie)
            .build()
    }
}
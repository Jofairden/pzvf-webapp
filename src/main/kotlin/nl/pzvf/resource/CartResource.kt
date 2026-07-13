package nl.pzvf.resource

import io.quarkus.qute.Template
import jakarta.inject.Inject
import jakarta.ws.rs.POST
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.QueryParam
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.NewCookie
import jakarta.ws.rs.core.Response
import nl.pzvf.domain.Cart

@Path("/cart")
class CartResource {
    @Inject
    lateinit var base: Template // Injects base.html to access the header fragment

    @Inject
    lateinit var cart: Cart

    @POST
    @Path("/add")
    @Produces(MediaType.TEXT_HTML)
    fun addToCart(@QueryParam("price") price: String): Response {
        cart.addItem(price)
        val htmlFragment = base.getFragment("cartHeader").data("cart", cart).render()

        val responseCookie = NewCookie.Builder("shopping_cart")
            .value(Cart.toCookie(cart))
            .path("/")
            .maxAge(86400)
            .build()

        return Response.ok(htmlFragment)
            .cookie(responseCookie)
            .build()
    }
}
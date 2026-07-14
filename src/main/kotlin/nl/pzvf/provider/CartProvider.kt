package nl.pzvf.provider

import jakarta.enterprise.context.RequestScoped
import jakarta.ws.rs.Produces
import jakarta.ws.rs.container.ContainerRequestContext
import jakarta.ws.rs.container.ContainerRequestFilter
import jakarta.ws.rs.core.Cookie
import jakarta.ws.rs.ext.Provider
import nl.pzvf.domain.Cart

@Provider // Marks this as an official global HTTP lifecycle hook
@RequestScoped
class CartProvider : ContainerRequestFilter {

    private var activeCart: Cart = Cart()

    override fun filter(requestContext: ContainerRequestContext) {
        getCookie(requestContext)?.let { hydrate(it) }
    }

    fun getCookie(requestContext: ContainerRequestContext): Cookie? {
        return requestContext.cookies["shopping_cart"]
    }

    fun hydrate(cookie: Cookie) {
        this.activeCart = Cart.fromCookie(cookie.value)
    }

    @Produces
    @RequestScoped
    fun produceCart(): Cart {
        return this.activeCart
    }
}
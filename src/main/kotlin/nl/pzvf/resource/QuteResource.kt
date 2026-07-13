package nl.pzvf.resource

import io.quarkus.qute.Template
import io.quarkus.qute.TemplateInstance
import io.smallrye.common.annotation.Blocking
import jakarta.inject.Inject
import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.QueryParam
import jakarta.ws.rs.core.MediaType
import nl.pzvf.domain.Cart
import nl.pzvf.domain.Stamp
import java.util.stream.Collectors

@Path("/")
@Blocking
class QuteResource {

    @Inject
    lateinit var index: Template // Maps directly to index.html

    @Inject
    lateinit var cart: Cart

    @GET
    @Produces(MediaType.TEXT_HTML)
    fun mainPage(): TemplateInstance {
        return index.data("stamps", Stamp.generateDummyData())
            .data("activeCategory", "All")
            .data("cart", cart)
    }

    // HTMX Filter Callback
    @GET
    @Path("/filter")
    @Produces(MediaType.TEXT_HTML)
    fun filterStamps(@QueryParam("category") category: String): TemplateInstance {
        val allStamps = Stamp.generateDummyData()

        val filtered = allStamps.stream()
            .filter { s: Stamp? ->
                category.equals("All", ignoreCase = true) || s!!.category.equals(
                    category,
                    ignoreCase = true
                )
            }
            .collect(Collectors.toList())

        // CRITICAL: We fetch and render ONLY the internal fragment 'gridItems'
        return index.getFragment("gridItems")
            .data("stamps", filtered)
    }
}
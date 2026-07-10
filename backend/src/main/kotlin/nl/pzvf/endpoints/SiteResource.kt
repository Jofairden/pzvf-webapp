package nl.pzvf.endpoints

import jakarta.enterprise.context.RequestScoped
import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response
import nl.pzvf.domain.site.SiteMetadata

@Path("/site")
class SiteResource {
    @Path("/metadata")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    fun websiteTitle(): Response {
        return Response.ok(
            SiteMetadata(
                title = "Postzegelveiling Friesland",
                description = "Online stamp auction and marketplace for collectors.",
                keywords = listOf("stamps", "auction", "collectibles", "friesland")
            )
        ).build();
    }
}
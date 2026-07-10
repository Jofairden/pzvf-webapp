package nl.pzvf.endpoints

import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.PathParam
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response

@Path("/")
class SpaFallbackResource {
    @GET
    @Produces(MediaType.TEXT_HTML)
    fun root(): Response? {
        return indexHtml()
    }

    @GET
    @Path("{path: .*}")
    @Produces(MediaType.TEXT_HTML)
    fun spa(@PathParam("path") path: String?): Response? {
        if (path.isNullOrBlank()) {
            return indexHtml()
        }

        // Let API and Quarkus internal endpoints behave normally
        if (path.startsWith("api/") || path == "api" || path.startsWith("q/") || path == "q") {
            return Response.status(Response.Status.NOT_FOUND).build()
        }

        // If path looks like a file request (/assets/app.js, /favicon.ico), don't hijack it
        if (path.contains(".")) {
            return Response.status(Response.Status.NOT_FOUND).build()
        }

        return indexHtml()
    }

    private fun indexHtml(): Response? {
        val index = Thread.currentThread()
            .getContextClassLoader()
            .getResourceAsStream("META-INF/resources/index.html")

        if (index == null) {
            return Response.status(Response.Status.NOT_FOUND)
                .entity("Frontend not built yet. Run frontend build first.")
                .type(MediaType.TEXT_PLAIN)
                .build()
        }

        return Response.ok(index).type(MediaType.TEXT_HTML).build()
    }
}
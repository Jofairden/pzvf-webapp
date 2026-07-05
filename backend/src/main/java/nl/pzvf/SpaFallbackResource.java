package nl.pzvf;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.io.InputStream;

@Path("/")
public class SpaFallbackResource {

    @GET
    @Produces(MediaType.TEXT_HTML)
    public Response root() {
        return indexHtml();
    }

    @GET
    @Path("{path: .*}")
    @Produces(MediaType.TEXT_HTML)
    public Response spa(@PathParam("path") String path) {
        if (path == null || path.isBlank()) {
            return indexHtml();
        }

        // Let API and Quarkus internal endpoints behave normally
        if (path.startsWith("api/") || path.equals("api") || path.startsWith("q/") || path.equals("q")) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        // If path looks like a file request (/assets/app.js, /favicon.ico), don't hijack it
        if (path.contains(".")) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return indexHtml();
    }

    private Response indexHtml() {
        InputStream index = Thread.currentThread()
                .getContextClassLoader()
                .getResourceAsStream("META-INF/resources/index.html");

        if (index == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Frontend not built yet. Run frontend build first.")
                    .type(MediaType.TEXT_PLAIN)
                    .build();
        }

        return Response.ok(index).type(MediaType.TEXT_HTML).build();
    }
}
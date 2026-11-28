package cz.vutbr.fit.gja.l02.rest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.MatrixParam;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

import java.util.Map;

/**
 * <b>L02-E11 - REST parameters</b>
 * <p><b>Demonstrates:</b> a path, query and matrix parameter in one request.</p>
 * <p><b>Slides:</b> GJAe lecture 2, JAX-RS parameters.</p>
 * <p><b>Try it:</b> open /api/parameters/book;edition=2?language=en.</p>
 * <p><b>Pitfall:</b> a matrix parameter belongs to a path segment and uses a semicolon.</p>
 */
@Path("/parameters")
@Produces(MediaType.APPLICATION_JSON)
public class ParameterResource {
    @GET
    @Path("/{item}")
    // PITFALL: a matrix parameter is written as ;edition=2 inside the path segment,
    // not after "?" - in the query string it would be null here.
    public Map<String, String> compare(@PathParam("item") String item,
                                       @QueryParam("language") String language,
                                       @MatrixParam("edition") String edition) {
        return Map.of("path", item,
                "query", language == null ? "(missing)" : language,
                "matrix", edition == null ? "(missing)" : edition);
    }
}

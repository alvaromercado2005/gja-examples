package cz.vutbr.fit.gja.l02.rest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

/** REST version of the addition operation published by DocumentCalculator SOAP. */
@Path("/calculator/add")
public class CalculatorResource {
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public int add(@QueryParam("left") int left, @QueryParam("right") int right) {
        return Math.addExact(left, right);
    }
}

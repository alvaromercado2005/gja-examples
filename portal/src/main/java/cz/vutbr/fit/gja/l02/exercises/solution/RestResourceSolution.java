package cz.vutbr.fit.gja.l02.exercises.solution;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/** Sample answer for L02-X10. */
@Path("/solution/notes")
public class RestResourceSolution {
    private final Map<Long, String> notes = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong();

    @GET
    @Path("/{id}")
    @Produces(MediaType.TEXT_PLAIN)
    public String get(@PathParam("id") long id) {
        return notes.get(id);
    }

    @POST
    @Consumes(MediaType.TEXT_PLAIN)
    public long create(String body) {
        long id = nextId.incrementAndGet();
        notes.put(id, body);
        return id;
    }
}

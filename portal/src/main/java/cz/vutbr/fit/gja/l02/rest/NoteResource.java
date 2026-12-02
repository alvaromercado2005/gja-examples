package cz.vutbr.fit.gja.l02.rest;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * <b>L02-E10 - REST CRUD</b>
 * <p><b>Demonstrates:</b> resource paths, HTTP methods, JSON media types and response codes.</p>
 * <p><b>Slides:</b> GJA 2 (L02), slides 49-58.</p>
 * <p><b>Try it:</b> open the REST page and create, read, update and delete a note.</p>
 * <p><b>Pitfall:</b> a successful POST returns 201 and a Location header, not 200.</p>
 *
 * <p>Storage is deliberately in memory so this example teaches HTTP without introducing JPA.</p>
 */
@Path("/notes")
@Produces(MediaType.APPLICATION_JSON)
public class NoteResource {
    private static final ConcurrentMap<Long, Note> NOTES = new ConcurrentHashMap<>();
    private static final AtomicLong NEXT_ID = new AtomicLong();

    @GET
    public List<Note> list() {
        return NOTES.values().stream().sorted(Comparator.comparing(Note::getId)).toList();
    }

    @GET
    @Path("/{id}")
    public Response get(@PathParam("id") long id) {
        Note note = NOTES.get(id);
        return note == null ? Response.status(Response.Status.NOT_FOUND).build() : Response.ok(note).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response create(Note input, @Context UriInfo uri) {
        if (input == null || input.getText() == null || input.getText().isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
        long id = NEXT_ID.incrementAndGet();
        Note note = new Note(id, input.getText().trim());
        NOTES.put(id, note);
        return Response.created(uri.getAbsolutePathBuilder().path(Long.toString(id)).build()).entity(note).build();
    }

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response update(@PathParam("id") long id, Note input) {
        if (input == null || input.getText() == null || input.getText().isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
        Note replacement = new Note(id, input.getText().trim());
        // PITFALL: an absent id is not silently created by PUT in this example.
        return NOTES.replace(id, replacement) == null
                ? Response.status(Response.Status.NOT_FOUND).build()
                : Response.ok(replacement).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") long id) {
        return NOTES.remove(id) == null
                ? Response.status(Response.Status.NOT_FOUND).build()
                : Response.noContent().build();
    }
}

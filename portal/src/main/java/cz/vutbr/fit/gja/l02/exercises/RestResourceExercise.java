package cz.vutbr.fit.gja.l02.exercises;

import jakarta.ws.rs.Path;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * <b>L02-X10 - Exercise: REST resource</b>
 * <p><b>Task:</b> add GET and POST to a small REST notes resource (follow the TODO steps).</p>
 * <p><b>Check your solution:</b> remove @Disabled from
 * {@code src/test/java/cz/vutbr/fit/gja/person3/Person3ExerciseTest} and run mvn -pl portal test.</p>
 * <p><b>Sample solution:</b> exercises.solution.RestResourceSolution</p>
 */
@Path("/exercise/notes")
public class RestResourceExercise {
    protected final Map<Long, String> notes = new ConcurrentHashMap<>();

    // TODO (L02-X10, step 1): map this method to GET /{id} and bind id from the path.
    public String get(long id) {
        return null;
    }

    // TODO (L02-X10, step 2): map this method to POST and accept a text/plain body.
    public long create(String body) {
        return 0;
    }
}

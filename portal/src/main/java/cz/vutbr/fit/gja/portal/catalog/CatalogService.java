package cz.vutbr.fit.gja.portal.catalog;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Reads the catalog of lectures and examples once, when the application starts.
 *
 * <p>Files (in {@code portal/src/main/resources/catalog/}):</p>
 * <ul>
 *   <li>{@code lectures.json} - list of lectures (number, title, summary, topics);</li>
 *   <li>{@code lNN.json} - examples of lecture NN, one file per lecture.</li>
 * </ul>
 *
 * <p>Pages use it through EL as {@code #{catalog}}, for example
 * {@code #{catalog.lectures}} or {@code #{catalog.example('L00-E01').title}}.</p>
 *
 * <p>It is {@code @ApplicationScoped}: one instance for the whole application,
 * because the catalog never changes while the server is running.</p>
 */
@Named("catalog")
@ApplicationScoped
public class CatalogService {

    private static final Logger LOG = Logger.getLogger(CatalogService.class.getName());

    private final List<Lecture> lectures = new ArrayList<>();
    private final Map<String, Example> examplesById = new LinkedHashMap<>();

    /** Loads all catalog files. Called by CDI once, after the bean is created. */
    @PostConstruct
    void load() {
        Jsonb jsonb = JsonbBuilder.create();
        try {
            Lecture[] all = read(jsonb, "catalog/lectures.json", Lecture[].class);
            if (all == null) {
                LOG.severe("catalog/lectures.json not found - the menu will be empty");
                return;
            }
            for (Lecture lecture : all) {
                String file = String.format("catalog/l%02d.json", lecture.getNumber());
                Example[] examples = read(jsonb, file, Example[].class);
                List<Example> list = examples == null ? new ArrayList<>() : new ArrayList<>(Arrays.asList(examples));
                for (Example e : list) {
                    e.setLecture(lecture.getNumber());
                    Example previous = examplesById.put(e.getId(), e);
                    if (previous != null) {
                        LOG.warning(() -> "Duplicate example id " + e.getId() + " in " + file);
                    }
                }
                lecture.setExamples(list);
                lectures.add(lecture);
            }
            lectures.sort(Comparator.comparingInt(Lecture::getNumber));
            LOG.info(() -> "Catalog loaded: " + lectures.size() + " lectures, " + examplesById.size() + " examples");
        } catch (Exception e) {
            // A broken JSON file must not take the whole portal down: log it clearly instead.
            LOG.log(Level.SEVERE, "Could not load the catalog - check the JSON syntax of catalog/*.json", e);
        } finally {
            closeQuietly(jsonb);
        }
    }

    private static void closeQuietly(Jsonb jsonb) {
        try {
            jsonb.close();
        } catch (Exception e) {
            LOG.log(Level.FINE, "Could not close Jsonb", e);
        }
    }

    private static <T> T read(Jsonb jsonb, String resource, Class<T> type) throws IOException {
        try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream(resource)) {
            return in == null ? null : jsonb.fromJson(in, type);
        }
    }

    /** @return all lectures, ordered by number. */
    public List<Lecture> getLectures() {
        return lectures;
    }

    /**
     * @param number lecture number
     * @return the lecture, or {@code null} if it does not exist
     */
    public Lecture lecture(int number) {
        return lectures.stream().filter(l -> l.getNumber() == number).findFirst().orElse(null);
    }

    /**
     * @param id example id such as "L06-E03"
     * @return the example, or {@code null} if the id is unknown
     */
    public Example example(String id) {
        return examplesById.get(id);
    }

    /** @return the example with the given id, if it exists. */
    public Optional<Example> find(String id) {
        return Optional.ofNullable(examplesById.get(id));
    }

    /** @return total number of catalog entries (examples and exercises). */
    public int getTotal() {
        return examplesById.size();
    }
}

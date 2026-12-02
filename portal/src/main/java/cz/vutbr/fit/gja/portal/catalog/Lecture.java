package cz.vutbr.fit.gja.portal.catalog;

import jakarta.json.bind.annotation.JsonbTransient;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * One lecture of the course, read from {@code catalog/lectures.json}.
 *
 * <p>The examples of the lecture are NOT in lectures.json: each lecture has its own
 * file {@code catalog/lNN.json}, which {@link CatalogService} finds from the lecture
 * number. Adding an example only touches the file of its lecture.</p>
 */
public class Lecture implements Serializable {

    private static final long serialVersionUID = 1L;

    private int number;
    private String title;
    private String summary;
    /** Technologies covered, shown as tags on the home page. */
    private List<String> topics = new ArrayList<>();

    /** Filled in by {@link CatalogService} from catalog/lNN.json. */
    private List<Example> examples = new ArrayList<>();

    public Lecture() {
    }

    /** @return the code used in ids and folders, e.g. "L06". */
    @JsonbTransient
    public String getCode() {
        return String.format("L%02d", number);
    }

    /** @return number of examples that are not exercises. */
    @JsonbTransient
    public long getExampleCount() {
        return examples.stream().filter(e -> !e.isExercise()).count();
    }

    /** @return number of fill-in exercises. */
    @JsonbTransient
    public long getExerciseCount() {
        return examples.stream().filter(Example::isExercise).count();
    }

    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public List<String> getTopics() { return topics; }
    public void setTopics(List<String> topics) { this.topics = topics == null ? new ArrayList<>() : topics; }

    @JsonbTransient
    public List<Example> getExamples() { return examples; }
    void setExamples(List<Example> examples) { this.examples = examples; }
}

package cz.vutbr.fit.gja.portal.catalog;

import jakarta.json.bind.annotation.JsonbTransient;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * One entry of a lecture catalog ({@code catalog/lNN.json}).
 *
 * <p>Every example or exercise in the portal is described by one of these objects.
 * The JSON is read with Jakarta JSON Binding, which needs a public no-argument
 * constructor and getters/setters (a plain JavaBean).</p>
 *
 * <p>Example of the JSON:</p>
 * <pre>
 * {
 *   "id": "L06-E03",
 *   "title": "Persistence context identity",
 *   "slides": "10-11",
 *   "level": "basic",
 *   "page": "/l06/l06-e03.xhtml",
 *   "sources": ["java/cz/vutbr/fit/gja/l06/web/JpaLabBean.java",
 *               "webapp/l06/l06-e03.xhtml"],
 *   "summary": "Two find() calls for the same key return one Java instance in a persistence context.",
 *   "keyPoints": ["The first find loads a row and the second reuses the managed instance.",
 *                 "PITFALL: detach() removes the object from the persistence context."]
 * }
 * </pre>
 */
public class Example implements Serializable {

    private static final long serialVersionUID = 1L;

    /** Unique id: {@code LNN-ENN} for examples, {@code LNN-XNN} for exercises. */
    private String id;
    /** Short English title shown in the menu. */
    private String title;
    /** Slides of the lecture PDF covered by the example, e.g. "10-13". */
    private String slides;
    /** One of: basic, intermediate, extended, exercise. */
    private String level = "basic";
    /** Page inside the portal ("/l06/x.xhtml") or an absolute URL (Spring examples). */
    private String page;
    /** Source files to show, relative to WEB-INF/classes/sources/ ("java/..." or "webapp/..."). */
    private List<String> sources = new ArrayList<>();
    /** One or two sentences: what the student will learn. */
    private String summary;
    /** Things to notice when running it, including exam pitfalls. */
    private List<String> keyPoints = new ArrayList<>();

    /** Lecture number, filled in by {@link CatalogService} (not in the JSON). */
    private int lecture;

    public Example() {
    }

    /** @return true when the example lives outside the portal (e.g. the Spring Boot app). */
    @JsonbTransient
    public boolean isExternal() {
        return page != null && (page.startsWith("http://") || page.startsWith("https://"));
    }

    /** @return true for fill-in exercises. */
    @JsonbTransient
    public boolean isExercise() {
        return "exercise".equalsIgnoreCase(level);
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSlides() { return slides; }
    public void setSlides(String slides) { this.slides = slides; }
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    public String getPage() { return page; }
    public void setPage(String page) { this.page = page; }
    public List<String> getSources() { return sources; }
    public void setSources(List<String> sources) { this.sources = sources == null ? new ArrayList<>() : sources; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public List<String> getKeyPoints() { return keyPoints; }
    public void setKeyPoints(List<String> keyPoints) { this.keyPoints = keyPoints == null ? new ArrayList<>() : keyPoints; }
    @JsonbTransient
    public int getLecture() { return lecture; }
    void setLecture(int lecture) { this.lecture = lecture; }
}

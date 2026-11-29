package cz.vutbr.fit.gja.spring.data;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.HtmlUtils;

import cz.vutbr.fit.gja.spring.common.Pages;

/** Page of example L07-E03: searches the courses with {@link CourseRepository#findByName(String)}. */
@RestController
public class DataController {

    private final CourseRepository repository;

    public DataController(CourseRepository repository) {
        this.repository = repository;
    }

    @GetMapping(value = "/data", produces = MediaType.TEXT_HTML_VALUE)
    public String page(@RequestParam(name = "name", defaultValue = "Databases") String name) {
        List<Course> found = repository.findByName(name);
        StringBuilder demo = new StringBuilder();
        // The name comes from the URL: escape it before it goes into HTML (XSS, see L01-E02).
        demo.append("<form method=\"get\" action=\"/data\">Name: <input name=\"name\" value=\"")
                .append(HtmlUtils.htmlEscape(name)).append("\"> <button>findByName</button></form>");
        demo.append("<p>findByName(\"").append(HtmlUtils.htmlEscape(name)).append("\") returned <b>")
                .append(found.size()).append("</b> row(s):</p>");
        demo.append(table(found));
        demo.append("<p>findAll() returned:</p>").append(table(repository.findAll()));

        String explanation = "<h2>Spring Data JPA compared with lecture 6</h2><table>"
                + "<tr><th>JPA (L06)</th><th>Spring Data JPA</th></tr>"
                + "<tr><td><code>@PersistenceContext EntityManager em</code></td><td>an injected <code>CourseRepository</code></td></tr>"
                + "<tr><td><code>em.persist(c)</code>, <code>em.find(...)</code></td><td><code>save(c)</code>, <code>findById(id)</code></td></tr>"
                + "<tr><td><code>em.createQuery(\"... WHERE c.name = :n\")</code></td><td><code>findByName(String name)</code></td></tr>"
                + "<tr><td>you write the DAO class</td><td>Spring generates it from the interface</td></tr>"
                + "</table>"
                + "<div class=\"box pitfall\"><b>PITFALL:</b> the query is derived from the method name, so a typo in the "
                + "property name stops the application at startup.</div>";
        return Pages.render("L07-E03", "Spring Data JPA",
                "An entity and a JpaRepository with the derived query findByName: no DAO code to write.",
                demo.toString(), explanation,
                "data/Course.java", "data/CourseRepository.java", "data/DataSeeder.java", "data/DataController.java");
    }

    private static String table(List<Course> courses) {
        StringBuilder html = new StringBuilder("<table><tr><th>id</th><th>name</th><th>credits</th></tr>");
        for (Course c : courses) {
            html.append("<tr><td>").append(c.getId()).append("</td><td>").append(HtmlUtils.htmlEscape(c.getName()))
                    .append("</td><td>").append(c.getCredits()).append("</td></tr>");
        }
        return html.append("</table>").toString();
    }
}

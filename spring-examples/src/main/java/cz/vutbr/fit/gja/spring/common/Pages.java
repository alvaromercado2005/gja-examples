package cz.vutbr.fit.gja.spring.common;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

import org.springframework.core.io.ClassPathResource;
import org.springframework.util.StreamUtils;
import org.springframework.web.util.HtmlUtils;

/**
 * Builds the HTML page of every Spring example, so all of them look alike and each page shows its own source code
 * (the portal cannot show it: these pages live in a different application).
 *
 * <p>The sources are copied to {@code sources/java/} inside the jar by the {@code <resources>} section of
 * {@code spring-examples/pom.xml}.</p>
 */
public final class Pages {

    private static final String CSS = "body{font-family:system-ui,sans-serif;max-width:900px;margin:2rem auto;padding:0 1rem;color:#222}"
            + "h1{margin-bottom:.2rem}.tag{background:#e8eefc;border-radius:4px;padding:2px 8px;font-size:.85rem}"
            + ".box{background:#f6f8fa;border:1px solid #d0d7de;border-radius:6px;padding:12px 16px;margin:1rem 0}"
            + "pre{background:#0d1117;color:#e6edf3;padding:12px;border-radius:6px;overflow:auto;font-size:.85rem}"
            + "table{border-collapse:collapse}td,th{border:1px solid #ccc;padding:4px 10px;text-align:left}"
            + ".pitfall{background:#fdecea;border-color:#f5b5ae}nav a{margin-right:1rem}";

    private Pages() {
    }

    /**
     * Renders a complete example page.
     *
     * @param id          example id, e.g. {@code L07-E01}
     * @param title       page title
     * @param summary     what the student learns (plain text, escaped here)
     * @param demoHtml    the live demo (HTML written by the example; user input must already be escaped)
     * @param explanation HTML with the comparison with lectures 1 and 2 and the pitfall
     * @param sources     source files under {@code cz/vutbr/fit/gja/spring/}, e.g. {@code di/OrderService.java}
     * @return the HTML document
     */
    public static String render(String id, String title, String summary, String demoHtml, String explanation,
                                String... sources) {
        StringBuilder html = new StringBuilder(4096);
        html.append("<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"UTF-8\"><title>")
                .append(HtmlUtils.htmlEscape(id + " " + title)).append("</title><style>").append(CSS)
                .append("</style></head><body>");
        html.append("<nav><a href=\"/di\">L07-E01 DI</a><a href=\"/mvc\">L07-E02 MVC / REST</a>")
                .append("<a href=\"/data\">L07-E03 Data JPA</a>")
                .append("<a href=\"http://localhost:8080/gja/lecture.xhtml?n=7\">Back to the portal</a></nav>");
        html.append("<h1>").append(HtmlUtils.htmlEscape(title)).append("</h1><span class=\"tag\">")
                .append(HtmlUtils.htmlEscape(id)).append("</span>");
        html.append("<p>").append(HtmlUtils.htmlEscape(summary)).append("</p>");
        html.append("<h2>Live demo</h2><div class=\"box\">").append(demoHtml).append("</div>");
        html.append(explanation);
        html.append("<h2>Source code</h2>");
        for (String source : sources) {
            html.append("<h3>").append(HtmlUtils.htmlEscape(source)).append("</h3><pre><code>")
                    .append(HtmlUtils.htmlEscape(readSource(source))).append("</code></pre>");
        }
        return html.append("</body></html>").toString();
    }

    private static String readSource(String source) {
        ClassPathResource resource = new ClassPathResource("sources/java/cz/vutbr/fit/gja/spring/" + source);
        try {
            return StreamUtils.copyToString(resource.getInputStream(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            // Not fatal: the demo still works (for example when the code runs from an IDE without the copy).
            return "// Source not found on the classpath: " + source;
        } catch (UncheckedIOException e) {
            return "// Source not readable: " + source;
        }
    }
}

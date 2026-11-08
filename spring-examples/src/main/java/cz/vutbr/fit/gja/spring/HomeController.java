package cz.vutbr.fit.gja.spring;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Placeholder home page of the Spring examples, so the module runs from day one.
 * Person 2 replaces it with the real lecture 7 examples.
 */
@RestController
public class HomeController {

    /** @return a minimal HTML page with a link back to the portal */
    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public String home() {
        return """
                <!DOCTYPE html>
                <html><head><meta charset="UTF-8"><title>GJAe - Spring examples</title></head>
                <body style="font-family:system-ui,sans-serif;max-width:720px;margin:40px auto">
                  <h1>Lecture 7 - Spring</h1>
                  <p>The Spring examples are being written.</p>
                  <p><a href="http://localhost:8080/gja/lecture.xhtml?n=7">Back to the GJAe Examples portal</a></p>
                </body></html>
                """;
    }
}

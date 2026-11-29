package cz.vutbr.fit.gja.spring.mvc;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <b>L07-E02 - Spring MVC / REST controller</b>
 *
 * <p><b>Demonstrates:</b> a {@code @RestController} whose method is mapped with {@code @GetMapping}. It returns a
 * Java object and Spring converts it to JSON: no {@code HttpServletResponse}, no {@code PrintWriter}.</p>
 *
 * <p><b>Slides:</b> GJA 7 (Spring), Spring MVC and Spring Boot.</p>
 *
 * <p><b>Try it:</b> open <a href="http://localhost:8081/mvc">http://localhost:8081/mvc</a> and press the button,
 * or call <a href="http://localhost:8081/api/hello/World">/api/hello/World</a> directly.</p>
 *
 * <p><b>Pitfall:</b> give the name in {@code @PathVariable("name")} explicitly: without the
 * {@code -parameters} compiler flag Spring cannot read the Java parameter name.</p>
 */
@RestController
@RequestMapping("/api/hello")
public class HelloRestController {

    // Compare with HelloServlet (L01-E01): there you read the request, set the content type and write the
    // text yourself. Here the mapping, the path variable and the JSON conversion are declared.
    @GetMapping("/{name}")
    public Greeting hello(@PathVariable("name") String name) {
        return new Greeting("Hello, " + name + "!", name.length());
    }
}

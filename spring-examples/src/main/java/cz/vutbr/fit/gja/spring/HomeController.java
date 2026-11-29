package cz.vutbr.fit.gja.spring;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Entry point of the Spring examples: {@code http://localhost:8081/} redirects to the first
 * example ({@code /di}, L07-E01), so the address in the README opens a real page.
 *
 * <p>It is a {@code @Controller}, not a {@code @RestController}: only then is the returned
 * {@code "redirect:..."} treated as a view name (an HTTP 302) instead of being sent as text.</p>
 */
@Controller
public class HomeController {

    /** @return a redirect to the first Spring example */
    @GetMapping("/")
    public String home() {
        return "redirect:/di";
    }
}

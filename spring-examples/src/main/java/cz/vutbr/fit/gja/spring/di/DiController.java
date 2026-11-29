package cz.vutbr.fit.gja.spring.di;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import cz.vutbr.fit.gja.spring.common.Pages;

/**
 * Page of example L07-E01. It receives TWO beans by constructor injection and shows that Spring gave the
 * same {@link TaxCalculator} to both (singleton scope).
 */
@RestController
public class DiController {

    private final OrderService orderService;
    private final TaxCalculator taxCalculator;

    public DiController(OrderService orderService, TaxCalculator taxCalculator) {
        this.orderService = orderService;
        this.taxCalculator = taxCalculator;
    }

    @GetMapping(value = "/di", produces = MediaType.TEXT_HTML_VALUE)
    public String page() {
        String demo = "<p>OrderService.totalWithTax(100) = <b>" + orderService.totalWithTax(100) + "</b></p>"
                + "<p>OrderService and this controller received the same TaxCalculator instance: <b>"
                + orderService.usesSameCalculator(taxCalculator) + "</b></p>";
        String explanation = "<h2>Spring DI compared with CDI (lecture 2)</h2><table>"
                + "<tr><th>CDI (L02-E06)</th><th>Spring</th></tr>"
                + "<tr><td><code>@Inject</code></td><td><code>@Autowired</code>, or nothing with a single constructor</td></tr>"
                + "<tr><td><code>@ApplicationScoped</code> on the bean</td><td><code>@Component</code> / <code>@Service</code>: singleton by default</td></tr>"
                + "<tr><td>bean discovery: <code>beans.xml</code></td><td>component scan from <code>@SpringBootApplication</code></td></tr>"
                + "<tr><td>client proxy for normal scopes</td><td>the real object for singletons</td></tr>"
                + "</table>"
                + "<div class=\"box pitfall\"><b>PITFALL:</b> the bean must be in a package below "
                + "<code>cz.vutbr.fit.gja.spring</code>, or the component scan never sees it and startup fails "
                + "with <i>No qualifying bean of type</i>.</div>";
        return Pages.render("L07-E01", "Dependency injection with Spring",
                "A @Service receives its dependency through the constructor; compare it with CDI.",
                demo, explanation, "di/TaxCalculator.java", "di/OrderService.java", "di/DiController.java");
    }
}

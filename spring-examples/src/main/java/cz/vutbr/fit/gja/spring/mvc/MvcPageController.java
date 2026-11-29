package cz.vutbr.fit.gja.spring.mvc;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import cz.vutbr.fit.gja.spring.common.Pages;

/** Page of example L07-E02: a button that calls {@link HelloRestController} from the browser. */
@RestController
public class MvcPageController {

    @GetMapping(value = "/mvc", produces = MediaType.TEXT_HTML_VALUE)
    public String page() {
        String demo = "<p>Name: <input id=\"name\" value=\"World\"> <button id=\"go\">GET /api/hello/{name}</button></p>"
                + "<pre id=\"out\" style=\"min-height:2em\">(press the button)</pre>"
                // textContent, never innerHTML: the answer contains what the user typed (XSS).
                + "<script>document.getElementById('go').onclick=function(){"
                + "var n=encodeURIComponent(document.getElementById('name').value);"
                + "fetch('/api/hello/'+n).then(function(r){return r.text().then(function(t){"
                + "document.getElementById('out').textContent=r.status+' '+t;});});};</script>";
        String explanation = "<h2>Spring MVC compared with a servlet (lecture 1)</h2><table>"
                + "<tr><th>Servlet (L01)</th><th>Spring MVC</th></tr>"
                + "<tr><td><code>@WebServlet(urlPatterns = \"/l01/hello\")</code></td><td><code>@RequestMapping</code> / <code>@GetMapping</code></td></tr>"
                + "<tr><td><code>doGet(request, response)</code></td><td>any method, parameters declared by annotations</td></tr>"
                + "<tr><td><code>request.getParameter(...)</code></td><td><code>@PathVariable</code>, <code>@RequestParam</code></td></tr>"
                + "<tr><td>write the body with a <code>PrintWriter</code></td><td>return an object, Jackson writes the JSON</td></tr>"
                + "<tr><td>one servlet class per URL</td><td>one controller class, many methods</td></tr>"
                + "</table>"
                + "<p>Under the hood Spring MVC is still ONE servlet, the <code>DispatcherServlet</code>, that "
                + "chooses the controller method for each request (a front controller).</p>"
                + "<div class=\"box pitfall\"><b>PITFALL:</b> <code>@RestController</code> = <code>@Controller</code> + "
                + "<code>@ResponseBody</code>. With a plain <code>@Controller</code> a returned String is "
                + "the NAME OF A VIEW, not the body.</div>";
        return Pages.render("L07-E02", "Spring MVC and REST",
                "A @RestController with @GetMapping returns an object and Spring writes it as JSON.",
                demo, explanation, "mvc/HelloRestController.java", "mvc/Greeting.java", "mvc/MvcPageController.java");
    }
}

package cz.vutbr.fit.gja.l02.rest;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.io.Serializable;

import static jakarta.faces.context.FacesContext.getCurrentInstance;

/**
 * <b>L02-E12 - JAX-RS client</b>
 * <p><b>Demonstrates:</b> ClientBuilder, target, request and typed HTTP methods.</p>
 * <p><b>Slides:</b> GJA 2 (L02), slides 53-58.</p>
 * <p><b>Try it:</b> use the four buttons on the REST client page and read status/body.</p>
 * <p><b>Pitfall:</b> close both Response and Client to release connections.</p>
 */
@Named("l02RestClient")
@ViewScoped
public class RestClientBean implements Serializable {
    private String text = "First note";
    private Long id = 1L;
    private String result = "Press a button to make a request.";

    public void list() { request("GET", false); }
    public void create() { request("POST", true); }
    public void update() { request("PUT", true); }
    public void delete() { request("DELETE", false); }

    private void request(String method, boolean body) {
        HttpServletRequest req = (HttpServletRequest) getCurrentInstance().getExternalContext().getRequest();
        // The REST resource is deployed in this WAR, so the client calls it through
        // WildFly's local HTTP port and the application's context path.
        String base = "http://127.0.0.1:" + req.getLocalPort() + req.getContextPath() + "/api/notes";
        String url = (method.equals("PUT") || method.equals("DELETE")) ? base + "/" + id : base;
        try (Client client = ClientBuilder.newClient()) {
            Response response = switch (method) {
                case "GET" -> client.target(url).request(MediaType.APPLICATION_JSON).get();
                case "POST" -> client.target(url).request(MediaType.APPLICATION_JSON)
                        .post(Entity.json(new Note(null, text)));
                case "PUT" -> client.target(url).request(MediaType.APPLICATION_JSON)
                        .put(Entity.json(new Note(null, text)));
                case "DELETE" -> client.target(url).request(MediaType.APPLICATION_JSON).delete();
                default -> throw new IllegalArgumentException(method);
            };
            try (response) {
                // PITFALL: a 404 or 500 still returns a Response - check getStatus() before
                // treating the body as a valid note.
                String responseBody = response.hasEntity() ? response.readEntity(String.class) : "(empty body)";
                result = method + " " + url + "\nHTTP " + response.getStatus()
                        + "\nLocation: " + response.getHeaderString("Location") + "\n" + responseBody;
            }
        } catch (RuntimeException ex) {
            result = method + " " + url + "\nRequest failed: " + ex.getMessage();
        }
    }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getResult() { return result; }
}

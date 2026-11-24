package cz.vutbr.fit.gja.l02;

import cz.vutbr.fit.gja.l02.soap.SoapClientBean;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import static jakarta.faces.context.FacesContext.getCurrentInstance;

/**
 * <b>L02-EXT - REST vs SOAP side by side</b>
 *
 * <p><b>Demonstrates:</b> the same "add" operation invoked as a REST resource and as a
 * document/literal SOAP service in one request, so their contracts and results can be compared.</p>
 *
 * <p><b>Slides:</b> GJA 2 (Testing, Maven and JAX); slide numbers still to be filled in the catalog.</p>
 *
 * <p><b>Try it:</b> Lecture 2 &gt; REST vs SOAP, press "Run both clients" and compare the
 * HTTP status of the REST call with the typed SOAP result.</p>
 *
 * <p><b>Pitfall:</b> SOAP and REST are not interchangeable wire formats.</p>
 */
@Named("l02Comparison")
@RequestScoped
public class ComparisonBean {
    @Inject private SoapClientBean soap;
    private String result = "Press Run to call both services.";

    public void run() {
        HttpServletRequest req = (HttpServletRequest) getCurrentInstance().getExternalContext().getRequest();
        String url = "http://127.0.0.1:" + req.getLocalPort() + req.getContextPath()
                + "/api/calculator/add";
        try (Client client = ClientBuilder.newClient();
             Response response = client.target(url).queryParam("left", 2).queryParam("right", 3)
                     .request(MediaType.TEXT_PLAIN).get()) {
            String restResult = "GET " + url + "?left=2&right=3\nHTTP " + response.getStatus()
                    + "\nResult: " + response.readEntity(String.class);
            // PITFALL: REST and SOAP are not interchangeable wire formats - the same "add"
            // is an HTTP GET with a status code here and a typed WSDL operation there.
            soap.callDocument();
            result = "REST:\n" + restResult + "\n\nSOAP:\n" + soap.getResult();
        } catch (RuntimeException ex) {
            result = "Comparison failed: " + ex.getMessage();
        }
    }

    public String getResult() { return result; }
}

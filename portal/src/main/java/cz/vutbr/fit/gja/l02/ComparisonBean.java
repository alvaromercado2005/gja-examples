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

/** L02-EXT: invoke the two local service styles in the same request. */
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
            soap.callDocument();
            result = "REST:\n" + restResult + "\n\nSOAP:\n" + soap.getResult();
        } catch (RuntimeException ex) {
            result = "Comparison failed: " + ex.getMessage();
        }
    }

    public String getResult() { return result; }
}

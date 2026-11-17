package cz.vutbr.fit.gja.l02.soap;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.xml.ws.Service;

import javax.xml.namespace.QName;
import java.net.URL;

import static jakarta.faces.context.FacesContext.getCurrentInstance;

/**
 * <b>L02-E14 - SOAP client</b>
 * <p><b>Demonstrates:</b> a typed JAX-WS client obtained from a generated WSDL.</p>
 * <p><b>Slides:</b> GJAe lecture 2, JAX-WS.</p>
 * <p><b>Try it:</b> call both ports from the SOAP page and compare their WSDL bindings.</p>
 * <p><b>Pitfall:</b> a WSDL service QName and port QName must match the published contract.</p>
 */
@Named("l02SoapClient")
@RequestScoped
public class SoapClientBean {
    private static final String NS = "https://gja.fit.vutbr.cz/examples/soap";
    private int left = 2;
    private int right = 3;
    private String result = "Press a button to call the SOAP endpoint.";

    public void callDocument() {
        try {
            Service service = load("DocumentCalculatorService");
            DocumentCalculatorPortType port = service.getPort(
                    new QName(NS, "DocumentCalculatorPort"), DocumentCalculatorPortType.class);
            result = "Document/literal result: " + port.add(left, right);
        } catch (Exception ex) {
            result = "Document call failed: " + ex.getMessage();
        }
    }

    public void callRpc() {
        try {
            Service service = load("RpcCalculatorService");
            RpcCalculatorPortType port = service.getPort(
                    new QName(NS, "RpcCalculatorPort"), RpcCalculatorPortType.class);
            result = "RPC/literal result: " + port.add(left, right);
        } catch (Exception ex) {
            result = "RPC call failed: " + ex.getMessage();
        }
    }

    private Service load(String serviceName) throws Exception {
        HttpServletRequest req = (HttpServletRequest) getCurrentInstance().getExternalContext().getRequest();
        URL wsdl = new URL("http://127.0.0.1:" + req.getLocalPort() + req.getContextPath()
                + "/" + serviceName + "?wsdl");
        return Service.create(wsdl, new QName(NS, serviceName));
    }

    public int getLeft() { return left; }
    public void setLeft(int left) { this.left = left; }
    public int getRight() { return right; }
    public void setRight(int right) { this.right = right; }
    public String getResult() { return result; }
}

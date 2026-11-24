package cz.vutbr.fit.gja.l02.soap;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;

/**
 * <b>L02-E14 - Document-style SOAP</b>
 * <p><b>Demonstrates:</b> a code-first JAX-WS endpoint with generated WSDL.</p>
 * <p><b>Slides:</b> GJAe lecture 2, SOAP and JAX-WS.</p>
 * <p><b>Try it:</b> open the SOAP page, inspect the WSDL and call add.</p>
 * <p><b>Pitfall:</b> document and RPC styles produce different request wrappers.</p>
 */
@WebService(serviceName = "DocumentCalculatorService", portName = "DocumentCalculatorPort",
        targetNamespace = "https://gja.fit.vutbr.cz/examples/soap")
@SOAPBinding(style = SOAPBinding.Style.DOCUMENT, use = SOAPBinding.Use.LITERAL)
public class DocumentCalculator {
    @WebMethod
    public int add(@WebParam(name = "left") int left, @WebParam(name = "right") int right) {
        return left + right;
    }
}

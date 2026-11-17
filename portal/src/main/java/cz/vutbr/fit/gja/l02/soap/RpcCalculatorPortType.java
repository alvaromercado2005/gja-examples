package cz.vutbr.fit.gja.l02.soap;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;

/** Typed JAX-WS client view of the generated RPC-style WSDL port. */
@WebService(name = "RpcCalculator", targetNamespace = "https://gja.fit.vutbr.cz/examples/soap")
@SOAPBinding(style = SOAPBinding.Style.RPC, use = SOAPBinding.Use.LITERAL)
public interface RpcCalculatorPortType {
    @WebMethod
    int add(@WebParam(name = "left") int left, @WebParam(name = "right") int right);
}

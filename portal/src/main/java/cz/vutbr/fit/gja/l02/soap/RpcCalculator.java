package cz.vutbr.fit.gja.l02.soap;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;

/** RPC-style counterpart of DocumentCalculator for comparing generated WSDL. */
@WebService(serviceName = "RpcCalculatorService", portName = "RpcCalculatorPort",
        targetNamespace = "https://gja.fit.vutbr.cz/examples/soap")
@SOAPBinding(style = SOAPBinding.Style.RPC, use = SOAPBinding.Use.LITERAL)
public class RpcCalculator {
    @WebMethod
    public int add(@WebParam(name = "left") int left, @WebParam(name = "right") int right) {
        return left + right;
    }
}

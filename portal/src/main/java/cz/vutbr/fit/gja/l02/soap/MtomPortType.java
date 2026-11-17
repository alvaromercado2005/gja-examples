package cz.vutbr.fit.gja.l02.soap;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

/** Typed client contract for the MTOM endpoint. */
@WebService(name = "MtomEndpoint", targetNamespace = "https://gja.fit.vutbr.cz/examples/soap")
public interface MtomPortType {
    @WebMethod
    int length(@WebParam(name = "data") byte[] data);
}

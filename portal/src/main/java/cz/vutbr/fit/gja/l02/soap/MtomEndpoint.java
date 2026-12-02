package cz.vutbr.fit.gja.l02.soap;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import jakarta.xml.ws.soap.MTOM;

/**
 * <b>L02-E15 - MTOM binary transfer</b>
 * <p><b>Demonstrates:</b> binary data in a SOAP operation with MTOM enabled.</p>
 * <p><b>Slides:</b> GJA 2 (L02), slide 86.</p>
 * <p><b>Try it:</b> upload a small file on the MTOM page and compare its byte length.</p>
 * <p><b>Pitfall:</b> base64Binary in WSDL alone does not enable MTOM optimization.</p>
 */
@WebService(serviceName = "MtomService", portName = "MtomPort",
        targetNamespace = "https://gja.fit.vutbr.cz/examples/soap")
// PITFALL: A base64Binary type in the WSDL does not enable MTOM by itself;
// without @MTOM, the bytes are sent inline as base64 text (about 33% larger).
@MTOM(enabled = true, threshold = 0)
public class MtomEndpoint {
    @WebMethod
    public int length(@WebParam(name = "data") byte[] data) {
        return data == null ? 0 : data.length;
    }
}

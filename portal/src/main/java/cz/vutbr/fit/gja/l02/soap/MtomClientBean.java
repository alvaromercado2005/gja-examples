package cz.vutbr.fit.gja.l02.soap;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;
import jakarta.xml.ws.Service;
import jakarta.xml.ws.soap.MTOMFeature;

import javax.xml.namespace.QName;
import java.net.URL;

import static jakarta.faces.context.FacesContext.getCurrentInstance;

/** Calls the MTOM SOAP endpoint with bytes read from the uploaded file. */
@Named("l02Mtom")
@RequestScoped
public class MtomClientBean {
    private Part file;
    private String result = "Choose a file of up to 1 MB.";

    public void send() {
        if (file == null) {
            result = "Choose a file first.";
            return;
        }
        if (file.getSize() > 1_000_000) {
            result = "The demo accepts files of up to 1 MB.";
            return;
        }
        try {
            byte[] bytes = file.getInputStream().readAllBytes();
            HttpServletRequest req = (HttpServletRequest) getCurrentInstance().getExternalContext().getRequest();
            URL wsdl = new URL("http://127.0.0.1:" + req.getLocalPort() + req.getContextPath()
                    + "/MtomService?wsdl");
            String ns = "https://gja.fit.vutbr.cz/examples/soap";
            Service service = Service.create(wsdl, new QName(ns, "MtomService"));
            MtomPortType port = service.getPort(new QName(ns, "MtomPort"), MtomPortType.class,
                    new MTOMFeature(true, 0));
            int received = port.length(bytes);
            result = "File: " + file.getSubmittedFileName() + "\nBytes sent: " + bytes.length
                    + "\nBytes received by SOAP endpoint: " + received;
        } catch (Exception ex) {
            result = "MTOM call failed: " + ex.getMessage();
        }
    }

    public Part getFile() { return file; }
    public void setFile(Part file) { this.file = file; }
    public String getResult() { return result; }
}

package cz.vutbr.fit.gja.l02.xml;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

import java.io.StringReader;
import java.io.StringWriter;

/**
 * <b>L02-E13 - JAXB round trip</b>
 * <p><b>Demonstrates:</b> marshaling an annotated object and unmarshaling its XML.</p>
 * <p><b>Slides:</b> GJA 2 (L02), slides 64-66.</p>
 * <p><b>Try it:</b> enter a name, press Round trip, inspect XML and restored fields.</p>
 * <p><b>Pitfall:</b> an XML root name and a no-argument constructor are needed here.</p>
 */
@Named("l02Jaxb")
@RequestScoped
public class JaxbBean {
    private String name = "Ada";
    private String xml;
    private String restored;

    public void roundTrip() {
        try {
            JAXBContext context = JAXBContext.newInstance(Student.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            StringWriter writer = new StringWriter();
            marshaller.marshal(new Student(name, "GJAe"), writer);
            xml = writer.toString();
            Unmarshaller unmarshaller = context.createUnmarshaller();
            Student student = (Student) unmarshaller.unmarshal(new StringReader(xml));
            restored = student.getName() + " studies " + student.getCourse();
        } catch (JAXBException ex) {
            restored = "XML conversion failed: " + ex.getMessage();
        }
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getXml() { return xml; }
    public String getRestored() { return restored; }
}

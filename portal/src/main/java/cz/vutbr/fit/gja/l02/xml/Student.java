package cz.vutbr.fit.gja.l02.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

/** XML model used by the JAXB round-trip example. */
@XmlRootElement(name = "student")
@XmlAccessorType(XmlAccessType.FIELD)
public class Student {
    @XmlElement(required = true)
    private String name;

    @XmlElement(required = true)
    private String course;

    // PITFALL: JAXB creates the object through this no-argument constructor;
    // without it unmarshalling fails at runtime.
    public Student() {
    }

    public Student(String name, String course) {
        this.name = name;
        this.course = course;
    }

    public String getName() { return name; }
    public String getCourse() { return course; }
}

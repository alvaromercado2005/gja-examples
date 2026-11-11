package cz.vutbr.fit.gja.l02.hello;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named("l02HelloBean")
@RequestScoped
public class HelloBean {
    private String name = "World";

    public String getMessage() {
        return "Hello, " + name + "!";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
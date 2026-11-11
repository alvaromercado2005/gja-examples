package cz.vutbr.fit.gja.l02.form;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named("l02FormBean")
@RequestScoped
public class FormBean {
    private String fullName;
    private int age;

    // Action method when submitting the form
    public String submitForm() {
        // Here you can process data if needed before navigating
        return "result.xhtml?faces-redirect=true";
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
package cz.vutbr.fit.gja.l02.validation;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

@Named("l02ValidationBean")
@RequestScoped
public class ValidationBean {

    @NotEmpty(message = "Username is required.")
    @Size(min = 3, max = 20, message = "Username must be between 3 and 20 characters.")
    private String username;

    @NotEmpty(message = "Email address is required.")
    @Email(message = "Must be a valid email format.")
    private String email;

    public String validateAndSubmit() {
        // If validations pass, redirect to success view
        return "success.xhtml?faces-redirect=true";
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
package cz.vutbr.fit.gja.l02.session;

import java.io.Serializable;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

@Named("l02SessionBean")
@SessionScoped
public class SessionBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private int visitCount = 0;

    // Increment visit counter each time the user accesses or reloads
    public int getVisitCount() {
        visitCount++;
        return visitCount;
    }

    public void setVisitCount(int visitCount) {
        this.visitCount = visitCount;
    }
}
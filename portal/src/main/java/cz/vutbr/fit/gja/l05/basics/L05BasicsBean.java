package cz.vutbr.fit.gja.l05.basics;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * <b>L05-E01 - PrimeFaces Basic Components: p:growl, p:dialog and p:ajax</b>
 *
 * <p><b>Demonstrates:</b> combining PrimeFaces partial AJAX listeners ({@code p:ajax}),
 * modal dialogs ({@code p:dialog} controlled via {@code PF('widgetVar').show()}), and
 * floating toast notifications ({@code p:growl}) inside a {@code @ViewScoped} bean.</p>
 *
 * <p><b>Slides:</b> GJA 5 (PrimeFaces), slides 8–16.</p>
 *
 * <p><b>Try it:</b> type a name or change the role to see {@code p:ajax} update the
 * live preview and {@code gja-log} immediately; then click "Open confirmation dialog"
 * to inspect the summary inside a modal {@code p:dialog} and trigger a {@code p:growl}
 * toast notification.</p>
 *
 * <p><b>Pitfall:</b> {@code <p:growl>} is not refreshed automatically on AJAX postbacks
 * unless its component ID is listed in {@code update="..."} (or {@code autoUpdate="true"}
 * is enabled). Without updating {@code growl}, queued {@code FacesMessage} instances
 * stay invisible on screen.</p>
 */
@Named("l05BasicsBean")
@ViewScoped
public class L05BasicsBean implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    private String attendeeName;
    private String role = "Backend Developer";
    private int confirmedCount = 0;
    private final List<String> eventLog = new ArrayList<>();

    @PostConstruct
    public void init() {
        log("Initialized @ViewScoped L05BasicsBean.");
    }

    public void onLiveChange() {
        String nameDisplay = (attendeeName == null || attendeeName.isBlank()) ? "(empty)" : attendeeName.trim();
        log("p:ajax listener -> attendeeName=\"" + nameDisplay + "\", role=\"" + role + "\"");
    }

    public void prepareDialog() {
        log("Opened modal p:dialog for attendee=\"" + attendeeName.trim() + "\" (" + role + ")");
    }

    public void confirmRegistration() {
        confirmedCount++;
        String summary = attendeeName.trim() + " (" + role + ")";
        log("Confirmed #" + confirmedCount + ": " + summary + " -> queued FacesMessage for p:growl");

        // PITFALL: p:growl must be targeted in update="growl" on the triggering p:commandButton,
        // otherwise this FacesMessage is added to FacesContext but never displayed as a toast.
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO,
                        "Registration confirmed (#" + confirmedCount + ")",
                        summary));

        attendeeName = "";
    }

    public void clearLog() {
        eventLog.clear();
    }

    private void log(String message) {
        eventLog.add("[" + LocalTime.now().format(TIME_FMT) + "] " + message);
    }

    public List<String> getAvailableRoles() {
        return List.of("Backend Developer", "Frontend Engineer", "DevOps Architect", "QA Automation");
    }

    public String getAttendeeName() { return attendeeName; }
    public void setAttendeeName(String attendeeName) { this.attendeeName = attendeeName; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public int getConfirmedCount() { return confirmedCount; }

    public String getEventLogText() { return String.join("\n", eventLog); }
}
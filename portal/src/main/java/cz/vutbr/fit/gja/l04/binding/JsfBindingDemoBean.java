package cz.vutbr.fit.gja.l04.binding;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.component.html.HtmlInputText;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

import java.util.ArrayList;
import java.util.List;

/**
 * <b>L04-E15 - JSF value vs. binding attributes</b>
 *
 * <p><b>Demonstrates:</b> the difference between {@code value="#{bean.prop}"} (which binds
 * only the domain data value) and {@code binding="#{bean.component}"} (which binds the entire
 * server-side {@link HtmlInputText} {@code UIComponent} instance from the JSF component tree).</p>
 *
 * <p><b>Slides:</b> GJA 4 (EJB and Jakarta Faces), slides 57 and 64.</p>
 *
 * <p><b>Try it:</b> open Lecture 4 &gt; Value vs. Component Binding, type some text, and click
 * "Inspect value &amp; UIComponent" to see both the String value and the Java component metadata.
 * Then click "Highlight via binding" to mutate the {@code HtmlInputText} instance directly in Java.</p>
 *
 * <p><b>Pitfall:</b> {@code UIComponent} instances are <em>not</em> {@link java.io.Serializable}
 * and are tied to a single request's component tree. Always place {@code binding} properties on a
 * {@code @RequestScoped} bean — putting them on {@code @ViewScoped} or {@code @SessionScoped}
 * causes serialization failures or stale component tree errors.</p>
 *
 * @see jakarta.faces.component.html.HtmlInputText
 */
// PITFALL: Must be @RequestScoped! UIComponent is not Serializable and cannot live across requests
// in @ViewScoped or @SessionScoped beans.
@Named("l04JsfBindingDemoBean")
@RequestScoped
public class JsfBindingDemoBean {

    private static final String DEFAULT_STYLE =
            "padding:6px 10px; border:1px solid #cbd5e1; border-radius:4px; width:240px;";
    private static final String HIGHLIGHT_STYLE =
            "padding:6px 10px; border:2px solid #2e75b6; border-radius:4px; width:240px; background:#eaf1f8; font-weight:600;";

    // 1. Data binding (value="..."): holds only the String value entered by the user.
    private String textValue = "Jakarta Faces";

    // 2. Component binding (binding="..."): holds the actual UIComponent node in UIViewRoot.
    private HtmlInputText inputComponent;

    private final List<String> logLines = new ArrayList<>();

    /** Reads both the data value and the underlying UIComponent instance properties. */
    public void inspect() {
        logLines.clear();
        FacesContext ctx = FacesContext.getCurrentInstance();
        logLines.add("=== Inspecting value vs. binding ===");
        logLines.add("1) value=\"#{...}\" (domain data): \"" + textValue + "\"");

        if (inputComponent != null) {
            logLines.add("2) binding=\"#{...}\" (UIComponent object):");
            logLines.add("   - Java class : " + inputComponent.getClass().getName());
            logLines.add("   - Identity   : @" + Integer.toHexString(System.identityHashCode(inputComponent)));
            logLines.add("   - Client ID  : " + inputComponent.getClientId(ctx));
            logLines.add("   - Valid      : " + inputComponent.isValid() + " | Required: " + inputComponent.isRequired());
            logLines.add("   - Inline CSS : " + inputComponent.getStyle());
        }
    }

    /** Programmatically modifies the UIComponent instance through its binding reference. */
    public void highlightComponent() {
        if (inputComponent != null) {
            inputComponent.setStyle(HIGHLIGHT_STYLE);
        }
        inspect();
        logLines.add("-> Mutated HtmlInputText.setStyle(...) directly via binding reference!");
    }

    /** Restores the default inline style on the UIComponent instance. */
    public void resetComponentStyle() {
        if (inputComponent != null) {
            inputComponent.setStyle(DEFAULT_STYLE);
        }
        inspect();
        logLines.add("-> Reset HtmlInputText style back to default via binding reference.");
    }

    public String getTextValue() {
        return textValue;
    }

    public void setTextValue(String textValue) {
        this.textValue = textValue;
    }

    public HtmlInputText getInputComponent() {
        return inputComponent;
    }

    public void setInputComponent(HtmlInputText inputComponent) {
        this.inputComponent = inputComponent;
    }

    public String getDefaultStyle() {
        return DEFAULT_STYLE;
    }

    public String getLogText() {
        return String.join("\n", logLines);
    }
}
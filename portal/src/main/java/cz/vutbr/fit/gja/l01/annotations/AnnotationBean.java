package cz.vutbr.fit.gja.l01.annotations;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

/**
 * <b>L01-E06 - Custom Annotations and Reflection</b>
 *
 * <p><b>Demonstrates:</b> Creating custom annotations and inspecting them at runtime using Java Reflection.</p>
 * <p><b>Slides:</b> GJA 1 (Servlets and Java Server Pages), slides 30-38.</p>
 * <p><b>Try it:</b> Click the button to inspect the metadata of the sample class via reflection.</p>
 * <p><b>Pitfall:</b> Annotations must have @Retention(RetentionPolicy.RUNTIME) if they need to be read via reflection at runtime.</p>
 */
@Named("l01AnnotationBean")
@RequestScoped
public class AnnotationBean {

    private String logText = "";

    public void inspectAnnotation() {
        StringBuilder sb = new StringBuilder();
        try {
            // PITFALL: Without RUNTIME retention, getAnnotation() will return null at runtime.
            Class<?> clazz = SampleComponent.class;
            
            if (clazz.isAnnotationPresent(Info.class)) {
                Info info = clazz.getAnnotation(Info.class);
                sb.append("<b>Class:</b> ").append(clazz.getSimpleName()).append("<br/>");
                sb.append("<b>Author:</b> ").append(info.author()).append("<br/>");
                sb.append("<b>Description:</b> ").append(info.description()).append("<br/>");
                sb.append("<b>Version:</b> ").append(info.version()).append("<br/>");
                sb.append("<span style='color:green;'>Annotation successfully read via Reflection!</span>");
            } else {
                sb.append("No @Info annotation found on class.");
            }
        } catch (Exception e) {
            sb.append("<span style='color:red;'>Error inspecting annotation: ").append(e.getMessage()).append("</span>");
        }
        
        this.logText = sb.toString();
    }

    public String getLogText() {
        return logText;
    }

    public void setLogText(String logText) {
        this.logText = logText;
    }
}
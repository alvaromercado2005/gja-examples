package cz.vutbr.fit.gja.portal.web;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Knows which lecture the user is looking at, so the side menu only expands that lecture.
 *
 * <p>The lecture is taken from the page path ({@code /l06/...} means lecture 6)
 * or from the {@code n} parameter of {@code lecture.xhtml?n=6}.</p>
 */
@Named("menu")
@RequestScoped
public class MenuView {

    private static final Pattern LECTURE_FOLDER = Pattern.compile("^/l(\\d{2})/");

    /** Computed once per request: the menu template asks for it once for every lecture. */
    private Integer current;

    /** @return number of the current lecture, or -1 on pages that belong to no lecture */
    public int getCurrentLecture() {
        if (current == null) {
            current = detect();
        }
        return current;
    }

    private int detect() {
        FacesContext ctx = FacesContext.getCurrentInstance();
        if (ctx == null || ctx.getViewRoot() == null) {
            return -1;
        }
        Matcher m = LECTURE_FOLDER.matcher(ctx.getViewRoot().getViewId());
        if (m.find()) {
            return Integer.parseInt(m.group(1));
        }
        String n = ctx.getExternalContext().getRequestParameterMap().get("n");
        try {
            return n == null ? -1 : Integer.parseInt(n);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}

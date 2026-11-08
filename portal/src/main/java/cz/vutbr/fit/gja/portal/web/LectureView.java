package cz.vutbr.fit.gja.portal.web;

import cz.vutbr.fit.gja.portal.catalog.CatalogService;
import cz.vutbr.fit.gja.portal.catalog.Lecture;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 * Backing bean of {@code lecture.xhtml?n=6}: the home page of one lecture.
 *
 * <p>The lecture number comes from the URL through {@code <f:viewParam name="n">}.</p>
 */
@Named
@RequestScoped
public class LectureView {

    @Inject
    private CatalogService catalog;

    private int n;

    /** @return the selected lecture, or {@code null} if the number is unknown */
    public Lecture getLecture() {
        return catalog.lecture(n);
    }

    public int getN() { return n; }
    public void setN(int n) { this.n = n; }
}

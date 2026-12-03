package cz.vutbr.fit.gja.portal.web;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Gives pages the source code of the examples, so the code is shown right under the live demo.
 *
 * <p>When the WAR is built, the portal POM copies the sources into
 * {@code WEB-INF/classes/sources/}: {@code java/} (portal and jpa-se), {@code webapp/}
 * (pages outside WEB-INF), {@code wsdl/} and {@code generated/} (the wsimport clients).
 * A catalog entry lists files relative to that folder,
 * e.g. {@code java/cz/vutbr/fit/gja/l00/hello/HelloBean.java}.</p>
 *
 * <p>Used from pages as {@code #{sources.read(path)}}.</p>
 */
@Named("sources")
@ApplicationScoped
public class SourceViewer {

    private static final String ROOT = "sources/";

    /** Files never change while the server runs, so each one is read only once. */
    private final Map<String, String> cache = new ConcurrentHashMap<>();

    /**
     * @param path file path relative to {@code sources/}
     * @return the file content, or a short message if it cannot be read
     */
    public String read(String path) {
        if (path == null || path.isBlank() || path.contains("..")) {
            // Only files inside sources/ may be shown - never allow "../" to escape it (path traversal).
            return "// Invalid source path: " + path;
        }
        return cache.computeIfAbsent(path, this::load);
    }

    private String load(String path) {
        try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream(ROOT + path)) {
            if (in == null) {
                return "// Source file not found: " + path
                        + "\n// Check the \"sources\" list of this example in catalog/lNN.json.";
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            return "// Could not read " + path + ": " + e.getMessage();
        }
    }

    /**
     * @param path file path
     * @return only the file name, used as the tab title
     */
    public String fileName(String path) {
        return path == null ? "" : path.substring(path.lastIndexOf('/') + 1);
    }

    /**
     * @param path file path
     * @return highlight.js language for the file ("java", "xml", ...)
     */
    public String language(String path) {
        if (path == null) {
            return "plaintext";
        }
        if (path.endsWith(".java")) {
            return "java";
        }
        if (path.endsWith(".xhtml") || path.endsWith(".xml") || path.endsWith(".wsdl")
                || path.endsWith(".jsp") || path.endsWith(".html")) {
            return "xml";
        }
        if (path.endsWith(".json")) {
            return "json";
        }
        if (path.endsWith(".properties")) {
            return "properties";
        }
        return "plaintext";
    }
}

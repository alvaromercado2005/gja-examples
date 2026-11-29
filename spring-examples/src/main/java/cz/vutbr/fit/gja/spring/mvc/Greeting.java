package cz.vutbr.fit.gja.spring.mvc;

/**
 * The object returned by the REST controller; Jackson turns it into JSON.
 *
 * @param message the greeting text
 * @param length  number of characters of the name
 */
public record Greeting(String message, int length) {
}

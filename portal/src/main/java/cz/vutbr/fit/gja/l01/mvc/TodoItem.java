package cz.vutbr.fit.gja.l01.mvc;

import java.io.Serializable;

/**
 * The MODEL of the mini application: a plain JavaBean (public no-argument constructor, private field,
 * getter and setter). The JSP reads it with EL: {@code ${item.text}} calls {@link #getText()}.
 */
public class TodoItem implements Serializable {

    private static final long serialVersionUID = 1L;

    private String text;

    /** Required by the JavaBean convention. */
    public TodoItem() {
    }

    public TodoItem(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}

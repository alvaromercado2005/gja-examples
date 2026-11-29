package cz.vutbr.fit.gja.l01.mvc;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * <b>L01-EXT - Mini MVC application: servlet + JSP + JavaBean</b>
 *
 * <p><b>Demonstrates:</b> the MVC pattern with the technologies of lecture 1. The servlet is the
 * <b>controller</b>: it reads the request, changes the <b>model</b> ({@link TodoItem} objects kept in the
 * session) and forwards to {@code todo-view.jsp}, the <b>view</b>, which only displays the model.</p>
 *
 * <p><b>Slides:</b> GJA 1 (Servlets and Java Server Pages), slides 42-68.</p>
 *
 * <p><b>Try it:</b> Lecture 1 &gt; Mini MVC application: add a few items. Reload the page after adding: the
 * item is not added twice, because the POST ends with a redirect.</p>
 *
 * <p><b>Pitfall:</b> after a POST, redirect (Post/Redirect/Get). If you forward to the JSP instead, the browser
 * keeps the POST and a reload sends the form again. Also print user text with {@code <c:out>}, never raw.</p>
 *
 * @see jakarta.servlet.RequestDispatcher
 */
@WebServlet(name = "TodoServlet", urlPatterns = {"/l01/mvc/todo"})
public class TodoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String MODEL = "l01TodoModel";
    private static final int MAX_ITEMS = 20;
    private static final int MAX_LENGTH = 80;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // The controller prepares the model for the view and chooses the view. It writes no HTML itself.
        request.setAttribute("items", model(request));
        // forward (not redirect): same request, the browser URL stays /l01/mvc/todo.
        request.getRequestDispatcher("/l01/todo-view.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        List<TodoItem> items = model(request);

        if ("clear".equals(request.getParameter("action"))) {
            items.clear();
        } else {
            String text = request.getParameter("text");
            if (text != null && !text.isBlank() && items.size() < MAX_ITEMS) {
                items.add(new TodoItem(text.strip().substring(0, Math.min(text.strip().length(), MAX_LENGTH))));
            }
        }
        // PITFALL: redirect, do not forward, after changing data (Post/Redirect/Get).
        response.sendRedirect(request.getContextPath() + "/l01/mvc/todo");
    }

    /** @return the model of this user, created on first use; it lives in the session */
    @SuppressWarnings("unchecked")
    private static List<TodoItem> model(HttpServletRequest request) {
        HttpSession session = request.getSession();
        Object model = session.getAttribute(MODEL);
        if (model == null) {
            model = new CopyOnWriteArrayList<TodoItem>();
            session.setAttribute(MODEL, model);
        }
        return (List<TodoItem>) model;
    }
}

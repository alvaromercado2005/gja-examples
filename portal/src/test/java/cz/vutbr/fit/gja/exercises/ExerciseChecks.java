package cz.vutbr.fit.gja.exercises;

import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.LongFunction;

import static org.junit.jupiter.api.Assertions.*;

/** Shared checks: the sample solution and the learner's exercise run the same assertions. */
final class ExerciseChecks {
    private ExerciseChecks() { }

    static void relation(Class<?> customer, Class<?> sale) throws Exception {
        OneToMany inverse = customer.getDeclaredField("sales").getAnnotation(OneToMany.class);
        assertNotNull(inverse);
        assertEquals("customer", inverse.mappedBy());
        assertNotNull(sale.getDeclaredField("customer").getAnnotation(ManyToOne.class));
        JoinColumn column = sale.getDeclaredField("customer").getAnnotation(JoinColumn.class);
        assertNotNull(column);
        assertEquals("customer_id", column.name());
    }

    static void hql(String first, String second, String third) {
        assertEquals("select c from Customer c where c.name like :prefix order by c.name", first);
        assertEquals("select c.name, count(s) from Customer c join c.sales s group by c.name", second);
        assertEquals("select s from Sale s where s.total >= :minimum order by s.total desc", third);
    }

    static void states(List<Boolean> predictions) {
        assertEquals(List.of(false, true, false, false, true), predictions);
    }

    static void async(Function<java.util.function.Consumer<String>, MessageListener> factory) {
        List<String> inbox = new ArrayList<>();
        MessageListener listener = factory.apply(inbox::add);
        Message text = message("hello", false);
        listener.onMessage(text);
        assertEquals(List.of("hello"), inbox);
        assertThrows(IllegalStateException.class, () -> listener.onMessage(message(null, true)));
    }

    private static Message message(String body, boolean fail) {
        return (Message) Proxy.newProxyInstance(Message.class.getClassLoader(),
                new Class<?>[]{Message.class}, (proxy, method, args) -> {
                    if (method.getName().equals("getBody")) {
                        if (fail) throw new JMSException("unreadable");
                        return body;
                    }
                    return null;
                });
    }

    static void rest(Class<?> resource, Function<String, Long> create,
                     LongFunction<String> get) throws Exception {
        assertNotNull(resource.getAnnotation(Path.class));
        var getMethod = resource.getMethod("get", long.class);
        assertNotNull(getMethod.getAnnotation(GET.class));
        assertEquals("/{id}", getMethod.getAnnotation(Path.class).value());
        assertNotNull(getMethod.getParameters()[0].getAnnotation(PathParam.class));
        var createMethod = resource.getMethod("create", String.class);
        assertNotNull(createMethod.getAnnotation(POST.class));
        assertNotNull(createMethod.getAnnotation(Consumes.class));
        long id = create.apply("exercise note");
        assertTrue(id > 0);
        assertEquals("exercise note", get.apply(id));
    }
}

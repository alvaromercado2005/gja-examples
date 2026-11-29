package cz.vutbr.fit.gja.spring;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import cz.vutbr.fit.gja.spring.data.Course;
import cz.vutbr.fit.gja.spring.data.CourseRepository;
import cz.vutbr.fit.gja.spring.di.OrderService;

/** Checks the three examples of lecture 7 without a browser. */
@SpringBootTest
@AutoConfigureMockMvc
class SpringExamplesTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private OrderService orderService;

    @Autowired
    private CourseRepository repository;

    @Test
    void injectedServiceComputesTax() {
        assertEquals(121, orderService.totalWithTax(100));
    }

    @Test
    void restControllerReturnsJson() throws Exception {
        mvc.perform(get("/api/hello/Anna"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello, Anna!"))
                .andExpect(jsonPath("$.length").value(4));
    }

    @Test
    void derivedQueryFindsByName() {
        repository.save(new Course("Test course", 2));
        assertEquals(1, repository.findByName("Test course").size());
        assertTrue(repository.findByName("No such course").isEmpty());
    }

    @Test
    void pagesAreServed() throws Exception {
        for (String url : new String[] {"/di", "/mvc", "/data"}) {
            mvc.perform(get(url)).andExpect(status().isOk()).andExpect(content().contentTypeCompatibleWith("text/html"));
        }
    }

    @Test
    void dataPageEscapesTheName() throws Exception {
        mvc.perform(get("/data").param("name", "<script>"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.not(
                        org.hamcrest.Matchers.containsString("value=\"<script>\""))));
    }
}

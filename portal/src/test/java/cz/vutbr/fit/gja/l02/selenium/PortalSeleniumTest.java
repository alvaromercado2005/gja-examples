package cz.vutbr.fit.gja.l02.selenium;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <b>L02-E04 - Selenium browser testing (acceptance level)</b>
 *
 * <p><b>Demonstrates:</b> a test that drives a REAL browser against the running portal: open a
 * page, wait for an element and check what the user would see.</p>
 *
 * <p><b>Slides:</b> GJA 2 (Testing, Maven and JAX), slides 19-20.</p>
 *
 * <p><b>Try it (it is {@code @Disabled}, so {@code mvn package} never runs it):</b></p>
 * <ol>
 *   <li>install Google Chrome (Selenium Manager downloads the matching driver by itself; if that fails, download
 *       ChromeDriver manually, as the slides do, and add {@code -Dwebdriver.chrome.driver=/path/to/chromedriver});</li>
 *   <li>start the portal: {@code mvn package} then {@code docker compose up};</li>
 *   <li>remove the {@code @Disabled} line below;</li>
 *   <li>run {@code mvn -pl portal test -Dtest=PortalSeleniumTest}
 *       (another address: add {@code -Dportal.url=http://host:port/gja});</li>
 *   <li>put {@code @Disabled} back before you commit.</li>
 * </ol>
 *
 * <p><b>Pitfall:</b> never use {@code Thread.sleep} to wait for a page: it is either too short
 * (flaky test) or too long (slow test). Use {@code WebDriverWait} with an expected condition.
 * Also always call {@code driver.quit()}, or browser processes stay alive after the test.</p>
 */
@Disabled("Needs Chrome and a running portal (docker compose up): see the Javadoc to launch it")
class PortalSeleniumTest {

    private static final String BASE_URL = System.getProperty("portal.url", "http://localhost:8080/gja");

    private WebDriver driver;

    @BeforeEach
    void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        // Headless: no window, so the test also works on a server without a screen.
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("The page of lecture 1 shows the lecture title")
    void lectureOnePageShowsTitle() {
        driver.get(BASE_URL + "/lecture.xhtml?n=1");

        WebElement title = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.gja-title")));

        assertTrue(title.getText().contains("Servlets"), "Unexpected title: " + title.getText());
    }

    @Test
    @DisplayName("The servlet lifecycle example (L01-E01) opens and shows its demo")
    void servletLifecycleExampleOpens() {
        driver.get(BASE_URL + "/l01/lifecycle.xhtml");

        WebElement title = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.gja-title")));

        assertTrue(title.getText().contains("Servlet Lifecycle"), "Unexpected title: " + title.getText());
        assertTrue(driver.getPageSource().contains("LifecycleServlet"));
    }
}

package cz.vutbr.fit.gja.l01.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

/**
 * <b>L01-E03 - Thread Safety and Race Conditions</b>
 *
 * <p><b>Demonstrates:</b> Race conditions occurring in shared servlet/bean instance variables 
 * and how to prevent them using thread-safe structures like AtomicInteger.</p>
 * <p><b>Slides:</b> GJA 1 (Servlets and JSP), slides 21-30.</p>
 * <p><b>Try it:</b> Go to the L01 Thread Safety page, click the run button, and observe 
 * the discrepancy between the unsafe counter and the safe counter.</p>
 * <p><b>Pitfall:</b> Servlets and CDI request/application beans can be accessed concurrently by multiple threads; 
 * standard instance variables are shared and highly prone to race conditions.</p>
 */
@Named("l01ThreadBean")
@RequestScoped
public class ThreadBean {

    private String logText = "";
    
    // Unsafe counter subject to race conditions when accessed concurrently
    private int unsafeCounter = 0;
    
    // Safe counter using AtomicInteger to guarantee atomic operations
    private AtomicInteger safeCounter = new AtomicInteger(0);

    /**
     * Simulates 100 concurrent requests executing simultaneously against both counters.
     */
    public void runSimulation() {
        // Reset counters before each run
        unsafeCounter = 0;
        safeCounter.set(0);
        
        int numberOfThreads = 100;
        ExecutorService executor = Executors.newFixedThreadPool(10);
        
        // Execute concurrent tasks
        for (int i = 0; i < numberOfThreads; i++) {
            executor.submit(() -> {
                // Non-atomic read-modify-write operation (vulnerable to race condition)
                unsafeCounter++; 
                
                // Thread-safe atomic increment
                safeCounter.incrementAndGet(); 
            });
        }
        
        executor.shutdown();
        try {
            // Wait for all threads to finish execution
            executor.awaitTermination(2, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Build the formatted result output to display in the view log
        StringBuilder sb = new StringBuilder();
        sb.append("<b>Simulation Results (100 concurrent tasks):</b><br/>");
        sb.append("Expected value: 100<br/>");
        sb.append("Unsafe counter value: ").append(unsafeCounter)
          .append(" <span style='color:red;'>(Race condition occurred!)</span><br/>");
        sb.append("Safe counter value (AtomicInteger): ").append(safeCounter.get());
        
        this.logText = sb.toString();
    }

    public String getLogText() {
        return logText;
    }

    public void setLogText(String logText) {
        this.logText = logText;
    }
}
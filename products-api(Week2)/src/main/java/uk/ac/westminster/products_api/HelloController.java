package uk.ac.westminster.products_api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

/**
 * Week 1 starter controller.
 * Already provided:
 * GET /hello -> a simple greeting
 * GET /status -> a simple status message
 * TODO (Lab Activity 3):
 * Add a new endpoint GET /goodbye that returns the String
 * "Goodbye from Spring Boot!"
 */

@RestController
public class HelloController {

    @Operation(summary = "Get a greeting message")
    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boots!";
    }

    @Operation(summary = "Get API status with today's date")
    @GetMapping("/status")
    public String status() {
        return "API running -" + LocalDate.now();
    }

    @Operation(summary = "Get a goodbye message")
    @GetMapping("/goodbye")
    public String goodbye() {
        return "Goodbye from Spring Boot!";
    }
}

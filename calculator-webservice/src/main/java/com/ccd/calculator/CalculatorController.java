package com.ccd.calculator;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class CalculatorController {

    private final CalculatorService service;

    public CalculatorController(CalculatorService service) {
        this.service = service;
    }

    // TODO (Step 1): Add @GetMapping("/") returning HTTP 200 JSON:
    // {"status": "ok", "service": "ccd-week7-calculator"}
    // AWS Elastic Beanstalk Load Balancer sends GET / for health checks.

    // TODO (Step 1): Add @GetMapping("/api/info") returning HTTP 200 JSON:
    // {"service": "calculator-webservice", "student": "<Your Name>"}
    // Make sure "student" is NOT empty and does not contain "TODO".

    @GetMapping("/api/add")
    public Map<String, Object> add(@RequestParam double a, @RequestParam double b) {
        return Map.of("operation", "add", "a", a, "b", b, "result", service.add(a, b));
    }

    @GetMapping("/api/subtract")
    public Map<String, Object> subtract(@RequestParam double a, @RequestParam double b) {
        return Map.of("operation", "subtract", "a", a, "b", b, "result", service.subtract(a, b));
    }

    @GetMapping("/api/multiply")
    public Map<String, Object> multiply(@RequestParam double a, @RequestParam double b) {
        return Map.of("operation", "multiply", "a", a, "b", b, "result", service.multiply(a, b));
    }

    @GetMapping("/api/divide")
    public ResponseEntity<Map<String, Object>> divide(@RequestParam double a, @RequestParam double b) {
        // TODO (Step 2): Handle b == 0 cleanly by returning ResponseEntity.badRequest()
        // with Map.of("error", "Cannot divide by zero") instead of crashing with HTTP 500!
        return ResponseEntity.ok(Map.of(
                "operation", "divide",
                "a", a,
                "b", b,
                "result", service.divide(a, b)
        ));
    }
}

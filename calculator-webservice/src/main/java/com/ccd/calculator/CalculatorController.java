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

    @GetMapping("/")
    public Map<String, String> health() {
        return Map.of("status", "ok", "service", "ccd-week7-calculator");
    }

    @GetMapping("/api/info")
    public Map<String, String> info() {
        return Map.of("service", "calculator-webservice", "student", "Binay Ghimire");
    }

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

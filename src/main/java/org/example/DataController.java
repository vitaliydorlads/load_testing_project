package org.example;

import org.springframework.web.bind.annotation.*;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tag;
import io.micrometer.core.instrument.Timer;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/data")
public class DataController {

    private final MeterRegistry registry;

    public DataController(MeterRegistry registry) {
        this.registry = registry;
    }

    @GetMapping
    public Map<String, String> getData(@RequestParam(defaultValue = "World") String name) {
        registry.counter("app_requests_total",
                List.of(Tag.of("method", "GET"))).increment();

        return Timer.builder("app_request_duration_seconds")
                .tags(List.of(Tag.of("method", "GET")))
                .register(registry)
                .record(() -> Map.of("message", "Hello, " + name + "!"));
    }

    @PostMapping
    public Map<String, String> postData(@RequestBody Map<String, String> body) {
        registry.counter("app_requests_total",
                List.of(Tag.of("method", "POST"))).increment();

        return Timer.builder("app_request_duration_seconds")
                .tags(List.of(Tag.of("method", "POST")))
                .register(registry)
                .record(() -> {
                    String name = body.getOrDefault("name", "Unknown");
                    String lastname = body.getOrDefault("lastname", "Unknown");
                    return Map.of("message", "Welcome, " + name + " " + lastname + "!");
                });
    }
}
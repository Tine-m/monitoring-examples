
package edu.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.concurrent.atomic.AtomicLong;

@SpringBootApplication
public class ManualMetricsApp {
    public static void main(String[] args) {
        SpringApplication.run(ManualMetricsApp.class, args);
    }

    @RestController
    static class HelloController {
        private static final AtomicLong REQ = new AtomicLong(0);
        private static final long START = Instant.now().getEpochSecond();

        @GetMapping("/hello")
        public String hello() {
            REQ.incrementAndGet();
            return "Hello from Spring Boot (manual metrics)";
        }

        @GetMapping(value = "/metrics", produces = MediaType.TEXT_PLAIN_VALUE)
        public String metrics() {
            return """
        # HELP app_requests_total Total number of /hello requests.
        # TYPE app_requests_total counter
        app_requests_total %d
        # HELP app_start_time_seconds App start time in seconds since epoch.
        # TYPE app_start_time_seconds gauge
        app_start_time_seconds %d
        """.formatted(REQ.get(), START);
        }
    }
}

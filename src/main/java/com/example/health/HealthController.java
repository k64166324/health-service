package com.example.health;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import java.util.HashMap;

@RestController
/**
 * Controller that exposes a simple health check endpoint.
 */
public class HealthController {

    /**
     * Health check endpoint.
     * @return a map containing the service status
     */
    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> resp = new HashMap<>();
        resp.put("status", "ok");
        return resp;
    }
}

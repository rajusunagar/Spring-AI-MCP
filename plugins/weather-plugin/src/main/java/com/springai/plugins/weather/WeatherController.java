package com.springai.plugins.weather;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
public class WeatherController {
    
    @PostMapping("/process")
    public Map<String, Object> processWeatherQuery(@RequestBody Map<String, String> request) {
        String query = request.get("query");
        
        // Mock weather response
        String result = String.format("Weather in %s: 25°C, Sunny with light clouds", 
            extractLocation(query));
        
        return Map.of(
            "result", result,
            "pluginName", "weather",
            "success", true
        );
    }
    
    private String extractLocation(String query) {
        // Simple location extraction
        if (query.toLowerCase().contains("bangalore")) return "Bangalore";
        if (query.toLowerCase().contains("mumbai")) return "Mumbai";
        if (query.toLowerCase().contains("delhi")) return "Delhi";
        return "Unknown Location";
    }
}
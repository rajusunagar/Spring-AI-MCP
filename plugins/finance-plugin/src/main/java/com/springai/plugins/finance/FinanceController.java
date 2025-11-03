package com.springai.plugins.finance;

import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.Random;

@RestController
public class FinanceController {
    
    private final Random random = new Random();
    
    @PostMapping("/process")
    public Map<String, Object> processFinanceQuery(@RequestBody Map<String, String> request) {
        String query = request.get("query");
        
        String result;
        if (query.toLowerCase().contains("stock") || query.toLowerCase().contains("price")) {
            result = String.format("Stock price for %s: $%.2f (+%.2f%%)", 
                extractStock(query), 100 + random.nextDouble() * 900, random.nextDouble() * 10);
        } else if (query.toLowerCase().contains("exchange") || query.toLowerCase().contains("rate")) {
            result = String.format("USD to INR exchange rate: ₹%.2f", 82 + random.nextDouble() * 3);
        } else {
            result = "Financial data: Market is performing well today";
        }
        
        return Map.of(
            "result", result,
            "pluginName", "finance",
            "success", true
        );
    }
    
    private String extractStock(String query) {
        if (query.toLowerCase().contains("apple")) return "AAPL";
        if (query.toLowerCase().contains("google")) return "GOOGL";
        if (query.toLowerCase().contains("microsoft")) return "MSFT";
        return "UNKNOWN";
    }
}
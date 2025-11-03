package com.springai.orchestrator.client;

import com.springai.orchestrator.dto.PluginResponse;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@Component
public class PluginClient {
    
    private final RestTemplate restTemplate = new RestTemplate();
    
    public PluginResponse callPlugin(String baseUrl, String prompt) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            
            Map<String, String> requestBody = Map.of("query", prompt);
            HttpEntity<Map<String, String>> entity = new HttpEntity<>(requestBody, headers);
            
            ResponseEntity<Map> response = restTemplate.exchange(
                baseUrl + "/process",
                HttpMethod.POST,
                entity,
                Map.class
            );
            
            Map<String, Object> responseBody = response.getBody();
            return new PluginResponse(
                (String) responseBody.get("result"),
                (String) responseBody.get("pluginName"),
                true
            );
            
        } catch (Exception e) {
            return new PluginResponse(
                "Plugin communication failed: " + e.getMessage(),
                "unknown",
                false
            );
        }
    }
}
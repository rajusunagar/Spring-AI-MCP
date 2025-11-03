package com.springai.orchestrator.service;

import com.springai.orchestrator.model.Plugin;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Map;

@Service
public class IntentClassificationService {
    
    @Value("${openai.api.key}")
    private String openaiApiKey;
    
    private final RestTemplate restTemplate = new RestTemplate();
    
    public String classifyIntent(String prompt, List<Plugin> availablePlugins) {
        String pluginNames = availablePlugins.stream()
            .map(Plugin::getName)
            .reduce((a, b) -> a + ", " + b)
            .orElse("none");
            
        String systemPrompt = String.format(
            "You are an intent classifier. Given a user prompt, determine which plugin should handle it. " +
            "Available plugins: %s. " +
            "Respond with ONLY the plugin name that best matches the intent. " +
            "If no plugin matches, respond with 'unknown'.", pluginNames);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(openaiApiKey);
        
        Map<String, Object> requestBody = Map.of(
            "model", "gpt-3.5-turbo",
            "messages", List.of(
                Map.of("role", "system", "content", systemPrompt),
                Map.of("role", "user", "content", prompt)
            ),
            "max_tokens", 50,
            "temperature", 0.1
        );
        
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);
        
        try {
            ResponseEntity<Map> response = restTemplate.exchange(
                "https://api.openai.com/v1/chat/completions",
                HttpMethod.POST,
                entity,
                Map.class
            );
            
            Map<String, Object> responseBody = response.getBody();
            List<Map<String, Object>> choices = (List<Map<String, Object>>) responseBody.get("choices");
            Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
            return ((String) message.get("content")).trim().toLowerCase();
            
        } catch (Exception e) {
            return "unknown";
        }
    }
}
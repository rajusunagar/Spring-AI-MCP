package com.springai.orchestrator.controller;

import com.springai.orchestrator.dto.PluginResponse;
import com.springai.orchestrator.dto.QueryRequest;
import com.springai.orchestrator.model.Plugin;
import com.springai.orchestrator.service.OrchestratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class OrchestratorController {
    
    @Autowired
    private OrchestratorService orchestratorService;
    
    @PostMapping("/query")
    public ResponseEntity<PluginResponse> processQuery(@RequestBody QueryRequest request) {
        PluginResponse response = orchestratorService.processQuery(request.getPrompt());
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/register-plugin")
    public ResponseEntity<Plugin> registerPlugin(@RequestBody Map<String, String> request) {
        Plugin plugin = orchestratorService.registerPlugin(
            request.get("name"),
            request.get("baseUrl"),
            request.get("description")
        );
        return ResponseEntity.ok(plugin);
    }
    
    @GetMapping("/list-plugins")
    public ResponseEntity<List<Plugin>> listPlugins() {
        return ResponseEntity.ok(orchestratorService.listActivePlugins());
    }
}
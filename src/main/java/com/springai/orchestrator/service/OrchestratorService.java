package com.springai.orchestrator.service;

import com.springai.orchestrator.client.PluginClient;
import com.springai.orchestrator.dto.PluginResponse;
import com.springai.orchestrator.model.Plugin;
import com.springai.orchestrator.repository.PluginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrchestratorService {
    
    @Autowired
    private PluginRepository pluginRepository;
    
    @Autowired
    private IntentClassificationService intentService;
    
    @Autowired
    private PluginClient pluginClient;
    
    public PluginResponse processQuery(String prompt) {
        List<Plugin> activePlugins = pluginRepository.findByActiveTrue();
        
        if (activePlugins.isEmpty()) {
            return new PluginResponse("No active plugins available", "system", false);
        }
        
        String targetPlugin = intentService.classifyIntent(prompt, activePlugins);
        
        Plugin plugin = pluginRepository.findByNameAndActiveTrue(targetPlugin)
            .orElse(null);
            
        if (plugin == null) {
            return new PluginResponse("No suitable plugin found for: " + prompt, "system", false);
        }
        
        return pluginClient.callPlugin(plugin.getBaseUrl(), prompt);
    }
    
    public Plugin registerPlugin(String name, String baseUrl, String description) {
        Plugin plugin = new Plugin(name, baseUrl, description);
        return pluginRepository.save(plugin);
    }
    
    public List<Plugin> listActivePlugins() {
        return pluginRepository.findByActiveTrue();
    }
}
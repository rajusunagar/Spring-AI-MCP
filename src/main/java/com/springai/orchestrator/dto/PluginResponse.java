package com.springai.orchestrator.dto;

public class PluginResponse {
    private String result;
    private String pluginName;
    private boolean success;
    
    public PluginResponse() {}
    
    public PluginResponse(String result, String pluginName, boolean success) {
        this.result = result;
        this.pluginName = pluginName;
        this.success = success;
    }
    
    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }
    
    public String getPluginName() { return pluginName; }
    public void setPluginName(String pluginName) { this.pluginName = pluginName; }
    
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
}
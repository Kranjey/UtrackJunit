package dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiResponse {
    
    private String id;         
    private String type;
    @JsonProperty("customValue")
    private String customValue;
    private Metadata metadata;
    
    public String getId() { return id; }
    public String getType() { return type; }
    public String getCustomValue() { return customValue; }
    public Metadata getMetadata() { return metadata; }
    
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Metadata {
        private String appName;
        private String handlerName;
        private boolean success;
        
        public String getAppName() { return appName; }
        public String getHandlerName() { return handlerName; }
        public boolean isSuccess() { return success; }
    }
}